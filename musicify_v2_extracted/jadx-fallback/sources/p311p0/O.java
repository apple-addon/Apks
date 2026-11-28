package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f67546a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", l = {94}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f67548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f67549c;

        public a(p308oi.l<? super java.lang.Boolean, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super p0.O.a> r2) {
                r0 = this;
                r0.f67549c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                p0.O$a r0 = new p0.O$a
                oi.l<java.lang.Boolean, kotlin.Unit> r1 = r1.f67549c
                r0.<init>(r1, r3)
                r0.f67548b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p0.O$a r0 = (p0.O.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f67547a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r4.f67548b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r5)
                goto L2e
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f67548b
                i1.c r5 = (p173i1.InterfaceC5046c) r5
                r1 = r5
            L21:
                i1.p r5 = p173i1.EnumC5059p.Initial
                r4.f67548b = r1
                r4.f67547a = r2
                java.lang.Object r5 = r1.H1(r5, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                i1.o r5 = (p173i1.C5058o) r5
                boolean r5 = com.apple.android.music.library3.librarypin.o.j(r5)
                r5 = r5 ^ r2
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                oi.l<java.lang.Boolean, kotlin.Unit> r3 = r4.f67549c
                r3.invoke(r5)
                goto L21
        }
    }

    public O(p308oi.l<? super java.lang.Boolean, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f67546a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            p0.O$a r0 = new p0.O$a
            oi.l<java.lang.Boolean, kotlin.Unit> r2 = r2.f67546a
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = r3.F0(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
