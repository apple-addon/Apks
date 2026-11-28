package p426uj;

import Dj.e;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p484xj.f;
import p484xj.g;
import p484xj.k;
import vj.b;

/* JADX INFO: renamed from: uj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6311c {
    public static boolean a(X x10, g type, X.b supertypesPolicy) {
        l.g(type, "type");
        l.g(supertypesPolicy, "supertypesPolicy");
        b bVar = x10.f77023c;
        if ((bVar.M(type) && !bVar.g0(type)) || bVar.a0(type)) {
            return true;
        }
        x10.b();
        ArrayDeque<g> arrayDeque = x10.f77027g;
        l.d(arrayDeque);
        e eVar = x10.f77028h;
        l.d(eVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            g gVarPop = arrayDeque.pop();
            l.d(gVarPop);
            if (eVar.add(gVarPop)) {
                X.b bVar2 = bVar.g0(gVarPop) ? X.b.c.f77030a : supertypesPolicy;
                if (l.c(bVar2, X.b.c.f77030a)) {
                    bVar2 = null;
                }
                if (bVar2 == null) {
                    continue;
                } else {
                    Iterator<f> it = bVar.n(bVar.z(gVarPop)).iterator();
                    while (it.hasNext()) {
                        g gVarA = bVar2.a(x10, it.next());
                        if ((bVar.M(gVarA) && !bVar.g0(gVarA)) || bVar.a0(gVarA)) {
                            x10.a();
                            return true;
                        }
                        arrayDeque.add(gVarA);
                    }
                }
            }
        }
        x10.a();
        return false;
    }

    public static boolean b(X x10, g gVar, k kVar) {
        b bVar = x10.f77023c;
        if (bVar.x(gVar)) {
            return true;
        }
        if (bVar.g0(gVar)) {
            return false;
        }
        if (x10.f77022b && bVar.c0(gVar)) {
            return true;
        }
        return bVar.Z(bVar.z(gVar), kVar);
    }
}
