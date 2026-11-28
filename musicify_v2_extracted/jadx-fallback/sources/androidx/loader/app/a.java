package androidx.loader.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0370a<D> {
    }

    public static androidx.loader.app.LoaderManagerImpl a(androidx.lifecycle.C r2) {
            androidx.loader.app.LoaderManagerImpl r0 = new androidx.loader.app.LoaderManagerImpl
            r1 = r2
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            androidx.lifecycle.f0 r1 = r1.getViewModelStore()
            r0.<init>(r2, r1)
            return r0
    }
}
