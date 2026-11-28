package com.apple.android.music.player;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import org.json.JSONObject;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.C4537d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1", m24904f = "MediaSessionManager.kt", m24905l = {573}, m24906m = "invokeSuspend")
public final class C13882s0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public CastMediaPlayerController f48345a;

    /* JADX INFO: renamed from: b */
    public C19960B f48346b;

    /* JADX INFO: renamed from: c */
    public int f48347c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13834m0 f48348d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ JSONObject f48349e;

    /* JADX INFO: renamed from: com.apple.android.music.player.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1$1", m24904f = "MediaSessionManager.kt", m24905l = {575}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48350a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13834m0 f48351b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CastMediaPlayerController f48352c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19960B f48353d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13834m0 c13834m0, CastMediaPlayerController castMediaPlayerController, C19960B c19960b, Continuation continuation) {
            super(2, continuation);
            this.f48351b = c13834m0;
            this.f48352c = castMediaPlayerController;
            this.f48353d = c19960b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f48351b, this.f48352c, this.f48353d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48350a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                CastMediaPlayerController castMediaPlayerController = this.f48352c;
                this.f48350a = 1;
                if (this.f48351b.m17472h(castMediaPlayerController, true, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f48353d.f64583a = true;
            return new Integer(Log.d("m0", "switchToCastController() switch complete"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13882s0(C13834m0 c13834m0, JSONObject jSONObject, Continuation<? super C13882s0> continuation) {
        super(2, continuation);
        this.f48348d = c13834m0;
        this.f48349e = jSONObject;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13882s0(this.f48348d, this.f48349e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13882s0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C19960B c19960b;
        CastMediaPlayerController castMediaPlayerController;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f48347c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C13834m0 c13834m0 = this.f48348d;
            CastMediaPlayerController castMediaPlayerController2 = new CastMediaPlayerController(c13834m0.f48260a, this.f48349e);
            C19960B c19960b2 = new C19960B();
            try {
                C4537d c4537d = c13834m0.f48284y;
                a aVar = new a(c13834m0, castMediaPlayerController2, c19960b2, null);
                this.f48345a = castMediaPlayerController2;
                this.f48346b = c19960b2;
                this.f48347c = 1;
                obj = C4101g.m6224f(c4537d, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                c19960b = c19960b2;
                castMediaPlayerController = castMediaPlayerController2;
            } catch (Throwable th2) {
                th = th2;
                c19960b = c19960b2;
                castMediaPlayerController = castMediaPlayerController2;
                if (!c19960b.f64583a) {
                    castMediaPlayerController.release();
                }
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19960b = this.f48346b;
            castMediaPlayerController = this.f48345a;
            try {
                C8541r.m11034b(obj);
            } catch (Throwable th3) {
                th = th3;
                if (!c19960b.f64583a) {
                    castMediaPlayerController.release();
                }
                throw th;
            }
        }
        ((Number) obj).intValue();
        if (!c19960b.f64583a) {
            castMediaPlayerController.release();
        }
        return Unit.f64582a;
    }
}
