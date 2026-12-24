package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.SystemActor;
import app.web.controllers.models.SystemActorReadModel;

@Component
public class SystemActorTransformer extends WebTransformer<SystemActor, SystemActorReadModel> {

}
