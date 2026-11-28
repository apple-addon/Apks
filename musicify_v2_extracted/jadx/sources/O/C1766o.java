package O;

import p506z0.C7012z0;

/* JADX INFO: renamed from: O.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1766o implements InterfaceC1739b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14143c = Float.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1768p<Object> f14144d;

    public C1766o(C1768p<Object> c1768p) {
        this.f14144d = c1768p;
    }

    @Override // O.InterfaceC1739b
    public final void a(float f10, float f11) {
        C1768p<Object> c1768p = this.f14144d;
        float fA = c1768p.f14169j.a();
        C7012z0 c7012z0 = c1768p.f14169j;
        c7012z0.o(f10);
        c1768p.f14170k.o(f11);
        if (Float.isNaN(fA)) {
            return;
        }
        boolean z10 = f10 >= fA;
        Y<Object> yC = c1768p.c();
        p506z0.C0 c10 = c1768p.f14166g;
        if (c7012z0.a() == yC.c(c10.getValue())) {
            Object objA = c1768p.c().a(c7012z0.a() + (z10 ? 1.0f : -1.0f), z10);
            if (objA == null) {
                objA = c10.getValue();
            }
            if (z10) {
                this.f14141a = c10.getValue();
                this.f14142b = objA;
            } else {
                this.f14141a = objA;
                this.f14142b = c10.getValue();
            }
        } else {
            Object objA2 = c1768p.c().a(c7012z0.a(), false);
            if (objA2 == null) {
                objA2 = c10.getValue();
            }
            Object objA3 = c1768p.c().a(c7012z0.a(), true);
            if (objA3 == null) {
                objA3 = c10.getValue();
            }
            this.f14141a = objA2;
            this.f14142b = objA3;
        }
        Y<Object> yC2 = c1768p.c();
        Object obj = this.f14141a;
        kotlin.jvm.internal.l.d(obj);
        float fC = yC2.c(obj);
        Y<Object> yC3 = c1768p.c();
        Object obj2 = this.f14142b;
        kotlin.jvm.internal.l.d(obj2);
        this.f14143c = Math.abs(fC - yC3.c(obj2));
        if (Math.abs(c7012z0.a() - c1768p.c().c(c10.getValue())) >= this.f14143c / 2.0f) {
            Object value = z10 ? this.f14142b : this.f14141a;
            if (value == null) {
                value = c10.getValue();
            }
            if (c1768p.f14160a.invoke(value).booleanValue()) {
                c10.setValue(value);
            }
        }
    }
}
