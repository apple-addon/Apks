package p683i1;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p558b0.C9648W1;
import p786o1.AbstractC20986Y;
import p786o1.C21020q;

/* JADX INFO: renamed from: i1.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Li1/J;", "Lo1/Y;", "Li1/K;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C19048J extends AbstractC20986Y<C19049K> {

    /* JADX INFO: renamed from: a */
    public final C19059b f60999a = C9648W1.f34956a;

    /* JADX INFO: renamed from: b */
    public final C21020q f61000b;

    public C19048J(C21020q c21020q) {
        this.f61000b = c21020q;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C19049K(this.f60999a, this.f61000b);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C19049K c19049k = (C19049K) cVar;
        C19059b c19059b = c19049k.f61056M;
        C19059b c19059b2 = this.f60999a;
        if (!C19981l.m26521c(c19059b, c19059b2)) {
            c19049k.f61056M = c19059b2;
            if (c19049k.f61057Q) {
                c19049k.m25281t2();
            }
        }
        c19049k.f61055L = this.f61000b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19048J)) {
            return false;
        }
        C19048J c19048j = (C19048J) obj;
        return C19981l.m26521c(this.f60999a, c19048j.f60999a) && C19981l.m26521c(this.f61000b, c19048j.f61000b);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(this.f60999a.f61039b * 31, 31, false);
        C21020q c21020q = this.f61000b;
        return iM2296b + (c21020q != null ? c21020q.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + this.f60999a + ", overrideDescendants=false, touchBoundsExpansion=" + this.f61000b + ')';
    }
}
