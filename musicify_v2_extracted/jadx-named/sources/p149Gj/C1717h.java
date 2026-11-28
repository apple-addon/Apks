package p149Gj;

import kotlin.jvm.internal.C19981l;
import p902ui.C23535f;

/* JADX INFO: renamed from: Gj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1717h {

    /* JADX INFO: renamed from: a */
    public final String f5599a;

    /* JADX INFO: renamed from: b */
    public final C23535f f5600b;

    public C1717h(String str, C23535f c23535f) {
        this.f5599a = str;
        this.f5600b = c23535f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717h)) {
            return false;
        }
        C1717h c1717h = (C1717h) obj;
        return C19981l.m26521c(this.f5599a, c1717h.f5599a) && C19981l.m26521c(this.f5600b, c1717h.f5600b);
    }

    public final int hashCode() {
        return this.f5600b.hashCode() + (this.f5599a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f5599a + ", range=" + this.f5600b + ')';
    }
}
