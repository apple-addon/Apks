package K;

import android.view.KeyEvent;
import java.util.Collection;
import p173i1.C5058o;
import p173i1.EnumC5059p;
import p291o1.C5567i;
import p291o1.C5571k;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class V extends AbstractC1526c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p173i1.x f9553o0;

    public V() {
        throw null;
    }

    @Override // K.AbstractC1526c
    public final boolean D2(KeyEvent keyEvent) {
        return false;
    }

    @Override // K.AbstractC1526c
    public final void E2(KeyEvent keyEvent) {
        this.f9589Y.invoke();
    }

    @Override // K.AbstractC1526c, p291o1.D0
    public final void m1() {
        super.m1();
        if (this.f9553o0 != null) {
            this.f9553o0 = null;
            y2(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    @Override // K.AbstractC1526c, p291o1.D0
    public final void p0(C5058o c5058o, EnumC5059p enumC5059p, long j10) {
        super.p0(c5058o, enumC5059p, j10);
        if (enumC5059p != EnumC5059p.Main) {
            if (enumC5059p != EnumC5059p.Final || this.f9553o0 == null) {
                return;
            }
            ?? r12 = c5058o.f59518a;
            int size = ((Collection) r12).size();
            for (int i10 = 0; i10 < size; i10++) {
                p173i1.x xVar = (p173i1.x) r12.get(i10);
                if (xVar.b() && !xVar.equals(this.f9553o0)) {
                    this.f9553o0 = null;
                    y2(false);
                    return;
                }
            }
            return;
        }
        p173i1.x xVar2 = this.f9553o0;
        if (xVar2 == null) {
            if (O.n1.f(c5058o, true)) {
                p173i1.x xVar3 = (p173i1.x) c5058o.f59518a.get(0);
                xVar3.a();
                this.f9553o0 = xVar3;
                if (this.f9588X) {
                    A2(xVar3.f59533c, false);
                    return;
                }
                return;
            }
            return;
        }
        ?? r10 = c5058o.f59518a;
        int size2 = ((Collection) r10).size();
        int i11 = 0;
        while (true) {
            ?? r11 = c5058o.f59518a;
            if (i11 >= size2) {
                ((p173i1.x) r11.get(0)).a();
                if (this.f9588X) {
                    z2(xVar2.f59533c, false);
                    this.f9589Y.invoke();
                }
                this.f9553o0 = null;
                return;
            }
            if (!Oc.c.f((p173i1.x) r10.get(i11))) {
                long jU1 = C5571k.g(this).f66481b0.U1(((p312p1.p1) C5567i.a(this, C5675o0.f67976s)).e());
                float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jU1 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jU1 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                int size3 = ((Collection) r11).size();
                for (int i12 = 0; i12 < size3; i12++) {
                    p173i1.x xVar4 = (p173i1.x) r11.get(i12);
                    if (xVar4.b() || Oc.c.k(xVar4, j10, jFloatToRawIntBits)) {
                        this.f9553o0 = null;
                        y2(false);
                        return;
                    }
                }
                return;
            }
            i11++;
        }
    }

    @Override // K.AbstractC1526c
    public final p173i1.T v2() {
        return null;
    }
}
