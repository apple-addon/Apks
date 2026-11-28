package com.apple.android.music.player;

import J4.C1452q2;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.model.PlayerMediaItem;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1", f = "MediaSessionCallbacks.kt", l = {796, 798}, m = "invokeSuspend")
public final class C3936h0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlayerMediaItem f46944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaLibrary f46945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M6.d f46946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1452q2 f46947f;

    /* JADX INFO: renamed from: com.apple.android.music.player.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1$2", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3891e0 f46948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1452q2 f46949b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3891e0 c3891e0, C1452q2 c1452q2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46948a = c3891e0;
            this.f46949b = c1452q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46948a, this.f46949b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            this.f46948a.t(this.f46949b, new I.d1(6));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3936h0(C1452q2 c1452q2, M6.d dVar, MediaLibrary mediaLibrary, PlayerMediaItem playerMediaItem, C3891e0 c3891e0, Continuation continuation) {
        super(2, continuation);
        this.f46943b = c3891e0;
        this.f46944c = playerMediaItem;
        this.f46945d = mediaLibrary;
        this.f46946e = dVar;
        this.f46947f = c1452q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M6.d dVar = this.f46946e;
        C1452q2 c1452q2 = this.f46947f;
        C3891e0 c3891e0 = this.f46943b;
        return new C3936h0(c1452q2, dVar, this.f46945d, this.f46944c, c3891e0, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3936h0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (Nj.C1699g.f(r7, r1, r6) == r0) goto L18;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f46942a
            com.apple.android.music.player.e0 r2 = r6.f46943b
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L58
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L3a
        L1e:
            p020ai.r.b(r7)
            com.apple.android.music.player.m0 r7 = r2.f46374a     // Catch: java.lang.Exception -> L54
            java.lang.String r1 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r7.e(r1)     // Catch: java.lang.Exception -> L54
            com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f46945d     // Catch: java.lang.Exception -> L54
            M6.d r1 = r6.f46946e     // Catch: java.lang.Exception -> L54
            r6.f46942a = r4     // Catch: java.lang.Exception -> L54
            r4 = 0
            zh.m r7 = r7.m(r1, r4)     // Catch: java.lang.Exception -> L54
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)     // Catch: java.lang.Exception -> L54
            if (r7 != r0) goto L3a
            goto L53
        L3a:
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r6.f46944c     // Catch: java.lang.Exception -> L54
            r7.getTitle()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.m0 r7 = r2.f46374a     // Catch: java.lang.Exception -> L54
            Oj.d r7 = r7.f47007y     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.h0$a r1 = new com.apple.android.music.player.h0$a     // Catch: java.lang.Exception -> L54
            J4.q2 r4 = r6.f46947f     // Catch: java.lang.Exception -> L54
            r5 = 0
            r1.<init>(r2, r4, r5)     // Catch: java.lang.Exception -> L54
            r6.f46942a = r3     // Catch: java.lang.Exception -> L54
            java.lang.Object r6 = Nj.C1699g.f(r7, r1, r6)     // Catch: java.lang.Exception -> L54
            if (r6 != r0) goto L58
        L53:
            return r0
        L54:
            r6 = move-exception
            r6.getMessage()
        L58:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.C3936h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
