package fk;

import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18556j0 implements InterfaceC18177e, InterfaceC18559l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18177e f59876a;

    /* JADX INFO: renamed from: b */
    public final String f59877b;

    /* JADX INFO: renamed from: c */
    public final Set<String> f59878c;

    public C18556j0(InterfaceC18177e original) {
        C19981l.m26525g(original, "original");
        this.f59876a = original;
        this.f59877b = original.mo24201h() + '?';
        this.f59878c = C18538a0.m24718a(original);
    }

    @Override // fk.InterfaceC18559l
    /* JADX INFO: renamed from: a */
    public final Set<String> mo24203a() {
        return this.f59878c;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: b */
    public final boolean mo24195b() {
        return true;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        return this.f59876a.mo24196c(name);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return this.f59876a.mo24197d();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return this.f59876a.mo24198e(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18556j0) {
            return C19981l.m26521c(this.f59876a, ((C18556j0) obj).f59876a);
        }
        return false;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        return this.f59876a.mo24199f(i10);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        return this.f59876a.mo24200g(i10);
    }

    @Override // dk.InterfaceC18177e
    public final List<Annotation> getAnnotations() {
        return this.f59876a.getAnnotations();
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return this.f59876a.getKind();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f59877b;
    }

    public final int hashCode() {
        return this.f59876a.hashCode() * 31;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        return this.f59876a.mo24202i(i10);
    }

    @Override // dk.InterfaceC18177e
    public final boolean isInline() {
        return this.f59876a.isInline();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f59876a);
        sb2.append('?');
        return sb2.toString();
    }
}
