package Ki;

import Ui.InterfaceC2500a;
import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends x implements Ui.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f11220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation[] f11221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11223d;

    public I(G g10, Annotation[] reflectAnnotations, String str, boolean z10) {
        kotlin.jvm.internal.l.g(reflectAnnotations, "reflectAnnotations");
        this.f11220a = g10;
        this.f11221b = reflectAnnotations;
        this.f11222c = str;
        this.f11223d = z10;
    }

    @Override // Ui.z
    public final boolean d() {
        return this.f11223d;
    }

    @Override // Ui.d
    public final Collection getAnnotations() {
        return B3.h.k(this.f11221b);
    }

    @Override // Ui.z
    public final p087dj.f getName() {
        String str = this.f11222c;
        if (str != null) {
            return p087dj.f.n(str);
        }
        return null;
    }

    @Override // Ui.z
    public final Ui.w getType() {
        return this.f11220a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        J3.I.b(I.class, sb2, ": ");
        sb2.append(this.f11223d ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(this.f11220a);
        return sb2.toString();
    }

    @Override // Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return B3.h.j(this.f11221b, fqName);
    }
}
