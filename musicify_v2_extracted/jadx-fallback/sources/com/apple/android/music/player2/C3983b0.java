package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3983b0 implements p308oi.q<p446w0.M4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f47374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<O1.f> f47375b;

    public C3983b0(boolean r1, p506z0.D1<O1.f> r2) {
            r0 = this;
            r0.<init>()
            r0.f47374a = r1
            r0.f47375b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.M4 r29, p506z0.InterfaceC6988n r30, java.lang.Integer r31) {
            r28 = this;
            r0 = r28
            r1 = r29
            w0.M4 r1 = (p446w0.M4) r1
            r5 = r30
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r2 = r31
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "sliderState"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = r2 & 6
            if (r3 != 0) goto L2e
            r3 = r2 & 8
            if (r3 != 0) goto L24
            boolean r3 = r5.O(r1)
            goto L28
        L24:
            boolean r3 = r5.C(r1)
        L28:
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r2 = r2 | r3
        L2e:
            r24 = r2
            r2 = r24 & 19
            r3 = 18
            if (r2 != r3) goto L41
            boolean r2 = r5.j()
            if (r2 != 0) goto L3d
            goto L41
        L3d:
            r5.I()
            goto La0
        L41:
            z0.D1<O1.f> r2 = r0.f47375b
            java.lang.Object r2 = r2.getValue()
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            w0.y4 r3 = p446w0.C6537y4.f79999a
            r4 = r2
            long r2 = V0.C2558y.f23310h
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r7 = r5.y(r6)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.f35667z
            java.lang.Object r9 = r5.y(r6)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.f35614A
            java.lang.Object r11 = r5.y(r6)
            bc.a r11 = (p036bc.a) r11
            long r14 = r11.f35616C
            java.lang.Object r6 = r5.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r11 = r6.f35618E
            r16 = 0
            r23 = 660(0x294, float:9.25E-43)
            r22 = r5
            r26 = r7
            r8 = r4
            r4 = r26
            r6 = 0
            r18 = r11
            r12 = r8
            r8 = r9
            r10 = 0
            r20 = 0
            r25 = r12
            r12 = r2
            w0.r4 r3 = p446w0.C6537y4.e(r2, r4, r6, r8, r10, r12, r14, r16, r18, r20, r22, r23)
            int r2 = r24 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r4 = 64
            r6 = r4 | r2
            r2 = 0
            boolean r4 = r0.f47374a
            r5 = r22
            r0 = r25
            Sb.C2212i3.a(r0, r1, r2, r3, r4, r5, r6)
        La0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
