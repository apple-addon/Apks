package p064Ck;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p295O1.C4299m;
import p298O4.C4347D;
import p377S.C5546M0;
import p378S0.C5656f;
import p419U0.C6544d;
import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: Ck.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0652A implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2193a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2194b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2195c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2196d;

    public /* synthetic */ C0652A(Object obj, Object obj2, Object obj3, int i10) {
        this.f2193a = i10;
        this.f2194b = obj;
        this.f2195c = obj2;
        this.f2196d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2193a) {
            case 0:
                InterfaceC0700l item = (InterfaceC0700l) obj;
                C19981l.m26525g(item, "item");
                long jMo1265d = item.mo1265d();
                C6544d c6544dM5300e = C3408a.m5300e((((long) Float.floatToRawIntBits((int) (jMo1265d & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jMo1265d >> 32))) << 32), C4299m.m6495c(item.mo1264a()));
                C0663K c0663k = (C0663K) this.f2194b;
                return Boolean.valueOf(c0663k.f2224i.invoke((C6544d) this.f2195c, c6544dM5300e).booleanValue() && c0663k.f2233r.contains(item.getKey()) && ((Boolean) ((InterfaceC21233l) this.f2196d).invoke(item)).booleanValue());
            default:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                final long jM29134b = (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)))) << 32) | (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)))) & 4294967295L);
                final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f2195c;
                final C7880e c7880e = (C7880e) this.f2196d;
                final C7880e c7880e2 = (C7880e) this.f2194b;
                return drawWithCache.m8254d(new InterfaceC21233l() { // from class: la.R0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj2;
                        C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                        C5546M0 c5546m0 = new C5546M0(onDrawWithContent, 15);
                        C7880e c7880e3 = c7880e2;
                        long j10 = jM29134b;
                        onDrawWithContent.mo10051h1(j10, c7880e3, c5546m0);
                        if (!((Boolean) interfaceC21222a.invoke()).booleanValue()) {
                            onDrawWithContent.mo10051h1(j10, c7880e, new C4347D(onDrawWithContent, 10));
                        }
                        C7882g.m10332a(onDrawWithContent, c7880e3);
                        return Unit.f64582a;
                    }
                });
        }
    }
}
