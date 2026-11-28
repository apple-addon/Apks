package androidx.loader.app;

import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;

/* JADX INFO: renamed from: androidx.loader.app.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9194a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<D> {
    }

    /* JADX INFO: renamed from: a */
    public static LoaderManagerImpl m12829a(InterfaceC9131C interfaceC9131C) {
        return new LoaderManagerImpl(interfaceC9131C, ((InterfaceC9169g0) interfaceC9131C).getViewModelStore());
    }
}
