package p423U4;

import kotlin.jvm.internal.AbstractC19983n;
import p212K.C3065y0;
import p402T4.C6283B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6607a extends AbstractC19983n implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3065y0 f22339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6611e<Object> f22340b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6607a(C3065y0 c3065y0, C6611e c6611e) {
        super(1);
        this.f22339a = c3065y0;
        this.f22340b = c6611e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        C3065y0 c3065y0 = this.f22339a;
        Object obj = ((C6283B) this.f22340b.f22350d.getValue()).get(iIntValue);
        return obj == null ? C6615i.f22364a : c3065y0.invoke(obj);
    }
}
