package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4376d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4376d f53095e = new C4376d(new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f53096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f53097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f53098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53099d;

    public C4376d(int[] iArr, Object[] objArr, boolean z10) {
        this.f53098c = -1;
        this.f53096a = iArr;
        this.f53097b = objArr;
        this.f53099d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4376d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public C4376d() {
        this(new int[8], new Object[8], true);
    }
}
