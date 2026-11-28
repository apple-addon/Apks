package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16725d {

    /* JADX INFO: renamed from: e */
    public static final C16725d f54534e = new C16725d(new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public final int[] f54535a;

    /* JADX INFO: renamed from: b */
    public final Object[] f54536b;

    /* JADX INFO: renamed from: c */
    public int f54537c;

    /* JADX INFO: renamed from: d */
    public boolean f54538d;

    public C16725d(int[] iArr, Object[] objArr, boolean z10) {
        this.f54537c = -1;
        this.f54535a = iArr;
        this.f54536b = objArr;
        this.f54538d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C16725d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public C16725d() {
        this(new int[8], new Object[8], true);
    }
}
