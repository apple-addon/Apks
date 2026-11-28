package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntity$2", f = "MediaApiPlaylistSessionImpl.kt", l = {271}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I9.d f7531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7532c;

    public u(I9.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f7531b = r1
            r0.f7532c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.u r2 = new I9.u
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f7532c
            I9.d r1 = r1.f7531b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.u r0 = (I9.u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f7530a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L33
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.f7532c
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = new com.apple.android.music.mediaapi.models.MediaEntity[]{r12}
            java.util.ArrayList r4 = p042bi.o.p(r12)
            r11.f7530a = r2
            r8 = -1
            r9 = 1
            I9.d r3 = r11.f7531b
            r5 = 0
            r6 = 0
            r7 = -1
            r10 = r11
            java.lang.Object r11 = r3.m(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L33
            return r0
        L33:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
