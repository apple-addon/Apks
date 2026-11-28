package p581cb;

import java.util.ArrayList;
import p293O.C4203d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: cb.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10186J0 implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4203d f37301a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f37302b;

    public C10186J0(C4203d c4203d, ArrayList arrayList) {
        this.f37301a = c4203d;
        this.f37302b = arrayList;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        return this.f37301a.invoke(this.f37302b.get(num.intValue()));
    }
}
