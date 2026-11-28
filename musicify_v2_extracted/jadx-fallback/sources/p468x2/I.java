package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends kotlin.jvm.internal.n implements p308oi.l<android.view.View, java.util.Iterator<? extends android.view.View>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p468x2.I f82795a = null;

    static {
            x2.I r0 = new x2.I
            r1 = 1
            r0.<init>(r1)
            p468x2.I.f82795a = r0
            return
    }

    @Override // p308oi.l
    public final java.util.Iterator<? extends android.view.View> invoke(android.view.View r2) {
            r1 = this;
            android.view.View r2 = (android.view.View) r2
            boolean r1 = r2 instanceof android.view.ViewGroup
            r0 = 0
            if (r1 == 0) goto La
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L13
            x2.J r1 = new x2.J
            r1.<init>(r2)
            return r1
        L13:
            return r0
    }
}
