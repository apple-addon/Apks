package p808p1;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p048C4.C0558f;
import p355Qj.C4877m0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", m24904f = "PlatformTextInputModifierNode.kt", m24905l = {C13449BR.isLoading}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21447g0 extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21453i0 f69595b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21408P0 f69596c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21419V0 f69597d;

    /* JADX INFO: renamed from: p1.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC21406O0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21453i0 f69598a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21453i0 c21453i0) {
            super(0);
            this.f69598a = c21453i0;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC21406O0 invoke() {
            this.f69598a.getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: p1.g0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", m24904f = "PlatformTextInputModifierNode.kt", m24905l = {C13449BR.isLyricRtl}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC21406O0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f69599a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f69600b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21408P0 f69601c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21419V0 f69602d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC21408P0 interfaceC21408P0, InterfaceC21419V0 interfaceC21419V0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f69601c = interfaceC21408P0;
            this.f69602d = interfaceC21419V0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f69601c, this.f69602d, continuation);
            bVar.f69600b = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC21406O0 interfaceC21406O0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC21406O0, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f69599a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC21406O0 interfaceC21406O0 = (InterfaceC21406O0) this.f69600b;
                this.f69599a = 1;
                if (interfaceC21406O0.m28153a() == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21447g0(C21453i0 c21453i0, InterfaceC21408P0 interfaceC21408P0, InterfaceC21419V0 interfaceC21419V0, Continuation<? super C21447g0> continuation) {
        super(2, continuation);
        this.f69595b = c21453i0;
        this.f69596c = interfaceC21408P0;
        this.f69597d = interfaceC21419V0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21447g0(this.f69595b, this.f69596c, this.f69597d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Unit unit, Continuation<?> continuation) {
        return ((C21447g0) create(unit, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69594a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4877m0 c4877m0M1097l = C0558f.m1097l(new a(this.f69595b));
            b bVar = new b(this.f69596c, this.f69597d, null);
            this.f69594a = 1;
            if (C12947Q0.m16681k(c4877m0M1097l, bVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new IllegalStateException("Interceptors flow should never terminate.");
    }
}
