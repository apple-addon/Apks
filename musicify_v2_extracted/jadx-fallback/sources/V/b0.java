package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23114a;

    public /* synthetic */ b0(int r1) {
            r0 = this;
            r0.f23114a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f23114a
            switch(r2) {
                case 0: goto L28;
                case 1: goto L23;
                case 2: goto L1c;
                case 3: goto L17;
                case 4: goto L12;
                default: goto L5;
            }
        L5:
            qc.c r2 = p341qc.c.f74166c
            r2.getClass()
            r0 = 16
            p341qc.c.h(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L12:
            z0.t0 r2 = com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt.a()
            return r2
        L17:
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r2 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.b()
            return r2
        L1c:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            return r2
        L23:
            Xa.q r2 = Xa.q.f26161a
            java.lang.String r2 = "refresh(): could not republish the profile"
            return r2
        L28:
            V.Z r2 = new V.Z
            r0 = 0
            r2.<init>(r0, r0)
            return r2
    }
}
