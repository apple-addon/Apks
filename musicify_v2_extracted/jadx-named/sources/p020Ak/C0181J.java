package p020Ak;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: Ak.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0181J implements InterfaceC0180I {

    /* JADX INFO: renamed from: a */
    public static final C0181J f609a = new C0181J();

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return InterfaceC0180I.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof InterfaceC0180I;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@" + InterfaceC0180I.class.getName() + "()";
    }
}
