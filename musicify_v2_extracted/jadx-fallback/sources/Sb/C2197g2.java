package Sb;

/* JADX INFO: renamed from: Sb.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2197g2 implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings2.model.b.a f20171a;

    public C2197g2(com.apple.android.music.settings2.model.b.a r1) {
            r0 = this;
            r0.<init>()
            r0.f20171a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            U.d r0 = (U.InterfaceC2404d) r0
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$item"
            kotlin.jvm.internal.l.g(r0, r3)
            r0 = r2 & 17
            r2 = 16
            if (r0 != r2) goto L21
            boolean r0 = r1.j()
            if (r0 != 0) goto L24
        L21:
            r0 = r26
            goto L29
        L24:
            r1.I()
            goto Lad
        L29:
            com.apple.android.music.settings2.model.b$a r0 = r0.f20171a
            java.lang.String r2 = r0.f49935a
            int r2 = r2.length()
            if (r2 <= 0) goto Lad
            O0.i$a r2 = O0.i.a.f14365a
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r4 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r0 = r0.f49935a
            java.lang.String r3 = r0.toUpperCase(r3)
            java.lang.String r5 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.String r6 = "preference_category_"
            java.lang.String r3 = r6.concat(r3)
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r2, r3, r1)
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = E1.M.f(r1, r3)
            r6 = 2131166477(0x7f07050d, float:1.79472E38)
            float r6 = E1.M.f(r1, r6)
            O0.i r2 = S.O0.g(r2, r3, r6)
            java.util.Locale r3 = java.util.Locale.getDefault()
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.String r0 = r0.toUpperCase(r3)
            kotlin.jvm.internal.l.f(r0, r5)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r21 = r3.d(r1)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35614A
            r24 = 0
            r25 = 131064(0x1fff8, float:1.8366E-40)
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        Lad:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
