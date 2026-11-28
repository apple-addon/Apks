package fk;

import java.lang.Enum;

/* JADX INFO: renamed from: fk.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4981y<T extends java.lang.Enum<T>> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f58375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fk.C4980x f58376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f58377c;

    public C4981y(java.lang.String r2, T[] r3) {
            r1 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f58375a = r3
            com.apple.android.music.collection2.fragment.b r3 = new com.apple.android.music.collection2.fragment.b
            r0 = 1
            r3.<init>(r1, r0, r2)
            ai.t r2 = p020ai.l.b(r3)
            r1.f58377c = r2
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r4) {
            r3 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r4, r0)
            dk.e r0 = r3.getDescriptor()
            int r4 = r4.O(r0)
            T extends java.lang.Enum<T>[] r0 = r3.f58375a
            if (r4 < 0) goto L17
            int r1 = r0.length
            if (r4 >= r1) goto L17
            r3 = r0[r4]
            return r3
        L17:
            bk.i r1 = new bk.i
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r4 = " is not among valid "
            r2.append(r4)
            dk.e r3 = r3.getDescriptor()
            java.lang.String r3 = r3.h()
            r2.append(r3)
            java.lang.String r3 = " enum values, values size is "
            r2.append(r3)
            int r3 = r0.length
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r1.<init>(r3)
            throw r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            ai.t r0 = r0.f58377c
            java.lang.Object r0 = r0.getValue()
            dk.e r0 = (p088dk.e) r0
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Enum r5 = (java.lang.Enum) r5
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r5, r0)
            T extends java.lang.Enum<T>[] r0 = r3.f58375a
            int r1 = p042bi.n.Y(r0, r5)
            r2 = -1
            if (r1 == r2) goto L1d
            dk.e r3 = r3.getDescriptor()
            r4.G(r3, r1)
            return
        L1d:
            bk.i r4 = new bk.i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = " is not a valid enum "
            r1.append(r5)
            dk.e r3 = r3.getDescriptor()
            java.lang.String r3 = r3.h()
            r1.append(r3)
            java.lang.String r3 = ", must be one of "
            r1.append(r3)
            java.lang.String r3 = java.util.Arrays.toString(r0)
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r4.<init>(r3)
            throw r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlinx.serialization.internal.EnumSerializer<"
            r0.<init>(r1)
            dk.e r2 = r2.getDescriptor()
            java.lang.String r2 = r2.h()
            r0.append(r2)
            r2 = 62
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
