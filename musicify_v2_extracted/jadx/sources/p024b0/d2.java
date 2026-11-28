package p024b0;

import E1.Y;
import I.W;
import O.D0;
import U0.d;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.M;
import p252m1.Z;
import p252m1.y0;
import p308oi.a;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J1 f34489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f34491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a<O1> f34492d;

    public d2(J1 j10, int i10, Y y10, a<O1> aVar) {
        this.f34489a = j10;
        this.f34490b = i10;
        this.f34491c = y10;
        this.f34492d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return l.c(this.f34489a, d2Var.f34489a) && this.f34490b == d2Var.f34490b && l.c(this.f34491c, d2Var.f34491c) && l.c(this.f34492d, d2Var.f34492d);
    }

    public final int hashCode() {
        return this.f34492d.hashCode() + ((this.f34491c.hashCode() + W.a(this.f34490b, this.f34489a.hashCode() * 31, 31)) * 31);
    }

    @Override // p252m1.M
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        final y0 y0VarZ = z10.z(O1.a.a(j10, 0, 0, 0, Log.LOG_LEVEL_OFF, 7));
        final int iMin = Math.min(y0VarZ.f65020b, O1.a.g(j10));
        return interfaceC5440d0.G0(y0VarZ.f65019a, iMin, y.f36259a, new p308oi.l() { // from class: b0.c2
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                y0.a aVar = (y0.a) obj;
                d2 d2Var = this.f34482a;
                O1 o1Invoke = d2Var.f34492d.invoke();
                Q q2 = o1Invoke != null ? o1Invoke.f34333a : null;
                y0 y0Var = y0VarZ;
                d dVarA = H1.a(aVar, d2Var.f34490b, d2Var.f34491c, q2, false, y0Var.f65019a);
                D0 d10 = D0.Vertical;
                int i10 = y0Var.f65020b;
                J1 j11 = d2Var.f34489a;
                j11.a(d10, dVarA, iMin, i10);
                y0.a.k(aVar, y0Var, 0, Math.round(-j11.f34272a.a()));
                return Unit.f62964a;
            }
        });
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f34489a + ", cursorOffset=" + this.f34490b + ", transformedText=" + this.f34491c + ", textLayoutResultProvider=" + this.f34492d + ')';
    }
}
