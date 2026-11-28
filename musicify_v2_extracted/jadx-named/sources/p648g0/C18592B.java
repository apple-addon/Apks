package p648g0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import p273N.C3778h;
import p294O0.InterfaceC4280i;
import p298O4.C4347D;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p389Sb.C6006a2;
import p581cb.C10250k1;
import p803oi.InterfaceC21233l;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18592B {

    /* JADX INFO: renamed from: a */
    public static final C18592B f59937a = new C18592B();

    /* JADX INFO: renamed from: a */
    public final void m24726a(Drawable drawable, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(257732500);
        int i11 = (c25613qMo31819i.mo31797C(drawable) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(InterfaceC4280i.a.f14547a, C3778h.f12770j);
            boolean zMo31797C = c25613qMo31819i.mo31797C(drawable);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4347D(drawable, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C5605l.m8222a(C5662l.m8256a(interfaceC4280iM8203n, (InterfaceC21233l) objMo31795A), c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C18620z(this, drawable, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24727b(Icon icon, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2116504409);
        int i11 = (c25613qMo31819i.mo31797C(icon) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            boolean zMo31809O = c25613qMo31819i.mo31809O(icon) | c25613qMo31819i.mo31809O(context);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = icon.loadDrawable(context);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            Drawable drawable = (Drawable) objMo31795A;
            if (drawable == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C10250k1(i10, 2, this, icon);
                    return;
                }
                return;
            }
            m24726a(drawable, c25613qMo31819i, 48);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C6006a2(i10, 2, this, icon);
        }
    }
}
