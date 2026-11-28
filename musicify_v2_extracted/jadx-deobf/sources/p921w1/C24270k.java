package p921w1;

import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p902ui.C23530a;
import p902ui.InterfaceC23531b;

/* JADX INFO: renamed from: w1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24270k {

    /* JADX INFO: renamed from: d */
    public static final C24270k f81966d = new C24270k(0.0f, new C23530a(0.0f, 0.0f), 0);

    /* JADX INFO: renamed from: a */
    public final float f81967a;

    /* JADX INFO: renamed from: b */
    public final C23530a f81968b;

    /* JADX INFO: renamed from: c */
    public final int f81969c;

    /* JADX INFO: renamed from: w1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C24270k(float f10, C23530a c23530a, int i10) {
        this.f81967a = f10;
        this.f81968b = c23530a;
        this.f81969c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC23531b<Float> m30483a() {
        return this.f81968b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24270k)) {
            return false;
        }
        C24270k c24270k = (C24270k) obj;
        return this.f81967a == c24270k.f81967a && C19981l.m26521c(this.f81968b, c24270k.f81968b) && this.f81969c == c24270k.f81969c;
    }

    public final int hashCode() {
        return ((this.f81968b.hashCode() + (Float.hashCode(this.f81967a) * 31)) * 31) + this.f81969c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProgressBarRangeInfo(current=");
        sb2.append(this.f81967a);
        sb2.append(", range=");
        sb2.append(this.f81968b);
        sb2.append(", steps=");
        return C2533x.m4043d(sb2, this.f81969c, ')');
    }
}
