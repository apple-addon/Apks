package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", l = {923, 923}, m = "invokeSuspend", v = 1)
public final class q0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67690b;

    public q0(p311p0.p0 r1, kotlin.coroutines.Continuation<? super p311p0.q0> r2) {
            r0 = this;
            r0.f67690b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p0.q0 r1 = new p0.q0
            p0.p0 r0 = r0.f67690b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p0.q0 r0 = (p311p0.q0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r46) {
            r45 = this;
            r0 = r45
            r1 = 2
            r2 = 1
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r0.f67689a
            p0.p0 r5 = r0.f67690b
            if (r4 == 0) goto L27
            if (r4 == r2) goto L21
            if (r4 != r1) goto L19
            p020ai.r.b(r46)
            r0 = r46
            r18 = r2
            goto L2cb
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            p020ai.r.b(r46)
            r4 = r46
            goto L38
        L27:
            p020ai.r.b(r46)
            p1.l0 r4 = r5.f67665h
            if (r4 == 0) goto L345
            r0.f67689a = r2
            p1.j0 r4 = r4.b()
            if (r4 != r3) goto L38
            goto L2ca
        L38:
            p1.j0 r4 = (p312p1.C5665j0) r4
            if (r4 == 0) goto L345
            r0.f67689a = r1
            android.content.ClipData r0 = r4.f67942a
            r4 = 0
            android.content.ClipData$Item r0 = r0.getItemAt(r4)
            if (r0 == 0) goto L2c5
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L2c5
            boolean r7 = r0 instanceof android.text.Spanned
            if (r7 != 0) goto L5f
            z1.c r1 = new z1.c
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            r0 = r1
            r18 = r2
            goto L2c8
        L5f:
            r7 = r0
            android.text.Spanned r7 = (android.text.Spanned) r7
            int r8 = r7.length()
            java.lang.Class<android.text.Annotation> r9 = android.text.Annotation.class
            java.lang.Object[] r8 = r7.getSpans(r4, r8, r9)
            android.text.Annotation[] r8 = (android.text.Annotation[]) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r10 = "<this>"
            kotlin.jvm.internal.l.g(r8, r10)
            int r10 = r8.length
            int r10 = r10 - r2
            if (r10 < 0) goto L2ad
            r11 = r4
        L7d:
            r12 = r8[r11]
            java.lang.String r13 = r12.getKey()
            java.lang.String r14 = "androidx.compose.text.SpanStyle"
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 != 0) goto L94
            r17 = r1
            r18 = r2
            r45 = r4
            r4 = r0
            goto L2a0
        L94:
            int r13 = r7.getSpanStart(r12)
            int r14 = r7.getSpanEnd(r12)
            R.b r15 = new R.b
            java.lang.String r12 = r12.getValue()
            r15.<init>(r12)
            long r16 = V0.C2558y.f23311i
            long r18 = O1.p.f14409c
            r21 = r16
            r35 = r21
            r23 = r18
            r30 = r23
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r32 = 0
            r33 = 0
            r37 = 0
            r38 = 0
        Lc1:
            android.os.Parcel r12 = r15.f16281a
            r45 = r4
            int r4 = r12.dataAvail()
            if (r4 <= r2) goto Le0
            byte r4 = r12.readByte()
            r6 = 8
            if (r4 != r2) goto Le7
            int r4 = r12.dataAvail()
            if (r4 < r6) goto Le0
            long r21 = r15.a()
        Ldd:
            r4 = r45
            goto Lc1
        Le0:
            r4 = r0
            r17 = r1
            r18 = r2
            goto L28a
        Le7:
            r6 = 5
            if (r4 != r1) goto Lf5
            int r4 = r12.dataAvail()
            if (r4 < r6) goto Le0
            long r23 = r15.b()
            goto Ldd
        Lf5:
            r1 = 3
            r6 = 4
            if (r4 != r1) goto L115
            int r1 = r12.dataAvail()
            if (r1 < r6) goto L10e
            D1.p r1 = new D1.p
            int r4 = r12.readInt()
            r1.<init>(r4)
            r4 = r45
            r25 = r1
        L10c:
            r1 = 2
            goto Lc1
        L10e:
            r4 = r0
            r18 = r2
            r17 = 2
            goto L28a
        L115:
            if (r4 != r6) goto L132
            int r1 = r12.dataAvail()
            if (r1 < r2) goto L10e
            byte r1 = r12.readByte()
            if (r1 != 0) goto L126
        L123:
            r1 = r45
            goto L129
        L126:
            if (r1 != r2) goto L123
            r1 = r2
        L129:
            D1.n r4 = new D1.n
            r4.<init>(r1)
            r1 = 2
            r26 = r4
            goto Ldd
        L132:
            r6 = 5
            if (r4 != r6) goto L15b
            int r4 = r12.dataAvail()
            if (r4 < r2) goto L10e
            byte r4 = r12.readByte()
            if (r4 != 0) goto L144
        L141:
            r1 = r45
            goto L152
        L144:
            if (r4 != r2) goto L14a
            r1 = 65535(0xffff, float:9.1834E-41)
            goto L152
        L14a:
            if (r4 != r1) goto L14e
            r1 = 2
            goto L152
        L14e:
            r1 = 2
            if (r4 != r1) goto L141
            r1 = r2
        L152:
            D1.o r4 = new D1.o
            r4.<init>(r1)
            r1 = 2
            r27 = r4
            goto Ldd
        L15b:
            r1 = 6
            if (r4 != r1) goto L165
            java.lang.String r29 = r12.readString()
        L162:
            r1 = 2
            goto Ldd
        L165:
            r1 = 7
            if (r4 != r1) goto L174
            int r1 = r12.dataAvail()
            r6 = 5
            if (r1 < r6) goto L10e
            long r30 = r15.b()
            goto L162
        L174:
            r1 = 8
            if (r4 != r1) goto L18d
            int r1 = r12.dataAvail()
            r4 = 4
            if (r1 < r4) goto L10e
            float r1 = r12.readFloat()
            K1.a r4 = new K1.a
            r4.<init>(r1)
            r1 = 2
            r32 = r4
            goto Ldd
        L18d:
            r1 = 9
            if (r4 != r1) goto L1ac
            int r1 = r12.dataAvail()
            r4 = 8
            if (r1 < r4) goto L10e
            K1.l r1 = new K1.l
            float r4 = r12.readFloat()
            float r6 = r12.readFloat()
            r1.<init>(r4, r6)
            r4 = r45
            r33 = r1
            goto L10c
        L1ac:
            r1 = 10
            if (r4 != r1) goto L1bd
            int r1 = r12.dataAvail()
            r4 = 8
            if (r1 < r4) goto L10e
            long r35 = r15.a()
            goto L162
        L1bd:
            r1 = 11
            if (r4 != r1) goto L242
            int r1 = r12.dataAvail()
            r4 = 4
            if (r1 < r4) goto L23c
            int r1 = r12.readInt()
            r17 = 2
            r4 = r1 & 2
            if (r4 == 0) goto L1d4
            r4 = r2
            goto L1d6
        L1d4:
            r4 = r45
        L1d6:
            r1 = r1 & r2
            if (r1 == 0) goto L1db
            r1 = r2
            goto L1dd
        L1db:
            r1 = r45
        L1dd:
            K1.i r6 = K1.i.f9877d
            K1.i r12 = K1.i.f9876c
            if (r4 == 0) goto L224
            if (r1 == 0) goto L224
            K1.i[] r1 = new K1.i[]{r6, r12}
            java.util.List r1 = p042bi.o.t(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r45)
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r12 = r45
        L1fa:
            if (r12 >= r6) goto L216
            java.lang.Object r16 = r1.get(r12)
            r18 = r2
            r2 = r16
            K1.i r2 = (K1.i) r2
            int r4 = r4.intValue()
            int r2 = r2.f9878a
            r2 = r2 | r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            int r12 = r12 + 1
            r2 = r18
            goto L1fa
        L216:
            r18 = r2
            int r1 = r4.intValue()
            K1.i r2 = new K1.i
            r2.<init>(r1)
            r37 = r2
            goto L234
        L224:
            r18 = r2
            if (r4 == 0) goto L22b
            r37 = r6
            goto L234
        L22b:
            if (r1 == 0) goto L230
            r37 = r12
            goto L234
        L230:
            K1.i r1 = K1.i.f9875b
            r37 = r1
        L234:
            r4 = r45
            r1 = r17
            r2 = r18
            goto Lc1
        L23c:
            r18 = r2
            r17 = 2
        L240:
            r4 = r0
            goto L28a
        L242:
            r18 = r2
            r17 = 2
            r1 = 12
            if (r4 != r1) goto L234
            int r1 = r12.dataAvail()
            r2 = 20
            if (r1 < r2) goto L240
            V0.e0 r39 = new V0.e0
            long r40 = r15.a()
            float r1 = r12.readFloat()
            float r2 = r12.readFloat()
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            r4 = r0
            long r0 = (long) r1
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            r19 = r0
            long r0 = (long) r2
            r2 = 32
            long r19 = r19 << r2
            r42 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r42
            long r42 = r19 | r0
            float r44 = r12.readFloat()
            r39.<init>(r40, r42, r44)
            r0 = r4
            r1 = r17
            r2 = r18
            r38 = r39
            goto Ldd
        L28a:
            z1.L r20 = new z1.L
            r34 = 0
            r39 = 49152(0xc000, float:6.8877E-41)
            r28 = 0
            r20.<init>(r21, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39)
            r0 = r20
            z1.c$d r1 = new z1.c$d
            r1.<init>(r13, r14, r0)
            r9.add(r1)
        L2a0:
            if (r11 == r10) goto L2b0
            int r11 = r11 + 1
            r0 = r4
            r1 = r17
            r2 = r18
            r4 = r45
            goto L7d
        L2ad:
            r4 = r0
            r18 = r2
        L2b0:
            z1.c r0 = new z1.c
            java.lang.String r1 = r4.toString()
            z1.c r2 = p507z1.C7017e.f86361a
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L2c0
            r6 = 0
            goto L2c1
        L2c0:
            r6 = r9
        L2c1:
            r0.<init>(r6, r1)
            goto L2c8
        L2c5:
            r18 = r2
            r0 = 0
        L2c8:
            if (r0 != r3) goto L2cb
        L2ca:
            return r3
        L2cb:
            z1.c r0 = (p507z1.C7015c) r0
            if (r0 != 0) goto L2d0
            goto L345
        L2d0:
            boolean r1 = r5.j()
            if (r1 != 0) goto L2d7
            goto L342
        L2d7:
            E1.L r1 = r5.n()
            E1.L r2 = r5.n()
            z1.c r2 = r2.f3071a
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            z1.c r1 = E1.M.j(r1, r2)
            z1.c$b r2 = new z1.c$b
            r2.<init>(r1)
            r2.d(r0)
            z1.c r1 = r2.i()
            E1.L r2 = r5.n()
            E1.L r3 = r5.n()
            z1.c r3 = r3.f3071a
            java.lang.String r3 = r3.f86347b
            int r3 = r3.length()
            z1.c r2 = E1.M.i(r2, r3)
            z1.c$b r3 = new z1.c$b
            r3.<init>(r1)
            r3.d(r2)
            z1.c r1 = r3.i()
            E1.L r2 = r5.n()
            long r2 = r2.f3072b
            int r2 = p507z1.W.g(r2)
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            int r0 = r0 + r2
            long r2 = Nj.C1727u0.d(r0, r0)
            E1.L r0 = p311p0.p0.e(r1, r2)
            oi.l<? super E1.L, kotlin.Unit> r1 = r5.f67660c
            r1.invoke(r0)
            b0.G0 r0 = p024b0.G0.None
            r5.q(r0)
            b0.Z1 r0 = r5.f67658a
            if (r0 == 0) goto L342
            r1 = r18
            r0.f34456f = r1
        L342:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L345:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
