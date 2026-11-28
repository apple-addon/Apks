package com.apple.android.music.utils;

import J4.C1483x;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1", f = "LyricsCoroutines.kt", l = {BR.maxLevelText}, m = "invokeSuspend")
public final class C4164n0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f51340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1483x f51341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51343e;

    /* JADX INFO: renamed from: com.apple.android.music.utils.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1$1", f = "LyricsCoroutines.kt", l = {BR.memoryUsageString, BR.needsInputCode}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1483x f51345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f51346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f51347d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1483x c1483x, String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f51345b = c1483x;
            this.f51346c = str;
            this.f51347d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f51345b, this.f51346c, this.f51347d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Object> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
        
            if (r11 == r0) goto L29;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.utils.C4164n0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4164n0(C1483x c1483x, String str, String str2, Continuation<? super C4164n0> continuation) {
        super(2, continuation);
        this.f51341c = c1483x;
        this.f51342d = str;
        this.f51343e = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4164n0 c4164n0 = new C4164n0(this.f51341c, this.f51342d, this.f51343e, continuation);
        c4164n0.f51340b = obj;
        return c4164n0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4164n0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.Q0 e10;
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51339a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f51340b;
            try {
                a aVar2 = new a(this.f51341c, this.f51342d, this.f51343e, null);
                this.f51340b = g11;
                this.f51339a = 1;
                if (Nj.S0.b(5000L, aVar2, this) == aVar) {
                    return aVar;
                }
            } catch (Nj.Q0 e11) {
                e10 = e11;
                g10 = g11;
                Nj.H.c(g10, "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)", e10);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f51340b;
            try {
                p020ai.r.b(obj);
            } catch (Nj.Q0 e12) {
                e10 = e12;
                Nj.H.c(g10, "awaitPlaybackQueuedAndSkipTo(): Awaiting for the next playback item to be queued did not complete within the timeout (5000 ms)", e10);
            }
        }
        return Unit.f62964a;
    }
}
