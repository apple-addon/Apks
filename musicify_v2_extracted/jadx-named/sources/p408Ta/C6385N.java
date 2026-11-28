package p408Ta;

import ai.C8541r;
import bi.C10076o;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4059J0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationStateKt$snapTo$2", m24904f = "MetalShaderAnimationState.kt", m24905l = {C13449BR.highlightScale, C13449BR.highlighted}, m24906m = "invokeSuspend")
public final class C6385N extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21484a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f21485b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4059J0 f21486c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4059J0 f21487d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f21488e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6385N(ArrayList arrayList, C4059J0 c4059j0, C4059J0 c4059j1, InterfaceC21222a interfaceC21222a, Continuation continuation) {
        super(2, continuation);
        this.f21485b = arrayList;
        this.f21486c = c4059j0;
        this.f21487d = c4059j1;
        this.f21488e = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6385N(this.f21485b, this.f21486c, this.f21487d, this.f21488e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6385N) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r4.mo6130L(r6) == r2) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21484a;
        C4059J0 c4059j0 = this.f21487d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4059J0 c4059j1 = this.f21486c;
            this.f21485b.addAll(C10076o.m14390t(c4059j1, c4059j0));
            this.f21484a = 1;
            if (c4059j1.mo6130L(this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f21488e.invoke();
        return Unit.f64582a;
        this.f21484a = 2;
    }
}
