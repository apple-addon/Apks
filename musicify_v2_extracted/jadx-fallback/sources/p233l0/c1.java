package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$clipboardKeyCommandsHandler$1$1", f = "TextFieldDecoratorModifier.kt", l = {394, 395, 396}, m = "invokeSuspend", v = 1)
public final class c1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.N0 f63193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p233l0.b1 f63194c;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63195a = null;

        static {
                b0.N0[] r0 = p024b0.N0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                b0.N0 r1 = p024b0.N0.COPY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                b0.N0 r1 = p024b0.N0.CUT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                b0.N0 r1 = p024b0.N0.PASTE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                l0.c1.a.f63195a = r0
                return
        }
    }

    public c1(p024b0.N0 r1, p233l0.b1 r2, kotlin.coroutines.Continuation<? super p233l0.c1> r3) {
            r0 = this;
            r0.f63193b = r1
            r0.f63194c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            l0.c1 r2 = new l0.c1
            b0.N0 r0 = r1.f63193b
            l0.b1 r1 = r1.f63194c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.c1 r0 = (p233l0.c1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f63192a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto Lf
            if (r1 == r3) goto Lf
            if (r1 != r2) goto L13
        Lf:
            p020ai.r.b(r6)
            goto L53
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            int[] r6 = l0.c1.a.f63195a
            b0.N0 r1 = r5.f63193b
            int r1 = r1.ordinal()
            r6 = r6[r1]
            l0.b1 r1 = r5.f63194c
            if (r6 == r4) goto L47
            if (r6 == r3) goto L3c
            if (r6 == r2) goto L31
            goto L53
        L31:
            m0.q r6 = r1.f63155U
            r5.f63192a = r2
            java.lang.Object r5 = r6.s(r5)
            if (r5 != r0) goto L53
            goto L52
        L3c:
            m0.q r6 = r1.f63155U
            r5.f63192a = r3
            java.lang.Object r5 = r6.f(r5)
            if (r5 != r0) goto L53
            goto L52
        L47:
            m0.q r6 = r1.f63155U
            r5.f63192a = r4
            r1 = 0
            java.lang.Object r5 = r6.e(r1, r5)
            if (r5 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
