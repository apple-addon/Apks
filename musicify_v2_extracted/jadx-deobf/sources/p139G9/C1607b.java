package p139G9;

import kotlin.jvm.internal.C19981l;
import p219K6.EnumC3240a;

/* JADX INFO: renamed from: G9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1607b {

    /* JADX INFO: renamed from: a */
    public final EnumC3240a f5186a;

    /* JADX INFO: renamed from: b */
    public final String f5187b;

    public C1607b(EnumC3240a errorType, String str) {
        C19981l.m26525g(errorType, "errorType");
        this.f5186a = errorType;
        this.f5187b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1607b)) {
            return false;
        }
        C1607b c1607b = (C1607b) obj;
        return this.f5186a == c1607b.f5186a && C19981l.m26521c(this.f5187b, c1607b.f5187b);
    }

    public final int hashCode() {
        int iHashCode = this.f5186a.hashCode() * 31;
        String str = this.f5187b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AnthemError(errorType=" + this.f5186a + ", errorDescription=" + this.f5187b + ")";
    }
}
