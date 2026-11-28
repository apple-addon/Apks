package Ei;

import p484xj.g;

/* JADX INFO: renamed from: Ei.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1089w<Type extends p484xj.g> extends l0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.f f3474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f3475b;

    public C1089w(p087dj.f underlyingPropertyName, Type underlyingType) {
        kotlin.jvm.internal.l.g(underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.l.g(underlyingType, "underlyingType");
        this.f3474a = underlyingPropertyName;
        this.f3475b = underlyingType;
    }

    @Override // Ei.l0
    public final boolean a(p087dj.f fVar) {
        return kotlin.jvm.internal.l.c(this.f3474a, fVar);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f3474a + ", underlyingType=" + this.f3475b + ')';
    }
}
