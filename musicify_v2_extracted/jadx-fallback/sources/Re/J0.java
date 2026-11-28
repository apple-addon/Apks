package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J0 extends F.C1114w<java.lang.String, com.google.android.gms.internal.measurement.A> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Re.G0 f17439g;

    public J0(Re.G0 r1) {
            r0 = this;
            r0.f17439g = r1
            r1 = 20
            r0.<init>(r1)
            return
    }

    @Override // F.C1114w
    public final com.google.android.gms.internal.measurement.A a(java.lang.String r5) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            p283ne.C5538m.e(r5)
            Re.G0 r4 = r4.f17439g
            Re.R0 r0 = r4.f18141a
            Re.j r0 = r0.f17595g
            Re.S<java.lang.Boolean> r1 = Re.I.f17388n1
            r2 = 0
            boolean r0 = r0.r(r2, r1)
            Re.J0 r1 = r4.f17270k
            if (r0 == 0) goto L46
            r4.m()
            p283ne.C5538m.e(r5)
            Re.o r0 = r4.i()
            Re.q r0 = r0.i0(r5)
            if (r0 != 0) goto L27
            return r2
        L27:
            Re.m0 r2 = r4.j()
            java.lang.String r3 = "Populate EES config from database on cache miss. appId"
            Re.o0 r2 = r2.f17987H
            r2.a(r5, r3)
            byte[] r0 = r0.f18061a
            com.google.android.gms.internal.measurement.t1 r0 = r4.t(r5, r0)
            r4.v(r5, r0)
            java.util.LinkedHashMap r4 = r1.h()
            java.lang.Object r4 = r4.get(r5)
            com.google.android.gms.internal.measurement.A r4 = (com.google.android.gms.internal.measurement.A) r4
            return r4
        L46:
            r4.m()
            p283ne.C5538m.e(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L53
            goto L88
        L53:
            F.a r0 = r4.f17268h
            java.lang.Object r3 = r0.get(r5)
            com.google.android.gms.internal.measurement.t1 r3 = (com.google.android.gms.internal.measurement.C4693t1) r3
            if (r3 != 0) goto L5e
            goto L88
        L5e:
            int r3 = r3.t()
            if (r3 == 0) goto L88
            boolean r2 = r0.containsKey(r5)
            if (r2 == 0) goto L7a
            java.lang.Object r2 = r0.get(r5)
            if (r2 == 0) goto L7a
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.t1 r0 = (com.google.android.gms.internal.measurement.C4693t1) r0
            r4.v(r5, r0)
            goto L7d
        L7a:
            r4.G(r5)
        L7d:
            java.util.LinkedHashMap r4 = r1.h()
            java.lang.Object r4 = r4.get(r5)
            com.google.android.gms.internal.measurement.A r4 = (com.google.android.gms.internal.measurement.A) r4
            return r4
        L88:
            return r2
    }
}
