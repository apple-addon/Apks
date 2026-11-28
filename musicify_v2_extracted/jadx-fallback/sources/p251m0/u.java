package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", l = {566}, m = "invokeSuspend", v = 1)
public final class u extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f64807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64808c;

    public u(p251m0.q r1, kotlin.coroutines.Continuation<? super p251m0.u> r2) {
            r0 = this;
            r0.f64808c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            m0.u r0 = new m0.u
            m0.q r1 = r1.f64808c
            r0.<init>(r1, r3)
            r0.f64807b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.u r0 = (p251m0.u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f64806a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f64807b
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
            java.lang.Object r5 = r4.f64807b
            i1.c r5 = (p173i1.InterfaceC5046c) r5
            r1 = r5
        L21:
            i1.p r5 = p173i1.EnumC5059p.Initial
            r4.f64807b = r1
            r4.f64806a = r2
            java.lang.Object r5 = r1.H1(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            i1.o r5 = (p173i1.C5058o) r5
            boolean r5 = com.apple.android.music.library3.librarypin.o.j(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            m0.q r3 = r4.f64808c
            z0.C0 r3 = r3.l
            r3.setValue(r5)
            goto L21
    }
}
