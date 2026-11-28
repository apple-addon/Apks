package dk;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: dk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18174b implements InterfaceC18177e {

    /* JADX INFO: renamed from: a */
    public final C18178f f58458a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23815d<?> f58459b;

    /* JADX INFO: renamed from: c */
    public final String f58460c;

    public C18174b(C18178f c18178f, InterfaceC23815d kClass) {
        C19981l.m26525g(kClass, "kClass");
        this.f58458a = c18178f;
        this.f58459b = kClass;
        this.f58460c = c18178f.f58472a + '<' + kClass.mo26515i() + '>';
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: b */
    public final boolean mo24195b() {
        return false;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        return this.f58458a.mo24196c(name);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return this.f58458a.f58474c;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return this.f58458a.f58477f[i10];
    }

    public final boolean equals(Object obj) {
        C18174b c18174b = obj instanceof C18174b ? (C18174b) obj : null;
        return c18174b != null && this.f58458a.equals(c18174b.f58458a) && C19981l.m26521c(c18174b.f58459b, this.f58459b);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        return this.f58458a.f58479h[i10];
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        return this.f58458a.f58478g[i10];
    }

    @Override // dk.InterfaceC18177e
    public final List<Annotation> getAnnotations() {
        return this.f58458a.f58475d;
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return this.f58458a.f58473b;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f58460c;
    }

    public final int hashCode() {
        return this.f58460c.hashCode() + (this.f58459b.hashCode() * 31);
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        return this.f58458a.f58480i[i10];
    }

    @Override // dk.InterfaceC18177e
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f58459b + ", original: " + this.f58458a + ')';
    }
}
