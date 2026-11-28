package p920w0;

import kotlin.jvm.internal.C19981l;
import p539a0.AbstractC8358a;

/* JADX INFO: renamed from: w0.c4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24066c4 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8358a f80811a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8358a f80812b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8358a f80813c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8358a f80814d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8358a f80815e;

    /* JADX INFO: renamed from: f */
    public final AbstractC8358a f80816f;

    /* JADX INFO: renamed from: g */
    public final AbstractC8358a f80817g;

    /* JADX INFO: renamed from: h */
    public final AbstractC8358a f80818h;

    public C24066c4(AbstractC8358a abstractC8358a, AbstractC8358a abstractC8358a2, AbstractC8358a abstractC8358a3, AbstractC8358a abstractC8358a4, AbstractC8358a abstractC8358a5, AbstractC8358a abstractC8358a6, AbstractC8358a abstractC8358a7, AbstractC8358a abstractC8358a8) {
        this.f80811a = abstractC8358a;
        this.f80812b = abstractC8358a2;
        this.f80813c = abstractC8358a3;
        this.f80814d = abstractC8358a4;
        this.f80815e = abstractC8358a5;
        this.f80816f = abstractC8358a6;
        this.f80817g = abstractC8358a7;
        this.f80818h = abstractC8358a8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24066c4)) {
            return false;
        }
        C24066c4 c24066c4 = (C24066c4) obj;
        return C19981l.m26521c(this.f80811a, c24066c4.f80811a) && C19981l.m26521c(this.f80812b, c24066c4.f80812b) && C19981l.m26521c(this.f80813c, c24066c4.f80813c) && C19981l.m26521c(this.f80814d, c24066c4.f80814d) && C19981l.m26521c(this.f80815e, c24066c4.f80815e) && C19981l.m26521c(this.f80816f, c24066c4.f80816f) && C19981l.m26521c(this.f80817g, c24066c4.f80817g) && C19981l.m26521c(this.f80818h, c24066c4.f80818h);
    }

    public final int hashCode() {
        return this.f80818h.hashCode() + ((this.f80817g.hashCode() + ((this.f80816f.hashCode() + ((this.f80815e.hashCode() + ((this.f80814d.hashCode() + ((this.f80813c.hashCode() + ((this.f80812b.hashCode() + (this.f80811a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f80811a + ", small=" + this.f80812b + ", medium=" + this.f80813c + ", large=" + this.f80814d + ", largeIncreased=" + this.f80816f + ", extraLarge=" + this.f80815e + ", extralargeIncreased=" + this.f80817g + ", extraExtraLarge=" + this.f80818h + ')';
    }

    public C24066c4() {
        this(C24058b4.f80744a, C24058b4.f80745b, C24058b4.f80746c, C24058b4.f80747d, C24058b4.f80749f, C24058b4.f80748e, C24058b4.f80750g, C24058b4.f80751h);
    }
}
