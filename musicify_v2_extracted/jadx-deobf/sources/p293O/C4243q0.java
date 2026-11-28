package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;
import p984z0.C25602m0;

/* JADX INFO: renamed from: O.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.initials}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4243q0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4237o0.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14358a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4677c f14360c;

    /* JADX INFO: renamed from: O.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2$job$1", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.impressionIds}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14361a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14362b;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f14362b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14361a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f14362b;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f14362b;
                C8541r.m11034b(obj);
            }
            while (C4130u0.m6269m(interfaceC4052G.getCoroutineContext())) {
                C4240p0 c4240p0 = new C4240p0(0);
                this.f14362b = interfaceC4052G;
                this.f14361a = 1;
                if (C25602m0.m31793a(getContext()).mo25628o(c4240p0, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4243q0(C4677c c4677c, Continuation continuation) {
        super(2, continuation);
        this.f14360c = c4677c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4243q0 c4243q0 = new C4243q0(this.f14360c, continuation);
        c4243q0.f14359b = obj;
        return c4243q0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4237o0.a> continuation) {
        return ((C4243q0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC4124r0 interfaceC4124r0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14358a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4059J0 c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.f14359b, null, null, new a(2, null), 3);
            try {
                C4677c c4677c = this.f14360c;
                this.f14359b = c4059j0M6221c;
                this.f14358a = 1;
                Object objMo6939F = c4677c.mo6939F(this);
                if (objMo6939F == enumC18475a) {
                    return enumC18475a;
                }
                obj = objMo6939F;
                interfaceC4124r0 = c4059j0M6221c;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC4124r0 = c4059j0M6221c;
                interfaceC4124r0.mo6132a(null);
                throw th2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4124r0 = (InterfaceC4124r0) this.f14359b;
            try {
                C8541r.m11034b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                interfaceC4124r0.mo6132a(null);
                throw th2;
            }
        }
        C4237o0.a aVar = (C4237o0.a) obj;
        interfaceC4124r0.mo6132a(null);
        return aVar;
    }
}
