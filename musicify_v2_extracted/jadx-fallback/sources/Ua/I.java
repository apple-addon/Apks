package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f22318a;

    public I(java.util.Map r1) {
            r0 = this;
            r0.<init>()
            r0.f22318a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r2 = this;
            java.util.Map r2 = r2.f22318a
            java.util.Collection r0 = r2.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r1.recycle()
            goto Lc
        L1c:
            r2.clear()
            return
    }
}
