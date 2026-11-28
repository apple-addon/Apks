package Ki;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: Ki.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1636i extends AbstractC1635h implements Ui.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation f11246b;

    public C1636i(p087dj.f fVar, Annotation annotation) {
        super(fVar);
        this.f11246b = annotation;
    }

    @Override // Ui.c
    public final C1634g getAnnotation() {
        return new C1634g(this.f11246b);
    }
}
