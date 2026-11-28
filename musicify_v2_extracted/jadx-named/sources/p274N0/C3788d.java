package p274N0;

import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;

/* JADX INFO: renamed from: N0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3788d {

    /* JADX INFO: renamed from: a */
    public final int f12799a;

    /* JADX INFO: renamed from: b */
    public final Integer f12800b;

    public C3788d(int i10, C0744n c0744n, Integer num) {
        this.f12799a = i10;
        this.f12800b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3788d)) {
            return false;
        }
        C3788d c3788d = (C3788d) obj;
        return this.f12799a == c3788d.f12799a && C19981l.m26521c(null, null) && C19981l.m26521c(this.f12800b, c3788d.f12800b);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f12799a) * 31) + 0) * 31;
        Integer num = this.f12800b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f12799a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f12800b + ')';
    }
}
