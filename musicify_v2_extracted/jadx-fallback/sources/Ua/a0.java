package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f22411a;

    public a0(p506z0.InterfaceC7000t0 r1) {
            r0 = this;
            r0.<init>()
            r0.f22411a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r0 = this;
            z0.t0 r0 = r0.f22411a
            java.lang.Object r0 = r0.getValue()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto Ld
            r0.recycle()
        Ld:
            return
    }
}
