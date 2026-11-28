package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12891H {

    /* JADX INFO: renamed from: a */
    public final String f45570a;

    /* JADX INFO: renamed from: b */
    public final String f45571b;

    /* JADX INFO: renamed from: c */
    public final boolean f45572c;

    /* JADX INFO: renamed from: d */
    public final String f45573d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f45574e;

    /* JADX WARN: Illegal instructions before constructor call */
    public C12891H() {
        String str = null;
        this(str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12891H)) {
            return false;
        }
        C12891H c12891h = (C12891H) obj;
        return C19981l.m26521c(this.f45570a, c12891h.f45570a) && C19981l.m26521c(this.f45571b, c12891h.f45571b) && this.f45572c == c12891h.f45572c && C19981l.m26521c(this.f45573d, c12891h.f45573d) && C19981l.m26521c(this.f45574e, c12891h.f45574e);
    }

    public final int hashCode() {
        String str = this.f45570a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f45571b;
        int iM2296b = C1364j.m2296b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f45572c);
        String str3 = this.f45573d;
        int iHashCode2 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f45574e;
        return iHashCode2 + (interfaceC21222a != null ? interfaceC21222a.hashCode() : 0);
    }

    public final String toString() {
        return "LibraryLoadingError(title=" + this.f45570a + ", description=" + this.f45571b + ", isShowNetworkError=" + this.f45572c + ", buttonText=" + this.f45573d + ", onActionClick=" + this.f45574e + ")";
    }

    public /* synthetic */ C12891H(String str, String str2, int i10) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) == 0, null, null);
    }

    public C12891H(String str, String str2, boolean z10, String str3, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f45570a = str;
        this.f45571b = str2;
        this.f45572c = z10;
        this.f45573d = str3;
        this.f45574e = interfaceC21222a;
    }
}
