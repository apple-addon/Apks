package com.apple.android.music.ui.modal;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f50852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4091c0 f50853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f50854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4091c0 f50855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<Unit> f50856e;

    public b1() {
        throw null;
    }

    public b1(X x10, C4091c0 c4091c0, X x11, C4091c0 c4091c1, p308oi.a aVar, int i10) {
        x11 = (i10 & 4) != 0 ? null : x11;
        c4091c1 = (i10 & 8) != 0 ? null : c4091c1;
        aVar = (i10 & 16) != 0 ? null : aVar;
        this.f50852a = x10;
        this.f50853b = c4091c0;
        this.f50854c = x11;
        this.f50855d = c4091c1;
        this.f50856e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.l.c(this.f50852a, b1Var.f50852a) && kotlin.jvm.internal.l.c(this.f50853b, b1Var.f50853b) && kotlin.jvm.internal.l.c(this.f50854c, b1Var.f50854c) && kotlin.jvm.internal.l.c(this.f50855d, b1Var.f50855d) && kotlin.jvm.internal.l.c(this.f50856e, b1Var.f50856e);
    }

    public final int hashCode() {
        X x10 = this.f50852a;
        int iHashCode = (x10 == null ? 0 : x10.hashCode()) * 31;
        C4091c0 c4091c0 = this.f50853b;
        int iHashCode2 = (iHashCode + (c4091c0 == null ? 0 : c4091c0.hashCode())) * 31;
        X x11 = this.f50854c;
        int iHashCode3 = (iHashCode2 + (x11 == null ? 0 : x11.hashCode())) * 31;
        C4091c0 c4091c1 = this.f50855d;
        int iHashCode4 = (iHashCode3 + (c4091c1 == null ? 0 : c4091c1.hashCode())) * 31;
        p308oi.a<Unit> aVar = this.f50856e;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "PreviewHeaderData(previewImage=" + this.f50852a + ", previewTitle=" + this.f50853b + ", shareAssetPreviewImage=" + this.f50854c + ", previewSubtitle=" + this.f50855d + ", onClick=" + this.f50856e + ")";
    }
}
