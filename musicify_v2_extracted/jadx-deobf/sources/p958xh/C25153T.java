package p958xh;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.BottomSheetStateKt$rememberBottomSheetState$2$1$1", m24904f = "BottomSheetState.kt", m24905l = {C13449BR.repeatActionAllowed}, m24906m = "invokeSuspend")
public final class C25153T extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25175o<Object> f85834b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f85835c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25153T(C25175o<Object> c25175o, Object obj, Continuation<? super C25153T> continuation) {
        super(2, continuation);
        this.f85834b = c25175o;
        this.f85835c = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25153T(this.f85834b, this.f85835c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25153T) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85833a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f85833a = 1;
            Object obj2 = this.f85835c;
            C25175o<Object> c25175o = this.f85834b;
            if (C17167h0.m21475c(c25175o, obj2, c25175o.f85934k.mo31756a(), this) == enumC18475a) {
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
