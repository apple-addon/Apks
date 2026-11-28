package androidx.loader.app;

import androidx.lifecycle.C;
import androidx.lifecycle.g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0370a<D> {
    }

    public static LoaderManagerImpl a(C c10) {
        return new LoaderManagerImpl(c10, ((g0) c10).getViewModelStore());
    }
}
