package Ki;

import Ui.InterfaceC2500a;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends x implements Ui.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f11215a;

    public D(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f11215a = fqName;
    }

    @Override // Ui.t
    public final p087dj.c c() {
        return this.f11215a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            return kotlin.jvm.internal.l.c(this.f11215a, ((D) obj).f11215a);
        }
        return false;
    }

    @Override // Ui.d
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return p042bi.x.f36258a;
    }

    public final int hashCode() {
        return this.f11215a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        J3.I.b(D.class, sb2, ": ");
        sb2.append(this.f11215a);
        return sb2.toString();
    }

    @Override // Ui.d
    public final InterfaceC2500a x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return null;
    }

    @Override // Ui.t
    public final void B(p308oi.l lVar) {
    }
}
