package p162hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$2$1$1$3$1$1$1", f = "SongCreditsScreen.kt", l = {}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p183ib.c f59185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f59186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.d f59187c;

    public r(p183ib.c r1, int r2, N8.d r3, kotlin.coroutines.Continuation<? super p162hb.r> r4) {
            r0 = this;
            r0.f59185a = r1
            r0.f59186b = r2
            r0.f59187c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            hb.r r3 = new hb.r
            int r0 = r2.f59186b
            N8.d r1 = r2.f59187c
            ib.c r2 = r2.f59185a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            hb.r r0 = (p162hb.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r15)
            ib.c r15 = r14.f59185a
            r11 = 0
            r12 = 0
            java.lang.String r0 = r15.f59761a
            int r1 = r14.f59186b
            java.lang.String r2 = "shelf"
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            N8.d r10 = r14.f59187c
            r13 = 7128(0x1bd8, float:9.988E-42)
            r5 = r0
            Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
