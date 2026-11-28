package p483xi;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p445vi.g;
import p445vi.l;
import p503yi.AbstractC6943p;
import p503yi.a0;
import p503yi.p0;
import p523zi.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    /* JADX WARN: Type inference failed for: r1v3, types: [ai.k, java.lang.Object] */
    public static final Field a(l<?> lVar) {
        kotlin.jvm.internal.l.g(lVar, "<this>");
        a0<?> a0VarC = p0.c(lVar);
        if (a0VarC != null) {
            return (Field) a0VarC.l.getValue();
        }
        return null;
    }

    public static final Method b(g<?> gVar) {
        h<?> hVarN;
        kotlin.jvm.internal.l.g(gVar, "<this>");
        AbstractC6943p abstractC6943pA = p0.a(gVar);
        Member memberA = (abstractC6943pA == null || (hVarN = abstractC6943pA.n()) == null) ? null : hVarN.a();
        if (memberA instanceof Method) {
            return (Method) memberA;
        }
        return null;
    }
}
