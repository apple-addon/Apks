package com.airbnb.epoxy;

import com.airbnb.epoxy.r;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3232i<T extends r> {
    public abstract void resetAutoModels();

    public void setControllerToStageTo(AbstractC3245w<?> abstractC3245w, T t9) {
        abstractC3245w.f37595d = t9;
    }

    public void validateModelHashCodesHaveNotChanged(T t9) {
        List<? extends AbstractC3245w<?>> list = t9.getAdapter().f37534j.f37479f;
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.get(i10).B(i10, "Model has changed since it was added to the controller.");
        }
    }
}
