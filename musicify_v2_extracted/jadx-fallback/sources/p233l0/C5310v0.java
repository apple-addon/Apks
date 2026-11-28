package p233l0;

/* JADX INFO: renamed from: l0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", l = {137}, m = "invokeSuspend", v = 1)
public final class C5310v0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5312w0 f63383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5270b f63384c;

    public C5310v0(p233l0.C5312w0 r1, p233l0.C5270b r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f63383b = r1
            r0.f63384c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            l0.v0 r2 = new l0.v0
            l0.b r0 = r1.f63384c
            l0.w0 r1 = r1.f63383b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            l0.v0 r0 = (p233l0.C5310v0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f63382a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L11:
            p020ai.r.b(r4)
            goto L25
        L15:
            p020ai.r.b(r4)
            r3.f63382a = r2
            l0.b r4 = r3.f63384c
            l0.w0 r1 = r3.f63383b
            fi.a r3 = p312p1.R0.a(r1, r4, r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            ai.h r3 = new ai.h
            r3.<init>()
            throw r3
    }
}
