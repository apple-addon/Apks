package Ck;

import O4.D;
import S.M0;
import X0.c;
import Y0.e;
import Y0.g;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2198d;

    public /* synthetic */ A(Object obj, Object obj2, Object obj3, int i10) {
        this.f2195a = i10;
        this.f2196b = obj;
        this.f2197c = obj2;
        this.f2198d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2195a) {
            case 0:
                InterfaceC1027l item = (InterfaceC1027l) obj;
                kotlin.jvm.internal.l.g(item, "item");
                long jD = item.d();
                U0.d dVarE = L0.a.e((((long) Float.floatToRawIntBits((int) (jD & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jD >> 32))) << 32), O1.m.c(item.a()));
                K k10 = (K) this.f2196b;
                return Boolean.valueOf(k10.f2226i.invoke((U0.d) this.f2197c, dVarE).booleanValue() && k10.f2234r.contains(item.getKey()) && ((Boolean) ((p308oi.l) this.f2198d).invoke(item)).booleanValue());
            default:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                final long jB = (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)))) << 32) | (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)))) & 4294967295L);
                final p308oi.a aVar = (p308oi.a) this.f2197c;
                final Y0.e eVar = (Y0.e) this.f2198d;
                final Y0.e eVar2 = (Y0.e) this.f2196b;
                return drawWithCache.d(new p308oi.l() { // from class: la.R0
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        c onDrawWithContent = (c) obj2;
                        l.g(onDrawWithContent, "$this$onDrawWithContent");
                        M0 m10 = new M0(onDrawWithContent, 15);
                        e eVar3 = eVar2;
                        long j10 = jB;
                        onDrawWithContent.h1(j10, eVar3, m10);
                        if (!((Boolean) aVar.invoke()).booleanValue()) {
                            onDrawWithContent.h1(j10, eVar, new D(onDrawWithContent, 10));
                        }
                        g.a(onDrawWithContent, eVar3);
                        return Unit.f62964a;
                    }
                });
        }
    }
}
