package p921w1;

import java.util.List;
import kotlin.jvm.internal.AbstractC19983n;
import p116F7.C1339v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24248G extends AbstractC19983n implements InterfaceC21233l<List<Float>, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1339v f81935a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24248G(C1339v c1339v) {
        super(1);
        this.f81935a = c1339v;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(List<Float> list) {
        list.add((Float) this.f81935a.invoke());
        return true;
    }
}
