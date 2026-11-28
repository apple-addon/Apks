package U4;

import K.C1570y0;
import T4.B;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1570y0 f22056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e<Object> f22057b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C1570y0 c1570y0, e eVar) {
        super(1);
        this.f22056a = c1570y0;
        this.f22057b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        C1570y0 c1570y0 = this.f22056a;
        Object obj = ((B) this.f22057b.f22067d.getValue()).get(iIntValue);
        return obj == null ? i.f22081a : c1570y0.invoke(obj);
    }
}
