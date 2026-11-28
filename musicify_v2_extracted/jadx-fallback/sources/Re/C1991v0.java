package Re;

/* JADX INFO: renamed from: Re.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1991v0 extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.c4 f18156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18158c;

    public C1991v0(Re.c4 r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f18156a = r1
            return
    }

    public final void a() {
            r3 = this;
            Re.c4 r0 = r3.f18156a
            r0.j0()
            Re.O0 r1 = r0.k()
            r1.g()
            Re.O0 r1 = r0.k()
            r1.g()
            boolean r1 = r3.f18157b
            if (r1 != 0) goto L18
            return
        L18:
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Unregistering connectivity change receiver"
            Re.o0 r1 = r1.f17987H
            r1.b(r2)
            r1 = 0
            r3.f18157b = r1
            r3.f18158c = r1
            Re.R0 r1 = r0.f17778x
            android.content.Context r1 = r1.f17583a
            r1.unregisterReceiver(r3)     // Catch: java.lang.IllegalArgumentException -> L30
            return
        L30:
            r3 = move-exception
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Failed to unregister the network broadcast receiver"
            Re.o0 r0 = r0.f17991f
            r0.a(r3, r1)
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            Re.c4 r3 = r2.f18156a
            r3.j0()
            java.lang.String r4 = r4.getAction()
            Re.m0 r0 = r3.j()
            java.lang.String r1 = "NetworkBroadcastReceiver received action"
            Re.o0 r0 = r0.f17987H
            r0.a(r4, r1)
            java.lang.String r0 = "android.net.conn.CONNECTIVITY_CHANGE"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L38
            Re.p0 r4 = r3.f17758b
            Re.c4.t(r4)
            boolean r4 = r4.r()
            boolean r0 = r2.f18158c
            if (r0 == r4) goto L37
            r2.f18158c = r4
            Re.O0 r3 = r3.k()
            Re.u0 r0 = new Re.u0
            r0.<init>(r2, r4)
            r3.r(r0)
        L37:
            return
        L38:
            Re.m0 r2 = r3.j()
            java.lang.String r3 = "NetworkBroadcastReceiver received unknown action"
            Re.o0 r2 = r2.f17994j
            r2.a(r4, r3)
            return
    }
}
