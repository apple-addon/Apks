package p233l0;

import O0.i;
import R.d;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p024b0.U0;
import p291o1.Y;
import p311p0.p0;

/* JADX INFO: renamed from: l0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/u0;", "Lo1/Y;", "Ll0/w0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class C5308u0 extends Y<C5312w0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0 f63379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U0 f63380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f63381c;

    public C5308u0(A0 a10, U0 u9, p0 p0Var) {
        this.f63379a = a10;
        this.f63380b = u9;
        this.f63381c = p0Var;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C5312w0(this.f63379a, this.f63380b, this.f63381c);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) throws Throwable {
        C5312w0 c5312w0 = (C5312w0) cVar;
        if (c5312w0.f14366H) {
            ((C5272c) c5312w0.f63385L).c();
            c5312w0.f63385L.j(c5312w0);
        }
        A0 a10 = this.f63379a;
        c5312w0.f63385L = a10;
        if (c5312w0.f14366H) {
            if (a10.f62992a != null) {
                d.c("Expected textInputModifierNode to be null");
            }
            a10.f62992a = c5312w0;
        }
        c5312w0.f63386M = this.f63380b;
        c5312w0.f63387Q = this.f63381c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5308u0)) {
            return false;
        }
        C5308u0 c5308u0 = (C5308u0) obj;
        return l.c(this.f63379a, c5308u0.f63379a) && l.c(this.f63380b, c5308u0.f63380b) && l.c(this.f63381c, c5308u0.f63381c);
    }

    public final int hashCode() {
        return this.f63381c.hashCode() + ((this.f63380b.hashCode() + (this.f63379a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f63379a + ", legacyTextFieldState=" + this.f63380b + ", textFieldSelectionManager=" + this.f63381c + ')';
    }
}
