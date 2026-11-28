package p355Qj;

import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4832F implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16157b;

    /* JADX WARN: Multi-variable type inference failed */
    public C4832F(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        this.f16156a = interfaceC4864g;
        this.f16157b = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f16156a.collect(new C4833G(new C19960B(), interfaceC4866h, this.f16157b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
