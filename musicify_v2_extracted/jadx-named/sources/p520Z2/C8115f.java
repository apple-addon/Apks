package p520Z2;

import android.widget.RemoteViews;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p134G4.C1521c;
import p151H0.C1852h;
import p292Nj.C4060K;
import p292Nj.C4135x;
import p292Nj.C4139z;
import p480X2.C7599b;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21222a;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: Z2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8115f {
    /* JADX INFO: renamed from: a */
    public static final void m10636a(RemoteViews remoteViews, InterfaceC7616s interfaceC7616s, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-647353345);
        int i11 = (c25613qMo31819i.mo31797C(remoteViews) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC7616s) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            m10637b(remoteViews, interfaceC7616s, c25613qMo31819i, ((i11 << 3) & 896) | (i11 & 14) | 3120);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8109d(i10, 0, remoteViews, interfaceC7616s);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10637b(RemoteViews remoteViews, InterfaceC7616s interfaceC7616s, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C1852h c1852h = C8053C.f28017a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(785555579);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(remoteViews) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31815e(-1) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC7616s) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C8112e.f28138a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-683746039);
            int i12 = ((((i11 >> 3) & 896) | 6) & 896) | 6;
            c25613qMo31819i.mo31836z(-548224868);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(interfaceC21222a);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(remoteViews, new C4135x(1), c25613qMo31819i);
            C8103b c8103b = new C8103b();
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), -1)) {
                c25613qMo31819i.mo31830t(-1);
                c25613qMo31819i.mo31811a(-1, c8103b);
            }
            C25528H1.m31692c(interfaceC7616s, new C4139z(2, (byte) 0), c25613qMo31819i);
            C1521c.m2625e((i12 >> 6) & 14, c1852h, c25613qMo31819i, true, false);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8106c(i10, 0, remoteViews, interfaceC7616s);
        }
    }
}
