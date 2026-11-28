package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends com.google.android.gms.internal.play_billing.D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f53977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53979e;

    public N(java.lang.Object[] r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f53977c = r1
            r0.f53978d = r2
            r0.f53979e = r3
            return
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53979e
            com.google.android.gms.internal.play_billing.r.a(r2, r0)
            int r2 = r2 + r2
            int r0 = r1.f53978d
            int r2 = r2 + r0
            java.lang.Object[] r1 = r1.f53977c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53979e
            return r0
    }
}
