package p233l0;

import D0.b;
import Fj.n;
import K.P;
import M.a;
import M.c;
import Nj.C1727u0;
import R0.d;
import R0.k;
import Vb.B;
import android.content.ClipData;
import android.view.DragEvent;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.F0;
import p033b9.C3087a;
import p252m1.A;
import p312p1.C5665j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g1 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f63230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W0 f63231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3087a f63232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f63233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f63234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f63235f;

    public g1(P p8, W0 w10, C3087a c3087a, B b10, n nVar, b bVar) {
        this.f63230a = p8;
        this.f63231b = w10;
        this.f63232c = c3087a;
        this.f63233d = b10;
        this.f63234e = nVar;
        this.f63235f = bVar;
    }

    @Override // R0.k
    public final void A0(d dVar) {
        B b10 = this.f63233d;
        DragEvent dragEvent = dVar.f16291a;
        float x10 = dragEvent.getX();
        float y10 = dragEvent.getY();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
        b1 b1Var = (b1) b10.f23712b;
        A aB = b1Var.f63154T.b();
        if (aB != null && aB.b()) {
            jFloatToRawIntBits = aB.i(jFloatToRawIntBits);
        }
        int iD = b1Var.f63154T.d(jFloatToRawIntBits, true);
        if (iD >= 0) {
            b1Var.f63153Q.j(C1727u0.d(iD, iD));
        }
        b1Var.f63155U.z(F0.Cursor, jFloatToRawIntBits);
        Unit unit = Unit.f62964a;
    }

    @Override // R0.k
    public final void B0(d dVar) {
        this.f63235f.invoke(dVar);
    }

    @Override // R0.k
    public final boolean Q(d dVar) {
        ClipData clipData;
        String string;
        this.f63230a.invoke(dVar);
        DragEvent dragEvent = dVar.f16291a;
        C5665j0 c5665j0 = new C5665j0(dragEvent.getClipData());
        dragEvent.getClipDescription();
        b1 b1Var = (b1) this.f63231b.f63123b;
        b1Var.v2();
        b1Var.f63155U.d();
        int itemCount = c5665j0.f67942a.getItemCount();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            clipData = c5665j0.f67942a;
            if (i10 >= itemCount) {
                break;
            }
            z10 = z10 || clipData.getItemAt(i10).getText() != null;
            i10++;
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            int itemCount2 = clipData.getItemCount();
            boolean z11 = false;
            for (int i11 = 0; i11 < itemCount2; i11++) {
                CharSequence text = clipData.getItemAt(i11).getText();
                if (text != null) {
                    if (z11) {
                        sb2.append("\n");
                    }
                    sb2.append(text);
                    z11 = true;
                }
            }
            string = sb2.toString();
            l.f(string, "toString(...)");
        } else {
            string = null;
        }
        a aVarA = c.a(b1Var);
        if (aVarA != null) {
            aVarA.a();
            throw null;
        }
        if (string == null) {
            return true;
        }
        m1.h(b1Var.f63153Q, string, null, false, 14);
        return true;
    }

    @Override // R0.k
    public final void t1(d dVar) {
        this.f63234e.invoke(dVar);
    }

    @Override // R0.k
    public final void z1(d dVar) {
        this.f63232c.invoke(dVar);
    }

    @Override // R0.k
    public final void i1(d dVar) {
    }
}
