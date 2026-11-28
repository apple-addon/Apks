package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f65836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f65837b;

    public i(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f65836a = r1
            r0.f65837b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
            r1 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r0 = 2
            if (r3 != r0) goto L18
            boolean r3 = r2.j()
            if (r3 != 0) goto L14
            goto L18
        L14:
            r2.I()
            goto L22
        L18:
            java.lang.String r3 = r1.f65836a
            if (r3 != 0) goto L22
            java.util.ArrayList r1 = r1.f65837b
            r3 = 0
            p281nc.j.b(r1, r2, r3)
        L22:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
