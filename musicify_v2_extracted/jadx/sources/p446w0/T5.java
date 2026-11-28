package p446w0;

import F9.j;
import I.C1235e;
import I.E;
import O0.i;
import Q.k;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.C5571k;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw0/T5;", "Lo1/Y;", "Lw0/U5;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class T5 extends Y<U5> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f78625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E<Float> f78627c;

    public T5(k kVar, boolean z10, E e10) {
        this.f78625a = kVar;
        this.f78626b = z10;
        this.f78627c = e10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        U5 u9 = new U5();
        u9.f78645L = this.f78625a;
        u9.f78646M = this.f78626b;
        u9.f78647Q = this.f78627c;
        u9.f78651W = Float.NaN;
        u9.f78652X = Float.NaN;
        return u9;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        U5 u9 = (U5) cVar;
        u9.f78645L = this.f78625a;
        boolean z10 = u9.f78646M;
        boolean z11 = this.f78626b;
        if (z10 != z11) {
            C5571k.g(u9).P();
        }
        u9.f78646M = z11;
        u9.f78647Q = this.f78627c;
        if (u9.f78650V == null && !Float.isNaN(u9.f78652X)) {
            u9.f78650V = C1235e.a(u9.f78652X);
        }
        if (u9.f78649U != null || Float.isNaN(u9.f78651W)) {
            return;
        }
        u9.f78649U = C1235e.a(u9.f78651W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5)) {
            return false;
        }
        T5 t9 = (T5) obj;
        return l.c(this.f78625a, t9.f78625a) && this.f78626b == t9.f78626b && l.c(this.f78627c, t9.f78627c);
    }

    public final int hashCode() {
        return this.f78627c.hashCode() + j.b(this.f78625a.hashCode() * 31, 31, this.f78626b);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f78625a + ", checked=" + this.f78626b + ", animationSpec=" + this.f78627c + ')';
    }
}
