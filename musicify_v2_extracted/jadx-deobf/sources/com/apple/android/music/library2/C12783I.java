package com.apple.android.music.library2;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.apple.android.music.library2.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12783I {

    /* JADX INFO: renamed from: a */
    public String f45288a = null;

    /* JADX INFO: renamed from: b */
    public final boolean f45289b;

    /* JADX INFO: renamed from: c */
    public final boolean f45290c;

    /* JADX INFO: renamed from: d */
    public final boolean f45291d;

    public C12783I(boolean z10, boolean z11, boolean z12) {
        this.f45289b = z10;
        this.f45290c = z11;
        this.f45291d = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12783I)) {
            return false;
        }
        C12783I c12783i = (C12783I) obj;
        return C19981l.m26521c(this.f45288a, c12783i.f45288a) && this.f45289b == c12783i.f45289b && this.f45290c == c12783i.f45290c && this.f45291d == c12783i.f45291d;
    }

    public final int hashCode() {
        String str = this.f45288a;
        return Boolean.hashCode(this.f45291d) + C1364j.m2296b(C1364j.m2296b((str == null ? 0 : str.hashCode()) * 31, 31, this.f45289b), 31, this.f45290c);
    }

    public final String toString() {
        return "LibraryTitles(pageTitle=" + this.f45288a + ", isLibraryCategoryEditMode=" + this.f45289b + ", isAddMusicMode=" + this.f45290c + ", isLibraryPinsEditMode=" + this.f45291d + ")";
    }
}
