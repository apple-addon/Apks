package com.apple.android.music.player;

import Nj.C1699g;
import android.util.Log;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apple.android.music.player.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1", f = "MediaSessionManager.kt", l = {573}, m = "invokeSuspend")
public final class C3965s0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CastMediaPlayerController f47067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f47068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f47071e;

    /* JADX INFO: renamed from: com.apple.android.music.player.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1$1", f = "MediaSessionManager.kt", l = {575}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C3946m0 f47073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CastMediaPlayerController f47074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f47075d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3946m0 c3946m0, CastMediaPlayerController castMediaPlayerController, kotlin.jvm.internal.B b10, Continuation continuation) {
            super(2, continuation);
            this.f47073b = c3946m0;
            this.f47074c = castMediaPlayerController;
            this.f47075d = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47073b, this.f47074c, this.f47075d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Integer> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47072a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                CastMediaPlayerController castMediaPlayerController = this.f47074c;
                this.f47072a = 1;
                if (this.f47073b.h(castMediaPlayerController, true, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            this.f47075d.f62965a = true;
            return new Integer(Log.d("m0", "switchToCastController() switch complete"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3965s0(C3946m0 c3946m0, JSONObject jSONObject, Continuation<? super C3965s0> continuation) {
        super(2, continuation);
        this.f47070d = c3946m0;
        this.f47071e = jSONObject;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3965s0(this.f47070d, this.f47071e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3965s0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.jvm.internal.B b10;
        CastMediaPlayerController castMediaPlayerController;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f47069c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C3946m0 c3946m0 = this.f47070d;
            CastMediaPlayerController castMediaPlayerController2 = new CastMediaPlayerController(c3946m0.f46985a, this.f47071e);
            kotlin.jvm.internal.B b11 = new kotlin.jvm.internal.B();
            try {
                Oj.d dVar = c3946m0.f47007y;
                a aVar2 = new a(c3946m0, castMediaPlayerController2, b11, null);
                this.f47067a = castMediaPlayerController2;
                this.f47068b = b11;
                this.f47069c = 1;
                obj = C1699g.f(dVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
                b10 = b11;
                castMediaPlayerController = castMediaPlayerController2;
            } catch (Throwable th2) {
                th = th2;
                b10 = b11;
                castMediaPlayerController = castMediaPlayerController2;
                if (!b10.f62965a) {
                    castMediaPlayerController.release();
                }
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b10 = this.f47068b;
            castMediaPlayerController = this.f47067a;
            try {
                p020ai.r.b(obj);
            } catch (Throwable th3) {
                th = th3;
                if (!b10.f62965a) {
                    castMediaPlayerController.release();
                }
                throw th;
            }
        }
        ((Number) obj).intValue();
        if (!b10.f62965a) {
            castMediaPlayerController.release();
        }
        return Unit.f62964a;
    }
}
