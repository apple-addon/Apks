package com.apple.android.music.utils;

import J4.C1483x;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackAndSeekTo$job$1", f = "LyricsCoroutines.kt", l = {BR.isPlayerVisible, BR.isSeeAllInvisible}, m = "invokeSuspend")
public final class C4162m0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1483x f51334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f51335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51336d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4162m0(C1483x c1483x, String str, int i10, Continuation<? super C4162m0> continuation) {
        super(2, continuation);
        this.f51334b = c1483x;
        this.f51335c = str;
        this.f51336d = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4162m0(this.f51334b, this.f51335c, this.f51336d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4162m0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r7 == r0) goto L22;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f51333a
            java.lang.String r2 = r6.f51335c
            J4.x r3 = r6.f51334b
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            p020ai.r.b(r7)
            goto L4e
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)
            goto L34
        L20:
            p020ai.r.b(r7)
            r6.f51333a = r5
            Rb.k r7 = new Rb.k
            r1 = 4
            r7.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            java.lang.Object r7 = com.apple.android.music.common.views.G.f(r1, r7, r6)
            if (r7 != r0) goto L34
            goto L4d
        L34:
            z3.w r7 = r3.c()
            if (r7 == 0) goto L3d
            java.lang.String r7 = r7.f86989a
            goto L3e
        L3d:
            r7 = 0
        L3e:
            boolean r1 = r2.equals(r7)
            if (r1 == 0) goto L45
            goto L50
        L45:
            r6.f51333a = r4
            java.lang.Object r7 = com.apple.android.music.common.views.G.a(r3, r6)
            if (r7 != r0) goto L4e
        L4d:
            return r0
        L4e:
            java.lang.String r7 = (java.lang.String) r7
        L50:
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L5d
            int r6 = r6.f51336d
            long r6 = (long) r6
            r3.seekTo(r6)
            goto L68
        L5d:
            java.lang.String r6 = "LyricsCoroutines"
            java.lang.String r7 = "awaitPlaybackAndSeekTo(): received playbackId DOESN'T match shared lyrics song adamId. Unable to skip ahead to lyric snippet start point!"
            int r6 = android.util.Log.w(r6, r7)
            Nj.K.c(r6)
        L68:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.C4162m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
