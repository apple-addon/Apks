package U4;

import O.C1769p0;
import T4.B;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements l<Integer, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1769p0 f22058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e<Object> f22059b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C1769p0 c1769p0, e eVar) {
        super(1);
        this.f22058a = c1769p0;
        this.f22059b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Integer num) {
        int iIntValue = num.intValue();
        C1769p0 c1769p0 = this.f22058a;
        Object obj = ((B) this.f22059b.f22067d.getValue()).get(iIntValue);
        return obj == null ? new j(iIntValue) : c1769p0.invoke(obj);
    }
}
