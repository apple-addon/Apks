package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements Re.Q, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f44536a = 0;

    public static final java.util.ArrayList b(java.util.List r4, int r5, java.lang.Object r6) {
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
            r1 = 0
        L12:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L28
            if (r1 != r5) goto L23
            r2 = r6
        L23:
            r0.add(r2)
            r1 = r3
            goto L12
        L28:
            p042bi.o.z()
            r4 = 0
            throw r4
        L2d:
            return r0
    }

    public static java.lang.String c(androidx.datastore.preferences.protobuf.AbstractC2835h r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.size()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r5.size()
            if (r1 >= r2) goto L8f
            byte r2 = r5.d(r1)
            r3 = 34
            if (r2 == r3) goto L86
            r3 = 39
            if (r2 == r3) goto L80
            r3 = 92
            if (r2 == r3) goto L7a
            switch(r2) {
                case 7: goto L74;
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                case 11: goto L5c;
                case 12: goto L56;
                case 13: goto L50;
                default: goto L23;
            }
        L23:
            r4 = 32
            if (r2 < r4) goto L30
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L30
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L30:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L50:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L8b
        L56:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L8b
        L5c:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L8b
        L62:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L8b
        L68:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L8b
        L6e:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L8b
        L74:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L8b
        L7a:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L8b
        L80:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L8b
        L86:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L8b:
            int r1 = r1 + 1
            goto La
        L8f:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static final S.X0 d(p252m1.InterfaceC5472u r1) {
            java.lang.Object r1 = r1.d()
            boolean r0 = r1 instanceof S.X0
            if (r0 == 0) goto Lb
            S.X0 r1 = (S.X0) r1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public static final float e(S.X0 r0) {
            if (r0 == 0) goto L5
            float r0 = r0.f18701a
            return r0
        L5:
            r0 = 0
            return r0
    }

    public static boolean f(android.widget.EditText r0) {
            int r0 = r0.getInputType()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public static Si.a h(p426uj.l0 r8, boolean r9, Ri.V r10, int r11) {
            r0 = r11 & 1
            r1 = 0
            if (r0 == 0) goto L7
            r5 = r1
            goto L8
        L7:
            r5 = r9
        L8:
            r9 = r11 & 2
            if (r9 == 0) goto Le
        Lc:
            r4 = r1
            goto L10
        Le:
            r1 = 1
            goto Lc
        L10:
            r9 = r11 & 4
            r11 = 0
            if (r9 == 0) goto L16
            r10 = r11
        L16:
            java.lang.String r9 = "<this>"
            kotlin.jvm.internal.l.g(r8, r9)
            if (r10 == 0) goto L21
            java.util.Set r11 = G.b.m(r10)
        L21:
            r6 = r11
            Si.a r2 = new Si.a
            r7 = 34
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    public static final int i(V.E r12) {
            O.D0 r0 = r12.a()
            O.D0 r1 = O.D0.Vertical
            r2 = 0
            if (r0 != r1) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            java.util.List r1 = r12.h()
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L17
            return r2
        L17:
            r3 = r2
            r4 = r3
            r5 = r4
        L1a:
            int r6 = r1.size()
            if (r3 >= r6) goto L86
            java.util.List r6 = r12.h()
            java.lang.Object r6 = r6.get(r3)
            V.n r6 = (V.InterfaceC2523n) r6
            if (r0 == 0) goto L31
            int r6 = r6.f()
            goto L35
        L31:
            int r6 = r6.h()
        L35:
            r7 = -1
            if (r6 != r7) goto L3b
            int r3 = r3 + 1
            goto L1a
        L3b:
            r7 = r2
        L3c:
            int r8 = r1.size()
            if (r3 >= r8) goto L82
            java.util.List r8 = r12.h()
            java.lang.Object r8 = r8.get(r3)
            V.n r8 = (V.InterfaceC2523n) r8
            if (r0 == 0) goto L53
            int r8 = r8.f()
            goto L57
        L53:
            int r8 = r8.h()
        L57:
            if (r8 != r6) goto L82
            if (r0 == 0) goto L6d
            java.lang.Object r8 = r1.get(r3)
            V.n r8 = (V.InterfaceC2523n) r8
            long r8 = r8.a()
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r10
        L6b:
            int r8 = (int) r8
            goto L7b
        L6d:
            java.lang.Object r8 = r1.get(r3)
            V.n r8 = (V.InterfaceC2523n) r8
            long r8 = r8.a()
            r10 = 32
            long r8 = r8 >> r10
            goto L6b
        L7b:
            int r7 = java.lang.Math.max(r7, r8)
            int r3 = r3 + 1
            goto L3c
        L82:
            int r4 = r4 + r7
            int r5 = r5 + 1
            goto L1a
        L86:
            int r4 = r4 / r5
            int r12 = r12.l()
            int r12 = r12 + r4
            return r12
    }

    public static final O0.i j(O0.i r1) {
            O0.n r0 = new O0.n
            r0.<init>()
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public static byte[] k(byte[]... r7) {
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int r3 = r7.length
            if (r1 >= r3) goto Ld
            r3 = r7[r1]
            int r3 = r3.length
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L3
        Ld:
            byte[] r1 = new byte[r2]
            r2 = r0
            r4 = r2
        L11:
            if (r2 >= r3) goto L1d
            r5 = r7[r2]
            int r6 = r5.length
            java.lang.System.arraycopy(r5, r0, r1, r4, r6)
            int r4 = r4 + r6
            int r2 = r2 + 1
            goto L11
        L1d:
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.d()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // com.airbnb.epoxy.i0
    public /* bridge */ /* synthetic */ void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            return
    }
}
