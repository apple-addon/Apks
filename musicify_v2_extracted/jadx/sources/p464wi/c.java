package p464wi;

import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.o;
import p042bi.p;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.O;
import p426uj.W;
import p426uj.Y;
import p426uj.d0;
import p426uj.f0;
import p426uj.p0;
import p445vi.r;
import p445vi.s;
import p503yi.C6951y;
import p503yi.e0;
import p503yi.h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82342a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f82342a = iArr;
        }
    }

    public static final e0 a(C6951y c6951y, boolean z10) {
        d0 o10;
        x xVar = x.f36258a;
        InterfaceC1075h descriptor = c6951y.getDescriptor();
        if (descriptor == null) {
            throw new h0("Cannot create type for an unsupported classifier: " + c6951y + " (" + C6951y.class + ')');
        }
        Y yI = descriptor.i();
        l.f(yI, "getTypeConstructor(...)");
        List<g0> parameters = yI.getParameters();
        l.f(parameters, "getParameters(...)");
        if (parameters.size() != 0) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but 0 were provided.");
        }
        W.f77019b.getClass();
        W w = W.f77020c;
        List<g0> parameters2 = yI.getParameters();
        l.f(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(p.A(xVar, 10));
        Iterator<E> it = xVar.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                return new e0(C.c(w, yI, arrayList, z10, null), null);
            }
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            r rVar = (r) next;
            e0 e0Var = rVar.f77889b;
            AbstractC6333z abstractC6333z = e0Var != null ? e0Var.f85726a : null;
            s sVar = rVar.f77888a;
            int i12 = sVar == null ? -1 : a.f82342a[sVar.ordinal()];
            if (i12 == -1) {
                g0 g0Var = parameters2.get(i10);
                l.f(g0Var, "get(...)");
                o10 = new O(g0Var);
            } else if (i12 == 1) {
                p0 p0Var = p0.INVARIANT;
                l.d(abstractC6333z);
                o10 = new f0(abstractC6333z, p0Var);
            } else if (i12 == 2) {
                p0 p0Var2 = p0.IN_VARIANCE;
                l.d(abstractC6333z);
                o10 = new f0(abstractC6333z, p0Var2);
            } else {
                if (i12 != 3) {
                    throw new n();
                }
                p0 p0Var3 = p0.OUT_VARIANCE;
                l.d(abstractC6333z);
                o10 = new f0(abstractC6333z, p0Var3);
            }
            arrayList.add(o10);
            i10 = i11;
        }
    }
}
