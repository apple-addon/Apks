package com.apple.android.music.player;

import J4.C1452q2;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.model.PlayerMediaItem;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$addCurrentItemToLibrary$1", f = "MediaSessionCallbacks.kt", l = {758, 760}, m = "invokeSuspend")
public final class C3883a0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerMediaItem f46326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaLibrary f46328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M6.d f46329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1452q2 f46330f;

    /* JADX INFO: renamed from: com.apple.android.music.player.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$addCurrentItemToLibrary$1$2", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3891e0 f46331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1452q2 f46332b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3891e0 c3891e0, C1452q2 c1452q2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46331a = c3891e0;
            this.f46332b = c1452q2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46331a, this.f46332b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            this.f46331a.t(this.f46332b, new E1.K(6));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3883a0(C1452q2 c1452q2, M6.d dVar, MediaLibrary mediaLibrary, PlayerMediaItem playerMediaItem, C3891e0 c3891e0, Continuation continuation) {
        super(2, continuation);
        this.f46326b = playerMediaItem;
        this.f46327c = c3891e0;
        this.f46328d = mediaLibrary;
        this.f46329e = dVar;
        this.f46330f = c1452q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M6.d dVar = this.f46329e;
        return new C3883a0(this.f46330f, dVar, this.f46328d, this.f46326b, this.f46327c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3883a0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (Nj.C1699g.f(r1, r3, r6) == r0) goto L18;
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
            int r1 = r6.f46325a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L58
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L54
            goto L38
        L1c:
            p020ai.r.b(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f46328d     // Catch: java.lang.Exception -> L54
            M6.d r1 = r6.f46329e     // Catch: java.lang.Exception -> L54
            r6.f46325a = r3     // Catch: java.lang.Exception -> L54
            M6.d[] r1 = new M6.d[]{r1}     // Catch: java.lang.Exception -> L54
            java.util.ArrayList r1 = p042bi.o.p(r1)     // Catch: java.lang.Exception -> L54
            zh.m r7 = r7.a(r1)     // Catch: java.lang.Exception -> L54
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)     // Catch: java.lang.Exception -> L54
            if (r7 != r0) goto L38
            goto L53
        L38:
            com.apple.android.music.playback.model.PlayerMediaItem r7 = r6.f46326b     // Catch: java.lang.Exception -> L54
            r7.getTitle()     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.e0 r7 = r6.f46327c     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.m0 r1 = r7.f46374a     // Catch: java.lang.Exception -> L54
            Oj.d r1 = r1.f47007y     // Catch: java.lang.Exception -> L54
            com.apple.android.music.player.a0$a r3 = new com.apple.android.music.player.a0$a     // Catch: java.lang.Exception -> L54
            J4.q2 r4 = r6.f46330f     // Catch: java.lang.Exception -> L54
            r5 = 0
            r3.<init>(r7, r4, r5)     // Catch: java.lang.Exception -> L54
            r6.f46325a = r2     // Catch: java.lang.Exception -> L54
            java.lang.Object r6 = Nj.C1699g.f(r1, r3, r6)     // Catch: java.lang.Exception -> L54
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
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.C3883a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
