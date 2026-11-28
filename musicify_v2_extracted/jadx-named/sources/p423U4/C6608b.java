package p423U4;

import kotlin.jvm.internal.AbstractC19983n;
import p293O.C4240p0;
import p402T4.C6283B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6608b extends AbstractC19983n implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4240p0 f22341a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6611e<Object> f22342b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6608b(C4240p0 c4240p0, C6611e c6611e) {
        super(1);
        this.f22341a = c4240p0;
        this.f22342b = c6611e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        C4240p0 c4240p0 = this.f22341a;
        Object obj = ((C6283B) this.f22342b.f22350d.getValue()).get(iIntValue);
        return obj == null ? new C6616j(iIntValue) : c4240p0.invoke(obj);
    }
}
