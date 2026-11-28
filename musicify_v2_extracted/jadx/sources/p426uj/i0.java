package p426uj;

import Fi.g;
import Fi.o;
import Gj.p;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.n;
import wj.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {
    public static final H a(AbstractC6333z abstractC6333z) {
        l.g(abstractC6333z, "<this>");
        o0 o0VarK0 = abstractC6333z.K0();
        H h3 = o0VarK0 instanceof H ? (H) o0VarK0 : null;
        if (h3 != null) {
            return h3;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC6333z).toString());
    }

    public static final H b(H h3, List<? extends d0> newArguments, W newAttributes) {
        l.g(h3, "<this>");
        l.g(newArguments, "newArguments");
        l.g(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == h3.U()) {
            return h3;
        }
        if (newArguments.isEmpty()) {
            return h3.N0(newAttributes);
        }
        if (!(h3 instanceof i)) {
            return C.c(newAttributes, h3.n0(), newArguments, h3.I0(), null);
        }
        i iVar = (i) h3;
        String[] strArr = iVar.f82356g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new i(iVar.f82351b, iVar.f82352c, iVar.f82353d, newArguments, iVar.f82355f, strArr2);
    }

    public static AbstractC6333z c(AbstractC6333z abstractC6333z, List list, g gVar, int i10) {
        if ((i10 & 2) != 0) {
            gVar = abstractC6333z.getAnnotations();
        }
        l.g(abstractC6333z, "<this>");
        if ((list.isEmpty() || list == abstractC6333z.y()) && gVar == abstractC6333z.getAnnotations()) {
            return abstractC6333z;
        }
        W wU = abstractC6333z.U();
        if ((gVar instanceof o) && ((o) gVar).isEmpty()) {
            gVar = g.a.f4448a;
        }
        W wH = p.h(wU, gVar);
        o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof AbstractC6327t) {
            AbstractC6327t abstractC6327t = (AbstractC6327t) o0VarK0;
            return C.a(b(abstractC6327t.f77077b, list, wH), b(abstractC6327t.f77078c, list, wH));
        }
        if (o0VarK0 instanceof H) {
            return b((H) o0VarK0, list, wH);
        }
        throw new n();
    }

    public static /* synthetic */ H d(H h3, List list, W w, int i10) {
        if ((i10 & 1) != 0) {
            list = h3.y();
        }
        if ((i10 & 2) != 0) {
            w = h3.U();
        }
        return b(h3, list, w);
    }
}
