package p331q0;

import kotlin.jvm.internal.l;
import p003a0.g;
import p003a0.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f68934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f68935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f68936c;

    public C0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c10 = (C0) obj;
        return l.c(this.f68934a, c10.f68934a) && l.c(this.f68935b, c10.f68935b) && l.c(this.f68936c, c10.f68936c);
    }

    public final int hashCode() {
        return this.f68936c.hashCode() + ((this.f68935b.hashCode() + (this.f68934a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.f68934a + ", medium=" + this.f68935b + ", large=" + this.f68936c + ')';
    }

    public C0(int i10) {
        g gVarA = h.a(4);
        g gVarA2 = h.a(4);
        g gVarA3 = h.a(0);
        this.f68934a = gVarA;
        this.f68935b = gVarA2;
        this.f68936c = gVarA3;
    }
}
