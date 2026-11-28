package p447w1;

import J3.C1366x;
import kotlin.jvm.internal.l;
import p425ui.b;

/* JADX INFO: renamed from: w1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6556k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C6556k f80141d = new C6556k(0.0f, new p425ui.a(0.0f, 0.0f), 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f80142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p425ui.a f80143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80144c;

    /* JADX INFO: renamed from: w1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C6556k(float f10, p425ui.a aVar, int i10) {
        this.f80142a = f10;
        this.f80143b = aVar;
        this.f80144c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final b<Float> a() {
        return this.f80143b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6556k)) {
            return false;
        }
        C6556k c6556k = (C6556k) obj;
        return this.f80142a == c6556k.f80142a && l.c(this.f80143b, c6556k.f80143b) && this.f80144c == c6556k.f80144c;
    }

    public final int hashCode() {
        return ((this.f80143b.hashCode() + (Float.hashCode(this.f80142a) * 31)) * 31) + this.f80144c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProgressBarRangeInfo(current=");
        sb2.append(this.f80142a);
        sb2.append(", range=");
        sb2.append(this.f80143b);
        sb2.append(", steps=");
        return C1366x.d(sb2, this.f80144c, ')');
    }
}
