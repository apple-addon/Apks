package p088dk;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.l;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f56947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<?> f56948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56949c;

    public b(f fVar, d kClass) {
        l.g(kClass, "kClass");
        this.f56947a = fVar;
        this.f56948b = kClass;
        this.f56949c = fVar.f56961a + '<' + kClass.i() + '>';
    }

    @Override // p088dk.e
    public final boolean b() {
        return false;
    }

    @Override // p088dk.e
    public final int c(String name) {
        l.g(name, "name");
        return this.f56947a.c(name);
    }

    @Override // p088dk.e
    public final int d() {
        return this.f56947a.f56963c;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return this.f56947a.f56966f[i10];
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.f56947a.equals(bVar.f56947a) && l.c(bVar.f56948b, this.f56948b);
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        return this.f56947a.f56968h[i10];
    }

    @Override // p088dk.e
    public final e g(int i10) {
        return this.f56947a.f56967g[i10];
    }

    @Override // p088dk.e
    public final List<Annotation> getAnnotations() {
        return this.f56947a.f56964d;
    }

    @Override // p088dk.e
    public final i getKind() {
        return this.f56947a.f56962b;
    }

    @Override // p088dk.e
    public final String h() {
        return this.f56949c;
    }

    public final int hashCode() {
        return this.f56949c.hashCode() + (this.f56948b.hashCode() * 31);
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        return this.f56947a.f56969i[i10];
    }

    @Override // p088dk.e
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f56948b + ", original: " + this.f56947a + ')';
    }
}
