package p139G9;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: G9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1606a {

    /* JADX INFO: renamed from: a */
    public final C1607b f5183a;

    /* JADX INFO: renamed from: b */
    public final C1611f f5184b;

    /* JADX INFO: renamed from: c */
    public final C1610e f5185c;

    /* JADX WARN: Multi-variable type inference failed */
    public C1606a() {
        this((C1607b) null, (C1611f) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1606a)) {
            return false;
        }
        C1606a c1606a = (C1606a) obj;
        return C19981l.m26521c(this.f5183a, c1606a.f5183a) && C19981l.m26521c(this.f5184b, c1606a.f5184b) && C19981l.m26521c(this.f5185c, c1606a.f5185c);
    }

    public final int hashCode() {
        C1607b c1607b = this.f5183a;
        int iHashCode = (c1607b == null ? 0 : c1607b.hashCode()) * 31;
        C1611f c1611f = this.f5184b;
        int iHashCode2 = (iHashCode + (c1611f == null ? 0 : c1611f.hashCode())) * 31;
        C1610e c1610e = this.f5185c;
        return iHashCode2 + (c1610e != null ? c1610e.hashCode() : 0);
    }

    public final String toString() {
        return "AnthemData(anthemError=" + this.f5183a + ", anthemSafetyMessage=" + this.f5184b + ", anthemRevisionData=" + this.f5185c + ")";
    }

    public /* synthetic */ C1606a(C1607b c1607b, C1611f c1611f, int i10) {
        this((i10 & 1) != 0 ? null : c1607b, (i10 & 2) != 0 ? null : c1611f, (C1610e) null);
    }

    public C1606a(C1607b c1607b, C1611f c1611f, C1610e c1610e) {
        this.f5183a = c1607b;
        this.f5184b = c1611f;
        this.f5185c = c1610e;
    }
}
