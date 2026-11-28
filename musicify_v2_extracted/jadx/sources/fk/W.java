package fk;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f58287a = new W();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final dk.j.d f58288b = dk.j.d.f56979a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f58289c = "kotlin.Nothing";

    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // p088dk.e
    public final int d() {
        return 0;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // p088dk.e
    public final p088dk.e g(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
        return f58288b;
    }

    @Override // p088dk.e
    public final String h() {
        return f58289c;
    }

    public final int hashCode() {
        return (f58288b.hashCode() * 31) + f58289c.hashCode();
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
