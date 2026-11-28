package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5085b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5084a = r2
            r0.f5085b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = r12.f5085b
            int r12 = r12.f5084a
            switch(r12) {
                case 0: goto L58;
                case 1: goto L42;
                case 2: goto L33;
                case 3: goto L26;
                default: goto L7;
            }
        L7:
            r1 = r13
            X0.c r1 = (X0.c) r1
            java.lang.String r12 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r1, r12)
            r1.Z1()
            la.D1 r0 = (p242la.D1) r0
            V0.v r2 = r0.f63513a
            r9 = 0
            r10 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r11 = 126(0x7e, float:1.77E-43)
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L26:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.booleanValue()
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L33:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r13 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r13
            java.lang.String r12 = "listener"
            kotlin.jvm.internal.l.g(r13, r12)
            Y9.f r0 = (Y9.f) r0
            r13.onRemoteSessionJoined(r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L42:
            I.c r13 = (I.C1231c) r13
            java.lang.Object r12 = r13.d()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            Wb.A r0 = (Wb.A) r0
            z0.z0 r13 = r0.f24848e
            r13.o(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L58:
            java.lang.String r13 = (java.lang.String) r13
            com.apple.android.music.commerce.WebViewModel r0 = (com.apple.android.music.commerce.WebViewModel) r0
            com.apple.android.music.commerce.WebViewModel.access$initiateRequest(r0, r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
