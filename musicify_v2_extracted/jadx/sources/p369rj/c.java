package p369rj;

import Ei.D;
import Yi.l;
import Zi.b;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import p109ej.d;
import p109ej.f;
import p109ej.j;
import p348qj.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p implements Bi.c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:19:0x0054  */
        public static c a(p087dj.c fqName, p408tj.c cVar, D module, InputStream inputStream) throws IOException {
            l lVar;
            p109ej.p pVar;
            kotlin.jvm.internal.l.g(fqName, "fqName");
            kotlin.jvm.internal.l.g(module, "module");
            try {
                Zi.a aVar = Zi.a.f28593f;
                Zi.a aVarA = Zi.a.C0326a.a(inputStream);
                Zi.a ourVersion = Zi.a.f28593f;
                kotlin.jvm.internal.l.g(ourVersion, "ourVersion");
                int i10 = aVarA.f29133c;
                int i11 = ourVersion.f29133c;
                int i12 = ourVersion.f29132b;
                int i13 = aVarA.f29132b;
                if (i13 == 0) {
                    if (i12 == 0 && i10 == i11) {
                        f fVar = new f();
                        b.a(fVar);
                        l.a aVar2 = l.l;
                        aVar2.getClass();
                        d dVar = new d(inputStream);
                        pVar = (p109ej.p) aVar2.a(dVar, fVar);
                        try {
                            dVar.a(0);
                            p109ej.b.b(pVar);
                            lVar = (l) pVar;
                        } catch (j e10) {
                            e10.f57396a = pVar;
                            throw e10;
                        }
                    } else {
                        lVar = null;
                    }
                } else if (i13 != i12 || i10 > i11) {
                    lVar = null;
                } else {
                    f fVar2 = new f();
                    b.a(fVar2);
                    l.a aVar3 = l.l;
                    aVar3.getClass();
                    d dVar2 = new d(inputStream);
                    pVar = (p109ej.p) aVar3.a(dVar2, fVar2);
                    dVar2.a(0);
                    p109ej.b.b(pVar);
                    lVar = (l) pVar;
                }
                Pair pair = new Pair(lVar, aVarA);
                inputStream.close();
                l lVar2 = (l) pair.component1();
                Zi.a aVar4 = (Zi.a) pair.component2();
                if (lVar2 != null) {
                    return new c(fqName, cVar, module, lVar2, aVar4);
                }
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + aVar4 + ". Please update Kotlin");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(inputStream, th2);
                    throw th3;
                }
            }
        }
    }

    @Override // Hi.P, Hi.AbstractC1219s
    public final String toString() {
        return "builtins package fragment for " + this.f6418e + " from " + p232kj.d.j(this);
    }
}
