package p389Sb;

import android.graphics.drawable.ColorDrawable;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5589f1;
import p388Sa.C5776M;
import p419U0.C6546f;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9921f;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20527k;
import p808p1.C21471o0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6014b2 {
    /* JADX INFO: renamed from: a */
    public static final void m8390a(C5776M artwork, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(artwork, "artwork");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-407759444);
        if ((((c25613qMo31819i.mo31809O(artwork) ? 4 : 2) | i10 | 48) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.small_list_image_height);
            float f10 = 1.0f;
            boolean z10 = artwork.f19467c;
            if (!z10) {
                float f11 = artwork.f19466b;
                if (f11 > 0.0f) {
                    f10 = f11;
                }
            }
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(interfaceC4289c.mo6312A1(fM1665f * f10))) << 32) | (((long) Float.floatToRawIntBits(interfaceC4289c.mo6312A1(fM1665f))) & 4294967295L);
            int iM2187L = C1255m.m2187L(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x);
            c25613qMo31819i.mo31810P(-951257608);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iM2187L);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new ColorDrawable(iM2187L);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            ColorDrawable colorDrawable = (ColorDrawable) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8195f(aVar, fM1665f), f10, false);
            c25613qMo31819i.mo31810P(-951250684);
            C8364g c8364g = z10 ? C8365h.f29043a : ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36229e;
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            interfaceC4280i2 = aVar;
            C5858F0.m8328a(C3300f.m5179f(interfaceC4280iM8136a, c8364g), f10, artwork.f19465a, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), null, InterfaceC20527k.a.f66630a, colorDrawable, null, 0, null, null, new C6546f(jFloatToRawIntBits), null, c25613q, 196608, 0, 6032);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6006a2(i10, 0, artwork, interfaceC4280i2);
        }
    }
}
