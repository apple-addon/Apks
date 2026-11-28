package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$startGenerationBubbleAnimation$1", f = "MetalShaderGenerationBubble.kt", l = {451}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<I.C1231c<O1.f, I.C1255o>> f23611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ta.EnumC2382g f23613d;

    public l(java.util.List<I.C1231c<O1.f, I.C1255o>> r1, int r2, Ta.EnumC2382g r3, kotlin.coroutines.Continuation<? super Va.l> r4) {
            r0 = this;
            r0.f23611b = r1
            r0.f23612c = r2
            r0.f23613d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Va.l r3 = new Va.l
            int r0 = r2.f23612c
            Ta.g r1 = r2.f23613d
            java.util.List<I.c<O1.f, I.o>> r2 = r2.f23611b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Va.l r0 = (Va.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r4 = r18
            r0 = 500(0x1f4, float:7.0E-43)
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f23610a
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r19)
            goto Le6
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1a:
            p020ai.r.b(r19)
            java.util.List<I.c<O1.f, I.o>> r1 = r4.f23611b
            int r3 = r4.f23612c
            java.lang.Object r1 = r1.get(r3)
            I.c r1 = (I.C1231c) r1
            Ta.g r3 = r4.f23613d
            float r5 = Va.k.h(r3)
            r7 = r1
            O1.f r1 = new O1.f
            r1.<init>(r5)
            Ta.g r5 = Ta.EnumC2382g.WAIT
            r8 = 2250(0x8ca, float:3.153E-42)
            if (r3 == r5) goto L40
            Ta.g r9 = Ta.EnumC2382g.EXIT
            if (r3 != r9) goto L3e
            goto L40
        L3e:
            r11 = r0
            goto L41
        L40:
            r11 = r8
        L41:
            int r12 = r11 + 500
            if (r3 == r5) goto L4b
            Ta.g r5 = Ta.EnumC2382g.EXIT
            if (r3 != r5) goto L4a
            goto L4b
        L4a:
            r8 = r0
        L4b:
            int r13 = r12 + r8
            int[] r5 = Va.k.b.f23609a
            int r8 = r3.ordinal()
            r5 = r5[r8]
            r8 = 0
            r9 = 2
            r10 = 0
            if (r5 == r2) goto Lbb
            if (r5 == r9) goto Lbb
            r14 = 3
            if (r5 == r14) goto Lbb
            r14 = 4
            if (r5 == r14) goto L98
            r10 = 5
            if (r5 == r10) goto L6c
            r0 = 6
            r3 = 0
            I.R0 r0 = I.C1251m.f(r8, r8, r3, r0)
            goto Ld8
        L6c:
            I.X r5 = new I.X
            I.X$b r10 = new I.X$b
            r10.<init>()
            r10.f6689a = r0
            java.util.List<O1.f> r0 = Ta.C2389n.f21351h
            java.lang.Object r0 = r0.get(r9)
            I.X$a r0 = r10.b(r8, r0)
            I.w r8 = Ta.C2389n.f21353j
            r0.f500b = r8
            float r0 = Va.k.h(r3)
            O1.f r3 = new O1.f
            r3.<init>(r0)
            int r0 = r10.f6689a
            r10.b(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r5.<init>(r10)
            r0 = r5
            goto Ld8
        L98:
            java.util.List<O1.f> r0 = Ta.C2389n.f21351h
            java.lang.Object r5 = r0.get(r8)
            java.lang.Object r15 = r0.get(r2)
            java.lang.Object r16 = r0.get(r9)
            float r0 = Va.k.h(r3)
            O1.f r3 = new O1.f
            r3.<init>(r0)
            int r13 = G3.f.a(r13, r12, r14, r12)
            r17 = r3
            r14 = r5
            I.Z r0 = Ta.G.a(r10, r11, r12, r13, r14, r15, r16, r17)
            goto Ld8
        Lbb:
            java.util.List<O1.f> r0 = Ta.C2389n.f21351h
            java.lang.Object r14 = r0.get(r8)
            java.lang.Object r15 = r0.get(r2)
            java.lang.Object r16 = r0.get(r9)
            float r0 = Va.k.h(r3)
            O1.f r3 = new O1.f
            r3.<init>(r0)
            r17 = r3
            I.Z r0 = Ta.G.a(r10, r11, r12, r13, r14, r15, r16, r17)
        Ld8:
            r4.f23610a = r2
            r3 = 0
            r5 = 12
            r2 = r0
            r0 = r7
            java.lang.Object r0 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto Le6
            return r6
        Le6:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
