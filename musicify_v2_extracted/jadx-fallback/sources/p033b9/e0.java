package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f35510c;

    public /* synthetic */ e0(java.lang.Object r1, p506z0.InterfaceC7000t0 r2, int r3) {
            r0 = this;
            r0.f35508a = r3
            r0.f35509b = r1
            r0.f35510c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            z0.t0 r0 = r4.f35510c
            java.lang.Object r1 = r4.f35509b
            int r4 = r4.f35508a
            switch(r4) {
                case 0: goto L3a;
                default: goto L9;
            }
        L9:
            U.L r1 = (U.L) r1
            int r4 = r1.h()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r4 != 0) goto L21
            int r4 = r1.i()
            float r4 = (float) r4
            z0.r0 r0 = (p506z0.InterfaceC6996r0) r0
            int r0 = r0.p()
            float r0 = (float) r0
            float r4 = r4 / r0
            goto L22
        L21:
            r4 = r2
        L22:
            kotlin.Pair r0 = new kotlin.Pair
            r3 = 0
            float r4 = p425ui.j.g(r4, r3, r2)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            int r1 = r1.i()
            float r1 = (float) r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.<init>(r4, r1)
            return r0
        L3a:
            int r4 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            java.lang.Object r4 = r0.getValue()
            java.lang.String r4 = (java.lang.String) r4
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1 = (com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment) r1
            r1.A1(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
