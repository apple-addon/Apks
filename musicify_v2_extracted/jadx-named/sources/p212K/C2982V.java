package p212K;

import android.view.KeyEvent;
import java.util.Collection;
import p293O.C4235n1;
import p306Oc.C4446c;
import p683i1.C19057T;
import p683i1.C19072o;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p786o1.C21004i;
import p786o1.C21008k;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: K.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2982V extends AbstractC2998c {

    /* JADX INFO: renamed from: o0 */
    public C19081x f9665o0;

    public C2982V() {
        throw null;
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: D2 */
    public final boolean mo4805D2(KeyEvent keyEvent) {
        return false;
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: E2 */
    public final void mo4806E2(KeyEvent keyEvent) {
        this.f9701Y.invoke();
    }

    @Override // p212K.AbstractC2998c, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        super.mo4807m1();
        if (this.f9665o0 != null) {
            this.f9665o0 = null;
            m4833y2(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    @Override // p212K.AbstractC2998c, p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        super.mo4808p0(c19072o, enumC19073p, j10);
        if (enumC19073p != EnumC19073p.Main) {
            if (enumC19073p != EnumC19073p.Final || this.f9665o0 == null) {
                return;
            }
            ?? r12 = c19072o.f61080a;
            int size = ((Collection) r12).size();
            for (int i10 = 0; i10 < size; i10++) {
                C19081x c19081x = (C19081x) r12.get(i10);
                if (c19081x.m25298b() && !c19081x.equals(this.f9665o0)) {
                    this.f9665o0 = null;
                    m4833y2(false);
                    return;
                }
            }
            return;
        }
        C19081x c19081x2 = this.f9665o0;
        if (c19081x2 == null) {
            if (C4235n1.m6400f(c19072o, true)) {
                C19081x c19081x3 = (C19081x) c19072o.f61080a.get(0);
                c19081x3.m25297a();
                this.f9665o0 = c19081x3;
                if (this.f9700X) {
                    m4822A2(c19081x3.f61095c, false);
                    return;
                }
                return;
            }
            return;
        }
        ?? r10 = c19072o.f61080a;
        int size2 = ((Collection) r10).size();
        int i11 = 0;
        while (true) {
            ?? r11 = c19072o.f61080a;
            if (i11 >= size2) {
                ((C19081x) r11.get(0)).m25297a();
                if (this.f9700X) {
                    m4834z2(c19081x2.f61095c, false);
                    this.f9701Y.invoke();
                }
                this.f9665o0 = null;
                return;
            }
            if (!C4446c.m6768f((C19081x) r10.get(i11))) {
                long jMo6318U1 = C21008k.m27770g(this).f68150b0.mo6318U1(((InterfaceC21475p1) C21004i.m27763a(this, C21471o0.f69662s)).mo27612e());
                float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jMo6318U1 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jMo6318U1 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                int size3 = ((Collection) r11).size();
                for (int i12 = 0; i12 < size3; i12++) {
                    C19081x c19081x4 = (C19081x) r11.get(i12);
                    if (c19081x4.m25298b() || C4446c.m6773k(c19081x4, j10, jFloatToRawIntBits)) {
                        this.f9665o0 = null;
                        m4833y2(false);
                        return;
                    }
                }
                return;
            }
            i11++;
        }
    }

    @Override // p212K.AbstractC2998c
    /* JADX INFO: renamed from: v2 */
    public final C19057T mo4809v2() {
        return null;
    }
}
