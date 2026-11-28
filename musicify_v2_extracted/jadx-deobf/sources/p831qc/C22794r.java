package p831qc;

import android.annotation.SuppressLint;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import mc.C20618O;
import p134G4.C1516L;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p542a3.C8400m;
import p651g3.C18660t;
import p651g3.C18665y;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p817pc.C21610l;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22794r {
    /* JADX INFO: renamed from: a */
    public static final void m29116a(final String str, final String str2, boolean z10, final boolean z11, final InterfaceC7616s interfaceC7616s, final C8400m c8400m, InterfaceC25604n interfaceC25604n, final int i10) {
        final boolean z12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(708220116);
        if (((i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(interfaceC7616s) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(c8400m) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE)) & 74899) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z12 = z10;
        } else {
            z12 = z10;
            C18665y.m24791a(C1516L.m2613b(C18660t.m24789d(interfaceC7616s, C22795s.f75969d, 0.0f, z11 ? C22795s.f75969d + C21181b.f69024r : C22795s.f75969d, 0.0f, 10), c8400m), 0, 1, C1853i.m3073c(1317205048, true, new C22785i(str, str2, z12), c25613qMo31819i), c25613qMo31819i, 3072, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, z12, z11, interfaceC7616s, c8400m, i10) { // from class: qc.f

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f75890a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f75891b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f75892c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f75893d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC7616s f75894e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C8400m f75895f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    String str3 = this.f75890a;
                    C8400m c8400m2 = this.f75895f;
                    C22794r.m29116a(str3, this.f75891b, this.f75892c, this.f75893d, this.f75894e, c8400m2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: b */
    public static final void m29117b(final float f10, final String str, final String str2, final String str3, final boolean z10, final C20618O.c cVar, final boolean z11, final boolean z12, final boolean z13, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1523477679);
        if (((i10 | (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(cVar) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31813c(z11) ? 1048576 : 524288) | (c25613qMo31819i.mo31813c(z12) ? 8388608 : 4194304) | (c25613qMo31819i.mo31813c(z13) ? 67108864 : 33554432)) & 38347923) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C25519E1 c25519e1 = C7607j.f25861a;
            boolean z14 = C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(c25519e1)).f14582a), C22795s.f75979n) >= 0;
            c25613qMo31819i.mo31810P(1487692666);
            boolean z15 = !z14 && C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(c25519e1)).f14582a), C21181b.f69015i) >= 0;
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C21610l.m28289a(true, null, false, z15, C4292f.m6471a(f10, C21181b.f69010d) < 0 ? C22795s.f75975j : C21181b.f69024r, null, C1853i.m3073c(-9235958, true, new C22789m(f10, str, str3, str2, cVar, z14, z15, z10, z11, z12, z13), c25613qMo31819i), c25613q, 1573254, 34);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(f10, str, str2, str3, z10, cVar, z11, z12, z13, i10) { // from class: qc.e

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ float f75881a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f75882b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f75883c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f75884d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f75885e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C20618O.c f75886f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ boolean f75887g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ boolean f75888h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f75889j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str4 = this.f75882b;
                    String str5 = this.f75884d;
                    boolean z16 = this.f75888h;
                    boolean z17 = this.f75889j;
                    C22794r.m29117b(this.f75881a, str4, this.f75883c, str5, this.f75885e, this.f75886f, this.f75887g, z16, z17, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29118c(final boolean z10, final C20618O.c cVar, final boolean z11, final boolean z12, final boolean z13, final InterfaceC7616s interfaceC7616s, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1171531788);
        if (((i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31809O(cVar) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? 256 : 128) | (c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(interfaceC7616s) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE)) & 74899) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            boolean z14 = C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a), C22795s.f75979n) >= 0;
            C7603f c7603fM28290b = C21610l.m28290b(true, c25613qMo31819i);
            InterfaceC7616s interfaceC7616sM10102a = z14 ? C7600c.m10102a(interfaceC7616s, new C7598a(R.drawable.widget_shield_player_landscape), c7603fM28290b, 2) : C7600c.m10102a(interfaceC7616s, new C7598a(R.drawable.widget_shield_player), c7603fM28290b, 2);
            if (!z14) {
                interfaceC7616sM10102a = C18660t.m24789d(interfaceC7616sM10102a, 0.0f, C22795s.f75976k, 0.0f, 0.0f, 13);
            }
            C18665y.m24791a(interfaceC7616sM10102a, 0, 1, C1853i.m3073c(-320603120, true, new C22793q(cVar, z12, z13, z10, z11), c25613qMo31819i), c25613qMo31819i, 3072, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, cVar, z11, z12, z13, interfaceC7616s, i10) { // from class: qc.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f75896a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20618O.c f75897b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f75898c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f75899d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f75900e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC7616s f75901f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z15 = this.f75900e;
                    InterfaceC7616s interfaceC7616s2 = this.f75901f;
                    C22794r.m29118c(this.f75896a, this.f75897b, this.f75898c, this.f75899d, z15, interfaceC7616s2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
