package p958xh;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.BottomSheetScaffoldKt$StandardBottomSheet$2$1$1", m24904f = "BottomSheetScaffold.kt", m24905l = {C13449BR.outOfSync}, m24906m = "invokeSuspend")
public final class C25143I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25151Q<Object> f85804b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f85805c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25143I(C25151Q<Object> c25151q, float f10, Continuation<? super C25143I> continuation) {
        super(2, continuation);
        this.f85804b = c25151q;
        this.f85805c = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25143I(this.f85804b, this.f85805c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25143I) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85803a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25175o<Object> c25175o = this.f85804b.f85825a;
            this.f85803a = 1;
            if (c25175o.m31305i(this.f85805c, this) == enumC18475a) {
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
