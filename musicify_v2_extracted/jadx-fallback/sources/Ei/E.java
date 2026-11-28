package Ei;

import p484xj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<Type extends p484xj.g> extends Ei.l0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f3399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<p087dj.f, Type> f3400b;

    public E(java.util.ArrayList r3) {
            r2 = this;
            r2.<init>()
            r2.f3399a = r3
            java.util.Map r0 = p042bi.H.y(r3)
            int r1 = r0.size()
            int r3 = r3.size()
            if (r1 != r3) goto L16
            r2.f3400b = r0
            return
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Some properties have the same names"
            r2.<init>(r3)
            throw r2
    }

    @Override // Ei.l0
    public final boolean a(p087dj.f r1) {
            r0 = this;
            java.util.Map<dj.f, Type extends xj.g> r0 = r0.f3400b
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.f3399a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
