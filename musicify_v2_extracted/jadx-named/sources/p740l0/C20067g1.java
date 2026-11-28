package p740l0;

import android.content.ClipData;
import android.view.DragEvent;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.C0732b;
import p128Fj.C1465n;
import p212K.C2971P;
import p252M.AbstractC3563a;
import p252M.C3565c;
import p292Nj.C4130u0;
import p357R0.C4912d;
import p357R0.InterfaceC4919k;
import p449Vb.C7087B;
import p558b0.EnumC9597F0;
import p567b9.C9874a;
import p757m1.InterfaceC20458A;
import p808p1.C21456j0;

/* JADX INFO: renamed from: l0.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20067g1 implements InterfaceC4919k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2971P f64851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20040W0 f64852b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9874a f64853c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C7087B f64854d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1465n f64855e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0732b f64856f;

    public C20067g1(C2971P c2971p, C20040W0 c20040w0, C9874a c9874a, C7087B c7087b, C1465n c1465n, C0732b c0732b) {
        this.f64851a = c2971p;
        this.f64852b = c20040w0;
        this.f64853c = c9874a;
        this.f64854d = c7087b;
        this.f64855e = c1465n;
        this.f64856f = c0732b;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: A0 */
    public final void mo7146A0(C4912d c4912d) {
        C7087B c7087b = this.f64854d;
        DragEvent dragEvent = c4912d.f16491a;
        float x10 = dragEvent.getX();
        float y10 = dragEvent.getY();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
        C20052b1 c20052b1 = (C20052b1) c7087b.f24018b;
        InterfaceC20458A interfaceC20458AM26616b = c20052b1.f64775T.m26616b();
        if (interfaceC20458AM26616b != null && interfaceC20458AM26616b.mo26998b()) {
            jFloatToRawIntBits = interfaceC20458AM26616b.mo26999i(jFloatToRawIntBits);
        }
        int iM26618d = c20052b1.f64775T.m26618d(jFloatToRawIntBits, true);
        if (iM26618d >= 0) {
            c20052b1.f64774Q.m26631j(C4130u0.m6260d(iM26618d, iM26618d));
        }
        c20052b1.f64776U.m26984z(EnumC9597F0.Cursor, jFloatToRawIntBits);
        Unit unit = Unit.f64582a;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: B0 */
    public final void mo7147B0(C4912d c4912d) {
        this.f64856f.invoke(c4912d);
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: Q */
    public final boolean mo7148Q(C4912d c4912d) {
        ClipData clipData;
        String string;
        this.f64851a.invoke(c4912d);
        DragEvent dragEvent = c4912d.f16491a;
        C21456j0 c21456j0 = new C21456j0(dragEvent.getClipData());
        dragEvent.getClipDescription();
        C20052b1 c20052b1 = (C20052b1) this.f64852b.f64744b;
        c20052b1.m26577v2();
        c20052b1.f64776U.m26964d();
        int itemCount = c21456j0.f69627a.getItemCount();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            clipData = c21456j0.f69627a;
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
            C19981l.m26524f(string, "toString(...)");
        } else {
            string = null;
        }
        AbstractC3563a abstractC3563aM5479a = C3565c.m5479a(c20052b1);
        if (abstractC3563aM5479a != null) {
            abstractC3563aM5479a.m5478a();
            throw null;
        }
        if (string == null) {
            return true;
        }
        C20085m1.m26622h(c20052b1.f64774Q, string, null, false, 14);
        return true;
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: t1 */
    public final void mo7150t1(C4912d c4912d) {
        this.f64855e.invoke(c4912d);
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: z1 */
    public final void mo7151z1(C4912d c4912d) {
        this.f64853c.invoke(c4912d);
    }

    @Override // p357R0.InterfaceC4919k
    /* JADX INFO: renamed from: i1 */
    public final void mo7149i1(C4912d c4912d) {
    }
}
