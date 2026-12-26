package il.ac.tau.cs.software1.core;

import il.ac.tau.cs.software1.components.*;
import il.ac.tau.cs.software1.framework.*;
import java.util.ArrayList;

public abstract class GameObject {

    protected TransformComponent transformComponent = new TransformComponent();
    protected VelocityComponent velocityComponent = new VelocityComponent();

    private ArrayList<IComponent> components = new ArrayList<>();

    private boolean shouldDelete = false;

    public GameObject() {
        addComponent(transformComponent);
        addComponent(velocityComponent);
    }

    public abstract void update();

    public void render() {
        ImageComponent imageComponent = getComponent(ImageComponent.class);
        if (imageComponent != null) {
            Renderer.getInstance().drawRectangle(
                imageComponent.imageName,
                transformComponent.position,
                transformComponent.scale,
                imageComponent.depth
            );
        }
    }

    public void addComponent(IComponent component) {
        components.add(component);
    }

    public <T extends IComponent> T getComponent(Class<T> type) {
        for (IComponent component : components) {
            if (type.isInstance(component)) {
                return type.cast(component);
            }
        }
        return null;
    }

    public TransformComponent getTransformComponent() {
        return transformComponent;
    }

    public VelocityComponent getVelocityComponent() {
        return velocityComponent;
    }

    public void onHit(GameObject other) {
    }

    public void destroy() {
        shouldDelete = true;
    }

    public boolean getShouldDelete() {
        return shouldDelete;
    }
}