package com.apple.android.music.library3;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p138G8.C1592m;

/* JADX INFO: renamed from: com.apple.android.music.library3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12889G {

    /* JADX INFO: renamed from: a */
    public final boolean f45565a;

    /* JADX INFO: renamed from: b */
    public final boolean f45566b;

    /* JADX INFO: renamed from: c */
    public final String f45567c;

    /* JADX INFO: renamed from: d */
    public final int f45568d;

    public C12889G() {
        this(false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12889G)) {
            return false;
        }
        C12889G c12889g = (C12889G) obj;
        return this.f45565a == c12889g.f45565a && this.f45566b == c12889g.f45566b && C19981l.m26521c(this.f45567c, c12889g.f45567c) && this.f45568d == c12889g.f45568d;
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(Boolean.hashCode(this.f45565a) * 31, 31, this.f45566b);
        String str = this.f45567c;
        return Integer.hashCode(this.f45568d) + ((iM2296b + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryLoaderData(showLoader=");
        sb2.append(this.f45565a);
        sb2.append(", isIndeterminate=");
        sb2.append(this.f45566b);
        sb2.append(", loaderText=");
        sb2.append(this.f45567c);
        sb2.append(", loaderProgress=");
        return C1592m.m2677b(this.f45568d, ")", sb2);
    }

    public C12889G(int i10, String str, boolean z10, boolean z11) {
        this.f45565a = z10;
        this.f45566b = z11;
        this.f45567c = str;
        this.f45568d = i10;
    }

    public /* synthetic */ C12889G(boolean z10, int i10) {
        this(0, null, (i10 & 1) != 0 ? false : z10, true);
    }
}
