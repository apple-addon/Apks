package Ak;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f632a = new J();

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return I.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof I;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@" + I.class.getName() + "()";
    }
}
