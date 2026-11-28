package Oi;

import Ei.InterfaceC1077j;
import Ui.InterfaceC2501b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import p042bi.G;
import p042bi.p;
import p042bi.y;
import p190ij.C5079b;
import p503yi.C6951y;
import p503yi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15185b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f15184a = i10;
        this.f15185b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        C5079b c5079bA;
        Object obj = this.f15185b;
        switch (this.f15184a) {
            case 0:
                InterfaceC2501b interfaceC2501b = ((m) obj).f15168d;
                if (interfaceC2501b instanceof Ui.e) {
                    Object obj2 = f.f15175a;
                    c5079bA = f.a(((Ui.e) interfaceC2501b).b());
                } else if (interfaceC2501b instanceof Ui.m) {
                    Object obj3 = f.f15175a;
                    c5079bA = f.a(Bd.c.l(interfaceC2501b));
                } else {
                    c5079bA = null;
                }
                Map mapO = c5079bA != null ? G.o(new Pair(d.f15171b, c5079bA)) : null;
                return mapO == null ? y.f36259a : mapO;
            default:
                C6951y c6951y = (C6951y) obj;
                Collection<InterfaceC1077j> collectionN = c6951y.n();
                ArrayList arrayList = new ArrayList(p.A(collectionN, 10));
                Iterator<T> it = collectionN.iterator();
                while (it.hasNext()) {
                    arrayList.add(new H(c6951y, (InterfaceC1077j) it.next()));
                }
                return arrayList;
        }
    }
}
