package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileActions$followProfile$1", f = "SocialProfileActions.kt", l = {33}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<p455w9.InterfaceC6589a, kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f26136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26137c;

    public j(java.lang.String r1, kotlin.coroutines.Continuation<? super Xa.j> r2) {
            r0 = this;
            r0.f26137c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Xa.j r0 = new Xa.j
            java.lang.String r1 = r1.f26137c
            r0.<init>(r1, r3)
            r0.f26136b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p455w9.InterfaceC6589a r1, kotlin.coroutines.Continuation<? super java.lang.Object> r2) {
            r0 = this;
            w9.a r1 = (p455w9.InterfaceC6589a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.j r0 = (Xa.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f26135a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f26136b
            w9.a r4 = (p455w9.InterfaceC6589a) r4
            java.lang.String r1 = r3.f26137c
            java.util.List r1 = Bd.c.l(r1)
            r3.f26135a = r2
            java.lang.Object r3 = r4.c0(r1, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            return r3
    }
}
