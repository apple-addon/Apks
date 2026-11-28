package p865s3;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: s3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23016b implements C9165e0.c {

    /* JADX INFO: renamed from: a */
    public final C23019e<?>[] f76904a;

    public C23016b(C23019e<?>... initializers) {
        C19981l.m26525g(initializers, "initializers");
        this.f76904a = initializers;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: b */
    public final AbstractC9159b0 mo12802b(Class cls, C23018d c23018d) {
        C23019e c23019e;
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(cls);
        C23019e<?>[] c23019eArr = this.f76904a;
        C23019e[] initializers = (C23019e[]) Arrays.copyOf(c23019eArr, c23019eArr.length);
        C19981l.m26525g(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                c23019e = null;
                break;
            }
            c23019e = initializers[i10];
            if (C19981l.m26521c(c23019e.f76906a, interfaceC23815dM27454k)) {
                break;
            }
            i10++;
        }
        AbstractC9159b0 abstractC9159b0 = c23019e != null ? (AbstractC9159b0) c23019e.f76907b.invoke(c23018d) : null;
        if (abstractC9159b0 != null) {
            return abstractC9159b0;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + interfaceC23815dM27454k.mo26514h()).toString());
    }
}
