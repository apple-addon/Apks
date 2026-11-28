package p927w7;

import java.util.List;
import p581cb.C10168A0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w7.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24388z implements InterfaceC21233l<Integer, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10168A0 f82405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f82406b;

    public C24388z(C10168A0 c10168a0, List list) {
        this.f82405a = c10168a0;
        this.f82406b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        return this.f82405a.invoke(Integer.valueOf(iIntValue), this.f82406b.get(iIntValue));
    }
}
