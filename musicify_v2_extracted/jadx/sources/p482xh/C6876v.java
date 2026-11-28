package p482xh;

import O1.c;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: xh.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6876v extends n implements l<Integer, Y<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f84098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P<Object> f84099c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6876v(int i10, c cVar, P<Object> p8) {
        super(1);
        this.f84097a = i10;
        this.f84098b = cVar;
        this.f84099c = p8;
    }

    @Override // p308oi.l
    public final Y<Object> invoke(Integer num) {
        W<Object> w = new W<>(this.f84097a, num.intValue(), this.f84098b);
        this.f84099c.f83965a.f83968b.invoke(w);
        if (w.f83989d.isEmpty()) {
            throw new IllegalArgumentException("No bottom sheet values provided!");
        }
        C6875u c6875u = new C6875u(w);
        Z<Object> z10 = new Z<>();
        c6875u.invoke(z10);
        return new a0(z10.f83993a);
    }
}
