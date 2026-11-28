package Fi;

import Ei.InterfaceC1072e;
import Ei.b0;
import java.util.Map;
import p426uj.AbstractC6333z;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f4438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<p087dj.f, p190ij.g<?>> f4439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f4440c;

    public c(H h3, Map map, b0 b0Var) {
        if (h3 == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        this.f4438a = h3;
        this.f4439b = map;
        this.f4440c = b0Var;
    }

    public static /* synthetic */ void d(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Fi.b
    public final Map<p087dj.f, p190ij.g<?>> a() {
        Map<p087dj.f, p190ij.g<?>> map = this.f4439b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
    }

    @Override // Fi.b
    public final p087dj.c c() {
        InterfaceC1072e interfaceC1072eD = p232kj.d.d(this);
        if (interfaceC1072eD != null) {
            if (wj.l.f(interfaceC1072eD)) {
                interfaceC1072eD = null;
            }
            if (interfaceC1072eD != null) {
                return p232kj.d.c(interfaceC1072eD);
            }
        }
        return null;
    }

    @Override // Fi.b
    public final AbstractC6333z getType() {
        H h3 = this.f4438a;
        if (h3 != null) {
            return h3;
        }
        d(3);
        throw null;
    }

    @Override // Fi.b
    public final b0 h() {
        b0 b0Var = this.f4440c;
        if (b0Var != null) {
            return b0Var;
        }
        d(5);
        throw null;
    }

    public final String toString() {
        return p130fj.n.f58189a.x(this, null);
    }
}
