package p506z0;

/* JADX INFO: renamed from: z0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", l = {579}, m = "invokeSuspend", v = 1)
public final class C6982k extends p150gi.h implements p308oi.p<Fj.k<? super java.lang.String>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f86042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f86045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f86046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.C6984l f86047f;

    public C6982k(p506z0.C6984l r1, kotlin.coroutines.Continuation<? super p506z0.C6982k> r2) {
            r0 = this;
            r0.f86047f = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            z0.k r0 = new z0.k
            z0.l r1 = r1.f86047f
            r0.<init>(r1, r3)
            r0.f86046e = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Fj.k<? super java.lang.String> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Fj.k r1 = (Fj.k) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            z0.k r0 = (p506z0.C6982k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f86045d
            r2 = 1
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            int r1 = r13.f86044c
            int r3 = r13.f86043b
            int r4 = r13.f86042a
            java.lang.Object r5 = r13.f86046e
            Fj.k r5 = (Fj.k) r5
            p020ai.r.b(r14)
            r14 = r3
            r3 = r1
            r1 = r4
            goto L2d
        L1a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L22:
            p020ai.r.b(r14)
            java.lang.Object r14 = r13.f86046e
            Fj.k r14 = (Fj.k) r14
            r1 = 0
            r5 = r14
            r14 = r1
            r3 = r14
        L2d:
            z0.l r4 = r13.f86047f
            int r6 = r4.f86065d
            int r6 = r6 + 10
            F.i r7 = r4.f86064c
            int r8 = r7.f3637b
            int r6 = java.lang.Math.min(r6, r8)
            if (r1 >= r6) goto L163
            int r6 = r1 + 1
            int r8 = r7.b(r1)
            F.P<java.lang.Object> r9 = r4.f86062a
            r10 = 32
            switch(r8) {
                case 0: goto L139;
                case 1: goto L129;
                case 2: goto L107;
                case 3: goto Ld9;
                case 4: goto Ld6;
                case 5: goto Lb5;
                case 6: goto L90;
                case 7: goto L6f;
                case 8: goto L56;
                case 9: goto L52;
                default: goto L4a;
            }
        L4a:
            java.lang.String r4 = "unknown op: "
            java.lang.String r4 = F9.c.a(r8, r4)
            goto L13b
        L52:
            java.lang.String r4 = "recompose pending"
            goto L13b
        L56:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "reuse "
            r7.<init>(r8)
            int r8 = r3 + 1
            F.H r4 = r4.f86063b
            java.lang.Object r3 = r4.b(r3)
            r7.append(r3)
            java.lang.String r4 = r7.toString()
            r3 = r8
            goto L13b
        L6f:
            java.lang.Object r4 = r9.b(r14)
            java.lang.String r7 = "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r4, r7)
            r7 = 2
            kotlin.jvm.internal.J.d(r7, r4)
            oi.p r4 = (p308oi.p) r4
            int r14 = r14 + 2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "apply "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            goto L13b
        L90:
            int r4 = r1 + 2
            int r6 = r7.b(r6)
            int r7 = r14 + 1
            java.lang.Object r14 = r9.b(r14)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "insertTopDown "
            r8.<init>(r9)
            r8.append(r6)
            r8.append(r10)
            r8.append(r14)
            java.lang.String r14 = r8.toString()
        Lb0:
            r6 = r4
            r4 = r14
            r14 = r7
            goto L13b
        Lb5:
            int r4 = r1 + 2
            int r6 = r7.b(r6)
            int r7 = r14 + 1
            java.lang.Object r14 = r9.b(r14)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "insertBottomUp "
            r8.<init>(r9)
            r8.append(r6)
            r8.append(r10)
            r8.append(r14)
            java.lang.String r14 = r8.toString()
            goto Lb0
        Ld6:
            java.lang.String r4 = "clear"
            goto L13b
        Ld9:
            int r4 = r1 + 2
            int r6 = r7.b(r6)
            int r8 = r1 + 3
            int r4 = r7.b(r4)
            int r9 = r1 + 4
            int r7 = r7.b(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r11 = "move "
            r8.<init>(r11)
            r8.append(r6)
            r8.append(r10)
            r8.append(r4)
            r8.append(r10)
            r8.append(r7)
            java.lang.String r4 = r8.toString()
            r6 = r9
            goto L13b
        L107:
            int r4 = r1 + 2
            int r6 = r7.b(r6)
            int r8 = r1 + 3
            int r4 = r7.b(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "remove "
            r7.<init>(r9)
            r7.append(r6)
            r7.append(r10)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r6 = r8
            goto L13b
        L129:
            int r4 = r14 + 1
            java.lang.Object r14 = r9.b(r14)
            java.lang.String r7 = "down "
            java.lang.String r14 = G4.A.b(r14, r7)
            r12 = r4
            r4 = r14
            r14 = r12
            goto L13b
        L139:
            java.lang.String r4 = "up"
        L13b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r1)
            java.lang.String r1 = ": "
            r7.append(r1)
            r7.append(r4)
            java.lang.String r1 = r7.toString()
            r13.f86046e = r5
            r13.f86042a = r6
            r13.f86043b = r14
            r13.f86044c = r3
            r13.f86045d = r2
            fi.a r1 = r5.a(r1, r13)
            if (r1 != r0) goto L160
            return r0
        L160:
            r1 = r6
            goto L2d
        L163:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
