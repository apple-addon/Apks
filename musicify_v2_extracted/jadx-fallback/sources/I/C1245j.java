package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1245j<T, V extends I.AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C1253n<T, V> f6777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.EnumC1243i f6778b;

    public C1245j(I.C1253n<T, V> r1, I.EnumC1243i r2) {
            r0 = this;
            r0.<init>()
            r0.f6777a = r1
            r0.f6778b = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationResult(endReason="
            r0.<init>(r1)
            I.i r1 = r2.f6778b
            r0.append(r1)
            java.lang.String r1 = ", endState="
            r0.append(r1)
            I.n<T, V extends I.s> r2 = r2.f6777a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
