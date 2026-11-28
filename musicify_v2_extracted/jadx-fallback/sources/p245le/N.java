package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Te.k f64364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.O f64365b;

    public N(p245le.O r1, Te.k r2) {
            r0 = this;
            r0.<init>()
            r0.f64364a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f64365b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            le.O r0 = r6.f64365b
            r0.getClass()
            Te.k r6 = r6.f64364a
            je.b r1 = r6.f21467b
            boolean r2 = r1.a0()
            if (r2 == 0) goto L79
            ne.F r6 = r6.f21468c
            p283ne.C5538m.h(r6)
            je.b r1 = r6.f65907c
            boolean r2 = r1.a0()
            if (r2 != 0) goto L35
            java.lang.String r6 = java.lang.String.valueOf(r1)
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>()
            java.lang.String r2 = "Sign-in succeeded with resolve account failure: "
            r2.concat(r6)
            le.B r6 = r0.l
            r6.b(r1)
            Se.f r6 = r0.f64372k
            r6.j()
            return
        L35:
            le.B r1 = r0.l
            r2 = 0
            android.os.IBinder r6 = r6.f65906b
            if (r6 != 0) goto L3e
            r4 = r2
            goto L52
        L3e:
            int r3 = p283ne.InterfaceC5534i.a.f66022f
            java.lang.String r3 = "com.google.android.gms.common.internal.IAccountAccessor"
            android.os.IInterface r4 = r6.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p283ne.InterfaceC5534i
            if (r5 == 0) goto L4d
            ne.i r4 = (p283ne.InterfaceC5534i) r4
            goto L52
        L4d:
            ne.i0 r4 = new ne.i0
            r4.<init>(r6, r3)
        L52:
            r1.getClass()
            if (r4 == 0) goto L6a
            java.util.Set r6 = r0.f64370i
            if (r6 != 0) goto L5c
            goto L6a
        L5c:
            r1.f64339c = r4
            r1.f64340d = r6
            boolean r2 = r1.f64341e
            if (r2 == 0) goto L7e
            ke.a$f r1 = r1.f64337a
            r1.h(r4, r6)
            goto L7e
        L6a:
            java.lang.Exception r6 = new java.lang.Exception
            r6.<init>()
            je.b r6 = new je.b
            r3 = 4
            r6.<init>(r3, r2, r2)
            r1.b(r6)
            goto L7e
        L79:
            le.B r6 = r0.l
            r6.b(r1)
        L7e:
            Se.f r6 = r0.f64372k
            r6.j()
            return
    }
}
