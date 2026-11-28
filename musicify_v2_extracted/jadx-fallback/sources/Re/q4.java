package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q4 extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.R0 f18074a;

    public q4(Re.R0 r1) {
            r0 = this;
            r0.<init>()
            r0.f18074a = r1
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            Re.R0 r3 = r2.f18074a
            if (r4 != 0) goto L11
            Re.m0 r2 = r3.f17600j
            Re.R0.h(r2)
            java.lang.String r3 = "App receiver called with null intent"
            Re.o0 r2 = r2.f17994j
            r2.b(r3)
            return
        L11:
            java.lang.String r4 = r4.getAction()
            if (r4 != 0) goto L24
            Re.m0 r2 = r3.f17600j
            Re.R0.h(r2)
            java.lang.String r3 = "App receiver called with null action"
            Re.o0 r2 = r2.f17994j
            r2.b(r3)
            return
        L24:
            r0 = 0
            java.lang.String r1 = "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L68
            java.lang.String r1 = "com.google.android.gms.measurement.BATCHES_AVAILABLE"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L42
            Re.m0 r2 = r3.f17600j
            Re.R0.h(r2)
            java.lang.String r3 = "App receiver called with unknown action"
            Re.o0 r2 = r2.f17994j
            r2.b(r3)
            return
        L42:
            Re.j r4 = r3.f17595g
            Re.S<java.lang.Boolean> r1 = Re.I.f17329Q0
            boolean r4 = r4.r(r0, r1)
            if (r4 == 0) goto L75
            Re.m0 r4 = r3.f17600j
            Re.R0.h(r4)
            java.lang.String r0 = "[sgtm] App Receiver notified batches are available"
            Re.o0 r4 = r4.f17987H
            r4.b(r0)
            Re.O0 r3 = r3.f17601k
            Re.R0.h(r3)
            Re.r4 r4 = new Re.r4
            r4.<init>()
            r4.f18093b = r2
            r3.r(r4)
            return
        L68:
            com.google.android.gms.internal.measurement.C4697t5.a()
            Re.j r2 = r3.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17339V0
            boolean r2 = r2.r(r0, r4)
            if (r2 != 0) goto L76
        L75:
            return
        L76:
            Re.m0 r2 = r3.f17600j
            Re.R0.h(r2)
            java.lang.String r4 = "App receiver notified triggers are available"
            Re.o0 r2 = r2.f17987H
            r2.b(r4)
            Re.O0 r2 = r3.f17601k
            Re.R0.h(r2)
            Kc.b r4 = new Kc.b
            r4.<init>()
            r4.f10761b = r3
            r2.r(r4)
            return
    }
}
