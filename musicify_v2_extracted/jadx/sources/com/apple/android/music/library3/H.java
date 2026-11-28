package com.apple.android.music.library3;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<Unit> f44345e;

    /* JADX WARN: Illegal instructions before constructor call */
    public H() {
        String str = null;
        this(str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return kotlin.jvm.internal.l.c(this.f44341a, h3.f44341a) && kotlin.jvm.internal.l.c(this.f44342b, h3.f44342b) && this.f44343c == h3.f44343c && kotlin.jvm.internal.l.c(this.f44344d, h3.f44344d) && kotlin.jvm.internal.l.c(this.f44345e, h3.f44345e);
    }

    public final int hashCode() {
        String str = this.f44341a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f44342b;
        int iB = F9.j.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f44343c);
        String str3 = this.f44344d;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        p308oi.a<Unit> aVar = this.f44345e;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "LibraryLoadingError(title=" + this.f44341a + ", description=" + this.f44342b + ", isShowNetworkError=" + this.f44343c + ", buttonText=" + this.f44344d + ", onActionClick=" + this.f44345e + ")";
    }

    public /* synthetic */ H(String str, String str2, int i10) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) == 0, null, null);
    }

    public H(String str, String str2, boolean z10, String str3, p308oi.a<Unit> aVar) {
        this.f44341a = str;
        this.f44342b = str2;
        this.f44343c = z10;
        this.f44344d = str3;
        this.f44345e = aVar;
    }
}
