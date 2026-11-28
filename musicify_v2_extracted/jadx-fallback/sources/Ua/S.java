package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class S implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22372a;

    public /* synthetic */ S(int r1) {
            r0 = this;
            r0.f22372a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f22372a
            switch(r2) {
                case 0: goto L36;
                case 1: goto L29;
                case 2: goto L21;
                case 3: goto L18;
                case 4: goto L13;
                case 5: goto Le;
                case 6: goto Lb;
                default: goto L5;
            }
        L5:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        Lb:
            p0.A0 r2 = p311p0.B0.f67496b
            return r2
        Le:
            android.os.Bundle r2 = com.apple.android.music.profiles.GenericProfileViewModel.e()
            return r2
        L13:
            android.os.Bundle r2 = com.apple.android.music.listennow.ListenNowViewModel.b()
            return r2
        L18:
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.f43342f
            java.lang.String r2 = ""
            z0.C0 r2 = C4.f.h(r2)
            return r2
        L21:
            O1.j r2 = new O1.j
            r0 = 0
            r2.<init>(r0)
            return r2
        L29:
            V0.i0 r2 = new V0.i0
            r0 = 1308617531(0x4dffeb3b, float:5.3670077E8)
            long r0 = F3.m.c(r0)
            r2.<init>(r0)
            return r2
        L36:
            z0.T r2 = Ua.X.f22387a
            r2 = 1058642330(0x3f19999a, float:0.6)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
    }
}
