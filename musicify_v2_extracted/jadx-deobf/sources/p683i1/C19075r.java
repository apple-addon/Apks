package p683i1;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: i1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Li1/r;", "Lo1/Y;", "Li1/s;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C19075r extends AbstractC20986Y<C19076s> {

    /* JADX INFO: renamed from: a */
    public final C19059b f61086a;

    public C19075r(C19059b c19059b) {
        this.f61086a = c19059b;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C19076s(this.f61086a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C19076s c19076s = (C19076s) cVar;
        C19059b c19059b = c19076s.f61056M;
        C19059b c19059b2 = this.f61086a;
        if (C19981l.m26521c(c19059b, c19059b2)) {
            return;
        }
        c19076s.f61056M = c19059b2;
        if (c19076s.f61057Q) {
            c19076s.m25281t2();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19075r) {
            return C19981l.m26521c(this.f61086a, ((C19075r) obj).f61086a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f61086a.hashCode() * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f61086a + ", overrideDescendants=false)";
    }
}
