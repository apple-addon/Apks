package p025b1;

import O1.c;
import U0.f;
import V0.r;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final void a(c cVar, k kVar) {
        int size = kVar.f34958k.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = kVar.f34958k.get(i10);
            if (mVar instanceof p) {
                f fVar = new f();
                p pVar = (p) mVar;
                fVar.f34855d = pVar.f34969b;
                fVar.f34864n = true;
                fVar.c();
                fVar.f34869s.y(pVar.f34970c);
                fVar.c();
                fVar.c();
                fVar.f34853b = pVar.f34971d;
                fVar.c();
                fVar.f34854c = pVar.f34972e;
                fVar.c();
                fVar.f34858g = pVar.f34973f;
                fVar.c();
                fVar.f34856e = pVar.f34974g;
                fVar.c();
                fVar.f34857f = pVar.f34975h;
                fVar.f34865o = true;
                fVar.c();
                fVar.f34859h = pVar.f34976j;
                fVar.f34865o = true;
                fVar.c();
                fVar.f34860i = pVar.f34977k;
                fVar.f34865o = true;
                fVar.c();
                fVar.f34861j = pVar.l;
                fVar.f34865o = true;
                fVar.c();
                fVar.f34862k = pVar.f34978x;
                fVar.f34866p = true;
                fVar.c();
                fVar.l = pVar.f34979y;
                fVar.f34866p = true;
                fVar.c();
                fVar.f34863m = pVar.f34967H;
                fVar.f34866p = true;
                fVar.c();
                cVar.e(i10, fVar);
            } else if (mVar instanceof k) {
                c cVar2 = new c();
                k kVar2 = (k) mVar;
                cVar2.f34811k = kVar2.f34949a;
                cVar2.c();
                cVar2.l = kVar2.f34950b;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34814o = kVar2.f34953e;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34815p = kVar2.f34954f;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34816q = kVar2.f34955g;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34817r = kVar2.f34956h;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34812m = kVar2.f34951c;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34813n = kVar2.f34952d;
                cVar2.f34818s = true;
                cVar2.c();
                cVar2.f34806f = kVar2.f34957j;
                cVar2.f34807g = true;
                cVar2.c();
                a(cVar2, kVar2);
                cVar.e(i10, cVar2);
            }
        }
    }

    public static final n b(d dVar, InterfaceC6988n interfaceC6988n) {
        c cVar = (c) interfaceC6988n.y(C5675o0.f67966h);
        boolean zF = interfaceC6988n.f((((long) Float.floatToRawIntBits(cVar.getDensity())) & 4294967295L) | (((long) Float.floatToRawIntBits(dVar.f34830j)) << 32));
        Object objA = interfaceC6988n.A();
        if (zF || objA == InterfaceC6988n.a.f86081a) {
            c cVar2 = new c();
            a(cVar2, dVar.f34826f);
            Unit unit = Unit.f62964a;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(cVar.A1(dVar.f34822b))) << 32) | (((long) Float.floatToRawIntBits(cVar.A1(dVar.f34823c))) & 4294967295L);
            float fIntBitsToFloat = dVar.f34824d;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            float fIntBitsToFloat2 = dVar.f34825e;
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
            n nVar = new n(cVar2);
            long j10 = dVar.f34827g;
            r rVar = j10 != 16 ? new r(j10, dVar.f34828h) : null;
            nVar.f34961f.setValue(new f(jFloatToRawIntBits));
            nVar.f34962g.setValue(Boolean.valueOf(dVar.f34829i));
            j jVar = nVar.f34963h;
            jVar.f34940g.setValue(rVar);
            jVar.f34942i.setValue(new f(jFloatToRawIntBits2));
            jVar.f34936c = dVar.f34821a;
            interfaceC6988n.t(nVar);
            objA = nVar;
        }
        return (n) objA;
    }
}
