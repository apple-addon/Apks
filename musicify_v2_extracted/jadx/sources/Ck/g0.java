package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2329a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2329a) {
            case 0:
                U0.d draggingItem = (U0.d) obj;
                U0.d item = (U0.d) obj2;
                kotlin.jvm.internal.l.g(draggingItem, "draggingItem");
                kotlin.jvm.internal.l.g(item, "item");
                float fIntBitsToFloat = Float.intBitsToFloat((int) (item.d() >> 32));
                return Boolean.valueOf(fIntBitsToFloat >= draggingItem.f21745a && fIntBitsToFloat < draggingItem.f21747c);
            default:
                return Integer.valueOf(Math.round((1 + (((O1.n) obj2) != O1.n.Ltr ? (-1.0f) * (-1) : -1.0f)) * (((Integer) obj).intValue() / 2.0f)));
        }
    }
}
