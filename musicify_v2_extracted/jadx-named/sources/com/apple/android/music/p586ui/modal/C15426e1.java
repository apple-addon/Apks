package com.apple.android.music.p586ui.modal;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15426e1 {

    /* JADX INFO: renamed from: a */
    public final String f52261a;

    /* JADX INFO: renamed from: b */
    public final String f52262b;

    /* JADX INFO: renamed from: c */
    public final String f52263c;

    /* JADX INFO: renamed from: d */
    public final String f52264d;

    /* JADX INFO: renamed from: e */
    public final Drawable f52265e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21233l<String, Unit> f52266f;

    /* JADX WARN: Multi-variable type inference failed */
    public C15426e1(String str, String str2, String str3, String str4, Drawable drawable, InterfaceC21233l<? super String, Unit> interfaceC21233l) {
        this.f52261a = str;
        this.f52262b = str2;
        this.f52263c = str3;
        this.f52264d = str4;
        this.f52265e = drawable;
        this.f52266f = interfaceC21233l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15426e1)) {
            return false;
        }
        C15426e1 c15426e1 = (C15426e1) obj;
        return C19981l.m26521c(this.f52261a, c15426e1.f52261a) && C19981l.m26521c(this.f52262b, c15426e1.f52262b) && C19981l.m26521c(this.f52263c, c15426e1.f52263c) && C19981l.m26521c(this.f52264d, c15426e1.f52264d) && C19981l.m26521c(this.f52265e, c15426e1.f52265e) && C19981l.m26521c(this.f52266f, c15426e1.f52266f);
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.f52261a.hashCode() * 31, 31, this.f52262b), 31, this.f52263c), 31, this.f52264d);
        Drawable drawable = this.f52265e;
        return this.f52266f.hashCode() + ((iM3853a + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    public final String toString() {
        return "SharePlatformData(platformId=" + this.f52261a + ", title=" + this.f52262b + ", packageName=" + this.f52263c + ", refAppDetails=" + this.f52264d + ", iconDrawable=" + this.f52265e + ", onClick=" + this.f52266f + ")";
    }
}
