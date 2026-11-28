package p057cb;

/* JADX INFO: renamed from: cb.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.screens.ProfileEditContentKt$ProfileEditContent$1$1", f = "ProfileEditContent.kt", l = {}, m = "invokeSuspend")
public final class C3191v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Boolean, java.lang.Boolean, kotlin.Unit> f37157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f37159c;

    public C3191v(p308oi.p<? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super p057cb.C3191v> r4) {
            r0 = this;
            r0.f37157a = r1
            r0.f37158b = r2
            r0.f37159c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            cb.v r3 = new cb.v
            java.lang.String r0 = r2.f37158b
            java.lang.String r1 = r2.f37159c
            oi.p<java.lang.Boolean, java.lang.Boolean, kotlin.Unit> r2 = r2.f37157a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            cb.v r0 = (p057cb.C3191v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.String r4 = r3.f37158b
            int r4 = r4.length()
            r0 = 0
            r1 = 1
            if (r4 <= 0) goto L11
            r4 = r1
            goto L12
        L11:
            r4 = r0
        L12:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r2 = r3.f37159c
            int r2 = r2.length()
            if (r2 <= 0) goto L1f
            r0 = r1
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            oi.p<java.lang.Boolean, java.lang.Boolean, kotlin.Unit> r3 = r3.f37157a
            r3.invoke(r4, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
