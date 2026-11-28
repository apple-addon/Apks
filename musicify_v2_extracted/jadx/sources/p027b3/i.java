package p027b3;

import F3.m;
import H0.h;
import H0.i;
import V0.C2558y;
import W.w0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.o;
import p135g3.C4987a;
import p308oi.p;
import p308oi.q;
import p331q0.C5775o;
import p331q0.C5777p;
import p331q0.C5790w;
import p331q0.C5792x;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35011c;

    public /* synthetic */ i(Object obj, int i10, Object obj2) {
        this.f35009a = i10;
        this.f35010b = obj;
        this.f35011c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35009a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    int i10 = 0;
                    for (Object obj3 : (ArrayList) this.f35010b) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            o.z();
                            throw null;
                        }
                        Pair pair = (Pair) obj3;
                        Long l = (Long) pair.component1();
                        q qVar = (q) pair.component2();
                        Long l10 = (l == null || l.longValue() != Long.MIN_VALUE) ? l : null;
                        long jLongValue = l10 != null ? l10.longValue() : (-4611686018427387904L) - ((long) i10);
                        if (jLongValue == Long.MIN_VALUE) {
                            throw new IllegalStateException("Implicit list item ids exhausted.");
                        }
                        t.b(jLongValue, (C4987a) this.f35011c, H0.i.c(1419565165, true, new j(qVar, 0), interfaceC6988n), interfaceC6988n, BR.showDescription);
                        i10 = i11;
                    }
                }
                return Unit.f62964a;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    T t9 = C5790w.f69320a;
                    long j10 = ((C2558y) interfaceC6988n2.y(C5792x.f69329a)).f23313a;
                    P0 p0B = t9.b(Float.valueOf((!((C5775o) interfaceC6988n2.y(C5777p.f69253a)).d() ? ((double) m.D(j10)) < 0.5d : ((double) m.D(j10)) > 0.5d) ? 0.87f : 1.0f));
                    final h hVar = (h) this.f35011c;
                    final h hVar2 = (h) this.f35010b;
                    F.a(p0B, H0.i.c(1236486620, true, new p() { // from class: q0.O0
                        @Override // p308oi.p
                        public final Object invoke(Object obj4, Object obj5) {
                            InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                g1.a(((h1) interfaceC6988n3.y(i1.f69200b)).f69190j, i.c(1789628237, true, new w0(hVar2, hVar, 2), interfaceC6988n3), interfaceC6988n3, 48);
                            } else {
                                interfaceC6988n3.I();
                            }
                            return Unit.f62964a;
                        }
                    }, interfaceC6988n2), interfaceC6988n2, 56);
                } else {
                    interfaceC6988n2.I();
                }
                return Unit.f62964a;
        }
    }
}
