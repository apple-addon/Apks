package Ei;

import p484xj.g;

/* JADX INFO: renamed from: Ei.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1089w<Type extends p484xj.g> extends Ei.l0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.f f3474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f3475b;

    public C1089w(p087dj.f r2, Type r3) {
            r1 = this;
            java.lang.String r0 = "underlyingPropertyName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "underlyingType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f3474a = r2
            r1.f3475b = r3
            return
    }

    @Override // Ei.l0
    public final boolean a(p087dj.f r1) {
            r0 = this;
            dj.f r0 = r0.f3474a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InlineClassRepresentation(underlyingPropertyName="
            r0.<init>(r1)
            dj.f r1 = r2.f3474a
            r0.append(r1)
            java.lang.String r1 = ", underlyingType="
            r0.append(r1)
            Type extends xj.g r2 = r2.f3475b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
