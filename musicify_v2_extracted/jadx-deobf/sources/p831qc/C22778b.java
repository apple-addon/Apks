package p831qc;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import mc.C20618O;
import p048C4.C0558f;
import p151H0.C1852h;
import p295O1.C4292f;
import p295O1.C4294h;
import p347Qb.C4777a;
import p480X2.C7607j;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: qc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22778b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f75872a = new C1852h(-888781099, a.f75873a, false);

    /* JADX INFO: renamed from: qc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f75873a = new a();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C20618O.f66915a.getClass();
                InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66925k, interfaceC25604n2);
                String str = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66937a;
                String str2 = str == null ? "" : str;
                String str3 = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66938b;
                String str4 = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66941e;
                String str5 = str4 == null ? "" : str4;
                boolean z10 = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66945i;
                C20618O.c cVar = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66947k;
                boolean z11 = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66948l;
                boolean z12 = ((C20618O.d) interfaceC25623t0M1089c.getValue()).f66949m;
                C25519E1 c25519e1 = C7607j.f25861a;
                C4292f c4292f = (C4292f) C13017o.m16736k(new C4292f(C4294h.m6476b(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a)), new C4292f(C4292f.m6471a(C4294h.m6477c(((C4294h) interfaceC25604n2.mo31835y(c25519e1)).f14582a), C21181b.f69015i) < 0 ? C21181b.f69010d : C21181b.f69009c));
                C4777a.f15977a.getClass();
                C22794r.m29117b(c4292f.f14580a, str2, str3, str5, z10, cVar, z11, z12, C4777a.m7054h(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }
}
