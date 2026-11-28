package p740l0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p356R.C4907d;
import p558b0.C9641U0;
import p786o1.AbstractC20986Y;
import p807p0.C21353p0;

/* JADX INFO: renamed from: l0.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Ll0/u0;", "Lo1/Y;", "Ll0/w0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C20104u0 extends AbstractC20986Y<C20108w0> {

    /* JADX INFO: renamed from: a */
    public final AbstractC19997A0 f65002a;

    /* JADX INFO: renamed from: b */
    public final C9641U0 f65003b;

    /* JADX INFO: renamed from: c */
    public final C21353p0 f65004c;

    public C20104u0(AbstractC19997A0 abstractC19997A0, C9641U0 c9641u0, C21353p0 c21353p0) {
        this.f65002a = abstractC19997A0;
        this.f65003b = c9641u0;
        this.f65004c = c21353p0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20108w0(this.f65002a, this.f65003b, this.f65004c);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) throws Throwable {
        C20108w0 c20108w0 = (C20108w0) cVar;
        if (c20108w0.f14548H) {
            ((C20053c) c20108w0.f65008L).mo1650c();
            c20108w0.f65008L.m26535j(c20108w0);
        }
        AbstractC19997A0 abstractC19997A0 = this.f65002a;
        c20108w0.f65008L = abstractC19997A0;
        if (c20108w0.f14548H) {
            if (abstractC19997A0.f64610a != null) {
                C4907d.m7141c("Expected textInputModifierNode to be null");
            }
            abstractC19997A0.f64610a = c20108w0;
        }
        c20108w0.f65009M = this.f65003b;
        c20108w0.f65010Q = this.f65004c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20104u0)) {
            return false;
        }
        C20104u0 c20104u0 = (C20104u0) obj;
        return C19981l.m26521c(this.f65002a, c20104u0.f65002a) && C19981l.m26521c(this.f65003b, c20104u0.f65003b) && C19981l.m26521c(this.f65004c, c20104u0.f65004c);
    }

    public final int hashCode() {
        return this.f65004c.hashCode() + ((this.f65003b.hashCode() + (this.f65002a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f65002a + ", legacyTextFieldState=" + this.f65003b + ", textFieldSelectionManager=" + this.f65004c + ')';
    }
}
