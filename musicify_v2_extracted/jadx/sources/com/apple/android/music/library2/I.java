package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f44061a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44064d;

    public I(boolean z10, boolean z11, boolean z12) {
        this.f44062b = z10;
        this.f44063c = z11;
        this.f44064d = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return kotlin.jvm.internal.l.c(this.f44061a, i10.f44061a) && this.f44062b == i10.f44062b && this.f44063c == i10.f44063c && this.f44064d == i10.f44064d;
    }

    public final int hashCode() {
        String str = this.f44061a;
        return Boolean.hashCode(this.f44064d) + F9.j.b(F9.j.b((str == null ? 0 : str.hashCode()) * 31, 31, this.f44062b), 31, this.f44063c);
    }

    public final String toString() {
        return "LibraryTitles(pageTitle=" + this.f44061a + ", isLibraryCategoryEditMode=" + this.f44062b + ", isAddMusicMode=" + this.f44063c + ", isLibraryPinsEditMode=" + this.f44064d + ")";
    }
}
