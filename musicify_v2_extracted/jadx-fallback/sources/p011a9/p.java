package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28906a;

    public /* synthetic */ p(int r1) {
            r0 = this;
            r1 = 0
            r0.f28906a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ p(int r1, byte r2) {
            r0 = this;
            r0.f28906a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            r0 = 1
            int r1 = r1.f28906a
            switch(r1) {
                case 0: goto L45;
                case 1: goto L1c;
                default: goto L6;
            }
        L6:
            android.net.Uri r2 = (android.net.Uri) r2
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r1)
            int r1 = com.apple.android.music.navigation.deeplink.C3835d.f45606a
            r2.toString()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1c:
            L0.w r2 = (L0.w) r2
            b0.J1 r3 = (p024b0.J1) r3
            z0.z0 r1 = r3.f34272a
            float r1 = r1.a()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            z0.C0 r2 = r3.f34277f
            java.lang.Object r2 = r2.getValue()
            O.D0 r2 = (O.D0) r2
            O.D0 r3 = O.D0.Vertical
            if (r2 != r3) goto L37
            goto L38
        L37:
            r0 = 0
        L38:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.util.List r1 = p042bi.o.t(r1)
            return r1
        L45:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            int r1 = com.apple.android.music.library3.librarypin.o.m(r0)
            p011a9.s.b(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
