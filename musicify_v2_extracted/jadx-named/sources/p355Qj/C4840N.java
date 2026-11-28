package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", m24904f = "Merge.kt", m24905l = {C13449BR.isDarkBackground, C13449BR.isDarkBackground}, m24906m = "invokeSuspend")
public final class C4840N extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16205a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4866h f16206b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f16207c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f16208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4840N(InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super C4840N> continuation) {
        super(3, continuation);
        this.f16208d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Object obj, Continuation<? super Unit> continuation) {
        C4840N c4840n = new C4840N(this.f16208d, continuation);
        c4840n.f16206b = interfaceC4866h;
        c4840n.f16207c = obj;
        return c4840n.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1.emit(r5, r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4866h interfaceC4866h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f16205a;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC4866h = this.f16206b;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        interfaceC4866h = this.f16206b;
        Object obj2 = this.f16207c;
        this.f16206b = interfaceC4866h;
        this.f16205a = 1;
        obj = this.f16208d.invoke(obj2, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        this.f16206b = null;
        this.f16205a = 2;
    }
}
