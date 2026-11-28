package p374s3;

import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import p287ni.a;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<?>[] f75178a;

    public b(e<?>... initializers) {
        l.g(initializers, "initializers");
        this.f75178a = initializers;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.lifecycle.e0.c
    public final b0 b(Class cls, d dVar) {
        e eVar;
        d dVarK = a.k(cls);
        e<?>[] eVarArr = this.f75178a;
        e[] initializers = (e[]) Arrays.copyOf(eVarArr, eVarArr.length);
        l.g(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                eVar = null;
                break;
            }
            eVar = initializers[i10];
            if (l.c(eVar.f75180a, dVarK)) {
                break;
            }
            i10++;
        }
        b0 b0Var = eVar != null ? (b0) eVar.f75181b.invoke(dVar) : null;
        if (b0Var != null) {
            return b0Var;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + dVarK.h()).toString());
    }
}
