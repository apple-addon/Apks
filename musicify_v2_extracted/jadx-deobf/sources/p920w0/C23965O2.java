package p920w0;

import p118F9.C1364j;
import p379S1.EnumC5696U;

/* JADX INFO: renamed from: w0.O2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23965O2 {

    /* JADX INFO: renamed from: a */
    public final EnumC5696U f80224a = EnumC5696U.Inherit;

    /* JADX INFO: renamed from: b */
    public final boolean f80225b = true;

    /* JADX INFO: renamed from: c */
    public final boolean f80226c = true;

    public C23965O2() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23965O2)) {
            return false;
        }
        C23965O2 c23965o2 = (C23965O2) obj;
        return this.f80224a == c23965o2.f80224a && this.f80226c == c23965o2.f80226c && this.f80225b == c23965o2.f80225b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f80226c) + C1364j.m2296b(this.f80224a.hashCode() * 31, 29791, this.f80225b);
    }

    public C23965O2(int i10) {
    }
}
