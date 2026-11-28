package p930wa;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p418U.C6509L;
import p567b9.C9883e0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: wa.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayUtil$transformTopBackgroundShaderOnListScroll$1$1", m24904f = "ReplayUtil.kt", m24905l = {C13449BR.isPreviewPlaying}, m24906m = "invokeSuspend")
public final class C24558C0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f83706a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f83707b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25617r0 f83708c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25614q0 f83709d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25614q0 f83710e;

    /* JADX INFO: renamed from: wa.C0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25614q0 f83711a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25614q0 f83712b;

        public a(InterfaceC25614q0 interfaceC25614q0, InterfaceC25614q0 interfaceC25614q1) {
            this.f83711a = interfaceC25614q0;
            this.f83712b = interfaceC25614q1;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            this.f83711a.mo31896o(1.0f - fFloatValue);
            this.f83712b.mo31896o((-1) * fFloatValue2);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24558C0(C6509L c6509l, InterfaceC25617r0 interfaceC25617r0, InterfaceC25614q0 interfaceC25614q0, InterfaceC25614q0 interfaceC25614q1, Continuation continuation) {
        super(2, continuation);
        this.f83707b = c6509l;
        this.f83708c = interfaceC25617r0;
        this.f83709d = interfaceC25614q0;
        this.f83710e = interfaceC25614q1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24558C0(this.f83707b, this.f83708c, this.f83709d, this.f83710e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24558C0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f83706a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C9883e0(this.f83707b, this.f83708c, 1));
            a aVar = new a(this.f83709d, this.f83710e);
            this.f83706a = 1;
            Object objCollect = c4877m0M1097l.collect(new C24560D0(aVar), this);
            if (objCollect != enumC18475a) {
                objCollect = Unit.f64582a;
            }
            if (objCollect == enumC18475a) {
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
