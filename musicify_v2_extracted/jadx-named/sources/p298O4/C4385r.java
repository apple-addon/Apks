package p298O4;

import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: O4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4385r {

    /* JADX INFO: renamed from: a */
    public final AbstractC4357N<Object> f14904a;

    /* JADX INFO: renamed from: b */
    public final boolean f14905b;

    /* JADX INFO: renamed from: c */
    public final boolean f14906c;

    /* JADX INFO: renamed from: d */
    public final Object f14907d;

    public C4385r(AbstractC4357N abstractC4357N, boolean z10, Object obj, boolean z11) {
        if (!abstractC4357N.f14875a && z10) {
            throw new IllegalArgumentException(abstractC4357N.mo6681b().concat(" does not allow nullable values").toString());
        }
        if (!z10 && z11 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + abstractC4357N.mo6681b() + " has null value but is not nullable.").toString());
        }
        this.f14904a = abstractC4357N;
        this.f14905b = z10;
        this.f14907d = obj;
        this.f14906c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4385r.class == obj.getClass()) {
            C4385r c4385r = (C4385r) obj;
            if (this.f14905b != c4385r.f14905b || this.f14906c != c4385r.f14906c || !C19981l.m26521c(this.f14904a, c4385r.f14904a)) {
                return false;
            }
            Object obj2 = c4385r.f14907d;
            Object obj3 = this.f14907d;
            if (obj3 != null) {
                return C19981l.m26521c(obj3, obj2);
            }
            if (obj2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f14904a.hashCode() * 31) + (this.f14905b ? 1 : 0)) * 31) + (this.f14906c ? 1 : 0)) * 31;
        Object obj = this.f14907d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C19965G.f64588a.mo26494b(C4385r.class).mo26515i());
        sb2.append(" Type: " + this.f14904a);
        sb2.append(" Nullable: " + this.f14905b);
        if (this.f14906c) {
            sb2.append(" DefaultValue: " + this.f14907d);
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
