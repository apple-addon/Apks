package com.apple.android.music.ui.modal;

import android.graphics.drawable.Drawable;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f50889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<String, Unit> f50890f;

    /* JADX WARN: Multi-variable type inference failed */
    public e1(String str, String str2, String str3, String str4, Drawable drawable, p308oi.l<? super String, Unit> lVar) {
        this.f50885a = str;
        this.f50886b = str2;
        this.f50887c = str3;
        this.f50888d = str4;
        this.f50889e = drawable;
        this.f50890f = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return kotlin.jvm.internal.l.c(this.f50885a, e1Var.f50885a) && kotlin.jvm.internal.l.c(this.f50886b, e1Var.f50886b) && kotlin.jvm.internal.l.c(this.f50887c, e1Var.f50887c) && kotlin.jvm.internal.l.c(this.f50888d, e1Var.f50888d) && kotlin.jvm.internal.l.c(this.f50889e, e1Var.f50889e) && kotlin.jvm.internal.l.c(this.f50890f, e1Var.f50890f);
    }

    public final int hashCode() {
        int iA = J3.C.a(J3.C.a(J3.C.a(this.f50885a.hashCode() * 31, 31, this.f50886b), 31, this.f50887c), 31, this.f50888d);
        Drawable drawable = this.f50889e;
        return this.f50890f.hashCode() + ((iA + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    public final String toString() {
        return "SharePlatformData(platformId=" + this.f50885a + ", title=" + this.f50886b + ", packageName=" + this.f50887c + ", refAppDetails=" + this.f50888d + ", iconDrawable=" + this.f50889e + ", onClick=" + this.f50890f + ")";
    }
}
