package p221k8;

/* JADX INFO: renamed from: k8.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5231u1 {
    public static final void a(p308oi.l r17, Sb.B3 r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r20
            O0.i$a r3 = O0.i.a.f14365a
            java.lang.String r4 = "onUpdateSelection"
            kotlin.jvm.internal.l.g(r0, r4)
            r4 = 1267763445(0x4b9088f5, float:1.894449E7)
            r5 = r19
            z0.q r14 = r5.i(r4)
            boolean r4 = r14.C(r0)
            r5 = 32
            if (r4 == 0) goto L20
            r4 = r5
            goto L22
        L20:
            r4 = 16
        L22:
            r4 = r4 | r2
            boolean r6 = r14.O(r1)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L2d
            r6 = r7
            goto L2f
        L2d:
            r6 = 128(0x80, float:1.8E-43)
        L2f:
            r4 = r4 | r6
            r6 = r4 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r6 != r8) goto L41
            boolean r6 = r14.j()
            if (r6 != 0) goto L3d
            goto L41
        L3d:
            r14.I()
            goto L85
        L41:
            java.lang.String r6 = "concert_hub_location_search_results"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r3, r6, r14)
            r6 = 1192692478(0x47170afe, float:38666.992)
            r14.P(r6)
            r6 = r4 & 896(0x380, float:1.256E-42)
            r8 = 0
            r9 = 1
            if (r6 != r7) goto L55
            r6 = r9
            goto L56
        L55:
            r6 = r8
        L56:
            r4 = r4 & 112(0x70, float:1.57E-43)
            if (r4 != r5) goto L5b
            goto L5c
        L5b:
            r9 = r8
        L5c:
            r4 = r6 | r9
            java.lang.Object r5 = r14.A()
            if (r4 != 0) goto L68
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto L71
        L68:
            com.apple.mediaservices.amsuikit.pageview.b r5 = new com.apple.mediaservices.amsuikit.pageview.b
            r4 = 1
            r5.<init>(r1, r4, r0)
            r14.t(r5)
        L71:
            r13 = r5
            oi.l r13 = (p308oi.l) r13
            r14.Y(r8)
            r11 = 0
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r15 = 0
            r16 = 510(0x1fe, float:7.15E-43)
            r5 = r3
            U.C2403c.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L85:
            z0.S0 r3 = r14.a0()
            if (r3 == 0) goto L93
            N.e r4 = new N.e
            r5 = 2
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
        L93:
            return
    }
}
