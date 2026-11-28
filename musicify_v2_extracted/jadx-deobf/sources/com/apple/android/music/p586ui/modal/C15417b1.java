package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15417b1 {

    /* JADX INFO: renamed from: a */
    public final C15406X f52228a;

    /* JADX INFO: renamed from: b */
    public final C15419c0 f52229b;

    /* JADX INFO: renamed from: c */
    public final C15406X f52230c;

    /* JADX INFO: renamed from: d */
    public final C15419c0 f52231d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f52232e;

    public C15417b1() {
        throw null;
    }

    public C15417b1(C15406X c15406x, C15419c0 c15419c0, C15406X c15406x2, C15419c0 c15419c1, InterfaceC21222a interfaceC21222a, int i10) {
        c15406x2 = (i10 & 4) != 0 ? null : c15406x2;
        c15419c1 = (i10 & 8) != 0 ? null : c15419c1;
        interfaceC21222a = (i10 & 16) != 0 ? null : interfaceC21222a;
        this.f52228a = c15406x;
        this.f52229b = c15419c0;
        this.f52230c = c15406x2;
        this.f52231d = c15419c1;
        this.f52232e = interfaceC21222a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15417b1)) {
            return false;
        }
        C15417b1 c15417b1 = (C15417b1) obj;
        return C19981l.m26521c(this.f52228a, c15417b1.f52228a) && C19981l.m26521c(this.f52229b, c15417b1.f52229b) && C19981l.m26521c(this.f52230c, c15417b1.f52230c) && C19981l.m26521c(this.f52231d, c15417b1.f52231d) && C19981l.m26521c(this.f52232e, c15417b1.f52232e);
    }

    public final int hashCode() {
        C15406X c15406x = this.f52228a;
        int iHashCode = (c15406x == null ? 0 : c15406x.hashCode()) * 31;
        C15419c0 c15419c0 = this.f52229b;
        int iHashCode2 = (iHashCode + (c15419c0 == null ? 0 : c15419c0.hashCode())) * 31;
        C15406X c15406x2 = this.f52230c;
        int iHashCode3 = (iHashCode2 + (c15406x2 == null ? 0 : c15406x2.hashCode())) * 31;
        C15419c0 c15419c1 = this.f52231d;
        int iHashCode4 = (iHashCode3 + (c15419c1 == null ? 0 : c15419c1.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f52232e;
        return iHashCode4 + (interfaceC21222a != null ? interfaceC21222a.hashCode() : 0);
    }

    public final String toString() {
        return "PreviewHeaderData(previewImage=" + this.f52228a + ", previewTitle=" + this.f52229b + ", shareAssetPreviewImage=" + this.f52230c + ", previewSubtitle=" + this.f52231d + ", onClick=" + this.f52232e + ")";
    }
}
