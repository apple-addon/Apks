package Ji;

import Gj.p;
import I.InterfaceC1274y;
import K.C1522a;
import Nj.C1709l;
import O.i1;
import P.n;
import Re.C1957o0;
import Re.G0;
import Re.N0;
import Ve.InterfaceC2602e;
import com.google.android.gms.internal.measurement.a6;
import java.util.List;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements P.b, InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9410a;

    public /* synthetic */ d(Object obj) {
        this.f9410a = obj;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static java.util.ArrayList d(Ji.d r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ji.d.d(Ji.d, java.lang.String):java.util.ArrayList");
    }

    @Override // P.b
    public Object a(i1.a aVar, Float f10, Float f11, C1522a c1522a, P.h hVar) {
        Object objA = n.a(aVar, f10.floatValue(), p.b(0.0f, f11.floatValue(), 28), (InterfaceC1274y) this.f9410a, c1522a, hVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : (P.a) objA;
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        Exception excJ = kVar.j();
        C1709l c1709l = (C1709l) this.f9410a;
        if (excJ != null) {
            c1709l.resumeWith(r.a(excJ));
        } else if (kVar.m()) {
            c1709l.q(null);
        } else {
            c1709l.resumeWith(kVar.k());
        }
    }

    public Y1.c c() {
        String str = (String) this.f9410a;
        return str != null ? Y1.h.s(str) : Y1.h.s("wrap");
    }

    public void e(a6 a6Var, String str, List list, boolean z10, boolean z11) {
        C1957o0 c1957o0;
        int i10 = N0.f17483a[a6Var.ordinal()];
        G0 g10 = (G0) this.f9410a;
        if (i10 == 1) {
            c1957o0 = g10.j().f17997y;
        } else if (i10 != 2) {
            if (i10 != 3) {
                c1957o0 = i10 != 4 ? g10.j().f17996x : g10.j().f17987H;
            } else if (z10) {
                c1957o0 = g10.j().f17995k;
            } else {
                c1957o0 = !z11 ? g10.j().l : g10.j().f17994j;
            }
        } else if (z10) {
            c1957o0 = g10.j().f17992g;
        } else {
            c1957o0 = !z11 ? g10.j().f17993h : g10.j().f17991f;
        }
        int size = list.size();
        if (size == 1) {
            c1957o0.a(list.get(0), str);
            return;
        }
        if (size == 2) {
            c1957o0.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c1957o0.b(str);
        } else {
            c1957o0.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public d(String str, String str2) {
        this.f9410a = str;
    }
}
