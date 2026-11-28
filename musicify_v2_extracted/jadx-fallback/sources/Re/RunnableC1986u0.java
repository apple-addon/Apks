package Re;

/* JADX INFO: renamed from: Re.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1986u0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18140b;

    public RunnableC1986u0(Re.C1991v0 r1, boolean r2) {
            r0 = this;
            r2 = 0
            r0.f18139a = r2
            r0.<init>()
            r0.f18140b = r1
            return
    }

    public /* synthetic */ RunnableC1986u0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18139a = r2
            r0.f18140b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            int r0 = r11.f18139a
            switch(r0) {
                case 0: goto L102;
                case 1: goto L24;
                default: goto L5;
            }
        L5:
            java.lang.Object r11 = r11.f18140b
            com.google.android.gms.internal.cast.f2 r11 = (com.google.android.gms.internal.cast.C4395f2) r11
            com.google.android.gms.internal.cast.t2 r0 = r11.f53131g
            if (r0 == 0) goto L20
            com.google.android.gms.internal.cast.G2 r1 = r11.f53127c
            com.google.android.gms.internal.cast.j3 r0 = r1.b(r0)
            com.google.android.gms.internal.cast.K6 r0 = r0.g()
            com.google.android.gms.internal.cast.k3 r0 = (com.google.android.gms.internal.cast.C4436k3) r0
            com.google.android.gms.internal.cast.v1 r1 = r11.f53125a
            r2 = 223(0xdf, float:3.12E-43)
            r1.a(r0, r2)
        L20:
            r11.c()
            return
        L24:
            java.lang.Object r11 = r11.f18140b
            Re.I1 r11 = (Re.I1) r11
            Re.t4 r11 = r11.f17419T
            Re.R0 r0 = r11.f18137a
            Re.O0 r1 = r0.f17601k
            Re.R0.h(r1)
            r1.g()
            boolean r1 = r11.b()
            if (r1 != 0) goto L3c
            goto L101
        L3c:
            boolean r11 = r11.c()
            Re.I1 r1 = r0.f17574M
            Re.x0 r2 = r0.f17597h
            r3 = 1
            java.lang.String r5 = "_cc"
            r6 = 0
            if (r11 == 0) goto L7a
            Re.R0.g(r2)
            Re.A0 r11 = r2.f18194Z
            r11.b(r6)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r0 = "source"
            java.lang.String r6 = "(not set)"
            r11.putString(r0, r6)
            java.lang.String r0 = "medium"
            r11.putString(r0, r6)
            java.lang.String r0 = "_cis"
            java.lang.String r6 = "intent"
            r11.putString(r0, r6)
            r11.putLong(r5, r3)
            Re.R0.e(r1)
            java.lang.String r0 = "auto"
            java.lang.String r3 = "_cmpx"
            r1.K(r0, r3, r11)
            goto Lf7
        L7a:
            Re.R0.g(r2)
            Re.A0 r11 = r2.f18194Z
            java.lang.String r11 = r11.a()
            boolean r7 = android.text.TextUtils.isEmpty(r11)
            if (r7 == 0) goto L96
            Re.m0 r11 = r0.f17600j
            Re.R0.h(r11)
            java.lang.String r0 = "Cache still valid but referrer not found"
            Re.o0 r11 = r11.f17992g
            r11.b(r0)
            goto Lef
        L96:
            Re.R0.g(r2)
            Re.y0 r0 = r2.f18195a0
            long r7 = r0.a()
            r9 = 3600000(0x36ee80, double:1.7786363E-317)
            long r7 = r7 / r9
            long r7 = r7 - r3
            long r7 = r7 * r9
            android.net.Uri r11 = android.net.Uri.parse(r11)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.util.Pair r3 = new android.util.Pair
            java.lang.String r4 = r11.getPath()
            r3.<init>(r4, r0)
            java.util.Set r4 = r11.getQueryParameterNames()
            java.util.Iterator r4 = r4.iterator()
        Lbf:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto Ld3
            java.lang.Object r9 = r4.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = r11.getQueryParameter(r9)
            r0.putString(r9, r10)
            goto Lbf
        Ld3:
            java.lang.Object r11 = r3.second
            android.os.Bundle r11 = (android.os.Bundle) r11
            r11.putLong(r5, r7)
            java.lang.Object r11 = r3.first
            if (r11 != 0) goto Le1
            java.lang.String r11 = "app"
            goto Le3
        Le1:
            java.lang.String r11 = (java.lang.String) r11
        Le3:
            Re.R0.e(r1)
            java.lang.Object r0 = r3.second
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.lang.String r3 = "_cmp"
            r1.K(r11, r3, r0)
        Lef:
            Re.R0.g(r2)
            Re.A0 r11 = r2.f18194Z
            r11.b(r6)
        Lf7:
            Re.R0.g(r2)
            Re.y0 r11 = r2.f18195a0
            r0 = 0
            r11.b(r0)
        L101:
            return
        L102:
            java.lang.Object r11 = r11.f18140b
            Re.v0 r11 = (Re.C1991v0) r11
            Re.c4 r11 = r11.f18156a
            r11.K()
            return
    }
}
