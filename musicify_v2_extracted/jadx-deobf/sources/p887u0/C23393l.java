package p887u0;

import ai.C8541r;
import com.apple.android.music.browse.C10645i;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2156v0;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: u0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", m24904f = "PullRefreshState.kt", m24905l = {C13449BR.includedLayoutMargins}, m24906m = "invokeSuspend", m24907v = 1)
public final class C23393l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f78118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23394m f78119b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f78120c;

    /* JADX INFO: renamed from: u0.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", m24904f = "PullRefreshState.kt", m24905l = {C13449BR.indicatorColor}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f78121a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C23394m f78122b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f78123c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C23394m c23394m, float f10, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f78122b = c23394m;
            this.f78123c = f10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f78122b, this.f78123c, continuation);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f78121a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C23394m c23394m = this.f78122b;
                float fMo31756a = c23394m.f78128e.mo31756a();
                C10645i c10645i = new C10645i(c23394m, 2);
                this.f78121a = 1;
                if (C2156v0.m3533c(fMo31756a, this.f78123c, null, c10645i, this, 12) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23393l(C23394m c23394m, float f10, Continuation<? super C23393l> continuation) {
        super(2, continuation);
        this.f78119b = c23394m;
        this.f78120c = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23393l(this.f78119b, this.f78120c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23393l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f78118a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C23394m c23394m = this.f78119b;
            C2974Q0 c2974q0 = c23394m.f78132i;
            a aVar = new a(c23394m, this.f78120c, null);
            this.f78118a = 1;
            EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
            c2974q0.getClass();
            if (C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, aVar, null), this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
