package p897uc;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20279r;
import mc.C20611H;
import mc.C20618O;
import p048C4.C0558f;
import p134G4.C1516L;
import p151H0.C1852h;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p480X2.C7595F;
import p480X2.C7598a;
import p480X2.C7600c;
import p480X2.C7603f;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p520Z2.C8063H;
import p542a3.C8400m;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.C18660t;
import p651g3.C18665y;
import p759m3.InterfaceC20569a;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p817pc.C21578I;
import p817pc.C21610l;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: uc.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23450G {
    /* JADX INFO: renamed from: a */
    public static final void m29729a(final Bitmap bitmap, final int i10, final String str, final String str2, String str3, final String str4, final C8400m c8400m, final boolean z10, final C7900e c7900e, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        String str5;
        int i13;
        boolean z11;
        String str6;
        float f10 = C21181b.f69006a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1585347348);
        int i14 = (c25613qMo31819i.mo31797C(bitmap) ? 4 : 2) | i11;
        if ((i11 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        int i15 = i14 | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        int i16 = i12 & 32;
        if (i16 != 0) {
            i13 = i15 | 196608;
            str5 = str3;
        } else {
            str5 = str3;
            i13 = i15 | (c25613qMo31819i.mo31809O(str5) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i17 = i13 | (c25613qMo31819i.mo31809O(str4) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(c8400m) ? 8388608 : 4194304);
        if ((100663296 & i11) == 0) {
            z11 = z10;
            i17 |= c25613qMo31819i.mo31813c(z11) ? 67108864 : 33554432;
        } else {
            z11 = z10;
        }
        if (((i17 | (c25613qMo31819i.mo31797C(c7900e) ? 536870912 : 268435456)) & 306783363) == 306783362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str6 = str5;
        } else {
            str6 = i16 != 0 ? null : str5;
            C18650j.m24782a(C18637B.m24773f(C18637B.m24768a(InterfaceC7616s.a.f25880a), C21181b.f69007a0), 1, 1, C1853i.m3073c(-775551434, true, new C23469p(c8400m, bitmap, i10, str4, str6, str, str2, z11, c7900e), c25613qMo31819i), c25613qMo31819i, 3072, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final String str7 = str6;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: uc.m
                {
                    float f11 = C21181b.f69006a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    float f11 = C21181b.f69006a;
                    C23450G.m29729a(bitmap, i10, str, str2, str7, str4, c8400m, z10, c7900e, interfaceC25604n2, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m29730b(final boolean z10, final InterfaceC7616s.a aVar, final C7900e c7900e, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-959823585);
        if ((((c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | 48 | (c25613qMo31819i.mo31797C(c7900e) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC7616s.a.f25880a;
            Context context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
            int i11 = z10 ? R.drawable.appwidget_pill_pause : R.drawable.appwidget_pill_play;
            String string = context.getString(z10 ? R.string.pause_button : R.string.play_button);
            C19981l.m26522d(string);
            InterfaceC20569a interfaceC20569a = ((AbstractC18383a) c25613qMo31819i.mo31835y(C7607j.f25865e)).f59389e;
            C18646f.m24781a(C1516L.m2613b(C18660t.m24789d(C8063H.m10616a(C7600c.m10102a(C18637B.m24775h(aVar), new C7598a(R.drawable.appwidget_listening_activity_platter), new C7603f(new C7595F(interfaceC20569a)), 2), C21181b.f68996Q), C21181b.f68994O, 0.0f, C21181b.f68995P, 0.0f, 10), c7900e), null, C1853i.m3073c(-342037759, true, new C23471r(i11, string, interfaceC20569a), c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, aVar, c7900e, i10) { // from class: uc.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f78354a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC7616s.a f78355b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7900e f78356c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7900e c7900e2 = this.f78356c;
                    C23450G.m29730b(this.f78354a, this.f78355b, c7900e2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m29731c(final ArrayList arrayList, final boolean z10, final boolean z11, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(668230442);
        if ((((c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
            String str = null;
            C20611H c20611h = arrayList != null ? (C20611H) C10083v.m14448d0(arrayList) : null;
            float f10 = C21181b.f69000U;
            if (((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue()) {
                str = ((C20618O.d) interfaceC25623t0M1089c2.getValue()).f66941e;
            } else if (c20611h != null) {
                str = c20611h.f66885c;
            }
            c25613q = c25613qMo31819i;
            C18665y.m24791a(null, 0, 0, C1853i.m3073c(-606174138, true, new C23473t(m29739k(str, (((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue() || c20611h == null) ? R.drawable.placeholder_music_default_artwork : C21578I.m28284d(c20611h), f10, c25613qMo31819i, C13449BR.showDescription), context, c20611h, z10, z11, interfaceC25623t0M1089c, interfaceC25623t0M1089c2, arrayList), c25613qMo31819i), c25613q, 3072, 7);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(arrayList, z10, z11, i10) { // from class: uc.i

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ArrayList f78360a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f78361b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f78362c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f78361b;
                    boolean z13 = this.f78362c;
                    C23450G.m29731c(this.f78360a, z12, z13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m29732d(final Bitmap bitmap, final float f10, final int i10, final String str, final String str2, String str3, final String str4, final C8400m c8400m, final boolean z10, final C7900e c7900e, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        final String str5;
        int i13;
        boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1118825205);
        int i14 = (c25613qMo31819i.mo31797C(bitmap) ? 4 : 2) | i11 | (c25613qMo31819i.mo31814d(f10) ? 32 : 16);
        if ((i11 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        int i15 = i14 | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        int i16 = i12 & 32;
        if (i16 != 0) {
            i13 = i15 | 196608;
            str5 = str3;
        } else {
            str5 = str3;
            i13 = i15 | (c25613qMo31819i.mo31809O(str5) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i17 = i13 | (c25613qMo31819i.mo31809O(str4) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(c8400m) ? 8388608 : 4194304);
        if ((100663296 & i11) == 0) {
            z11 = z10;
            i17 |= c25613qMo31819i.mo31813c(z11) ? 67108864 : 33554432;
        } else {
            z11 = z10;
        }
        if (((i17 | (c25613qMo31819i.mo31797C(c7900e) ? 536870912 : 268435456)) & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String str6 = i16 != 0 ? null : str5;
            C18665y.m24791a(C1516L.m2613b(C18660t.m24787b(C18637B.m24770c(InterfaceC7616s.a.f25880a), C21181b.f69016j), c8400m), 0, 2, C1853i.m3073c(903119143, true, new C23477x(f10, bitmap, i10, str4, z11, c7900e, str6, ((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale, str2, str), c25613qMo31819i), c25613qMo31819i, 3072, 2);
            str5 = str6;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: uc.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    String str7 = str4;
                    C8400m c8400m2 = c8400m;
                    C7900e c7900e2 = c7900e;
                    C23450G.m29732d(bitmap, f10, i10, str, str2, str5, str7, c8400m2, z10, c7900e2, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final void m29733e(ArrayList arrayList, String str, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        String str2;
        int i12;
        String str3;
        EnumC23451H enumC23451H;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1937680445);
        int i13 = (c25613qMo31819i.mo31797C(arrayList) ? 32 : 16) | i10;
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 = i13 | C13449BR.showDescription;
            str2 = str;
        } else {
            str2 = str;
            i12 = i13 | (c25613qMo31819i.mo31809O(str2) ? 256 : 128);
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str3 = str2;
        } else {
            str3 = i14 != 0 ? null : str2;
            EnumC23451H.Companion.getClass();
            c25613qMo31819i.mo31810P(896791545);
            C25519E1 c25519e1 = C7607j.f25861a;
            long j10 = ((C4294h) c25613qMo31819i.mo31835y(c25519e1)).f14582a;
            if (C4292f.m6471a(C4294h.m6477c(j10), EnumC23451H.minWidthHorizontal) < 0 || C4292f.m6471a(C4294h.m6476b(j10), EnumC23451H.minHeightHorizontal) < 0 || C4292f.m6471a(C4294h.m6476b(j10), EnumC23451H.maxHeightHorizontal) > 0) {
                enumC23451H = (C4292f.m6471a(C4294h.m6477c(j10), EnumC23451H.minWidthVertical) < 0 || C4292f.m6471a(C4294h.m6476b(j10), EnumC23451H.minHeightVertical) >= 0) ? EnumC23451H.VERTICAL : EnumC23451H.VERTICAL;
            } else {
                enumC23451H = EnumC23451H.HORIZONTAL;
            }
            c25613qMo31819i.m31917Y(false);
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-100155340);
            boolean z10 = enumC23451H == EnumC23451H.VERTICAL && (str3 == null || ((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue()) && C4292f.m6471a(C4294h.m6476b(((C4294h) c25613qMo31819i.mo31835y(c25519e1)).f14582a), C21181b.f69002W) <= 0;
            c25613qMo31819i.m31917Y(false);
            if (z10) {
                c25613qMo31819i.mo31810P(1190371951);
                m29734f(arrayList, ((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue() ? null : str3, c25613qMo31819i, ((i12 >> 3) & 14) | 48);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1190612604);
                C21610l.m28289a(true, null, false, false, 0.0f, ((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue() ? null : str3, C1853i.m3073c(564138718, true, new C23478y(str3, enumC23451H, arrayList, interfaceC25623t0M1089c), c25613qMo31819i), c25613qMo31819i, 1573254, 26);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20279r(arrayList, str3, i10, i11);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m29734f(final ArrayList arrayList, String str, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1374174654);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(true) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str2 = str;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(C7607j.f25862b);
            C20618O.f66915a.getClass();
            str2 = str;
            C21610l.m28289a(true, context.getString(R.string.appwidget_recently_played_title), false, false, 0.0f, str2, C1853i.m3073c(983099079, true, new C23479z(context, arrayList, C0558f.m1089c(C20618O.f66927m, c25613qMo31819i), C0558f.m1089c(C20618O.f66925k, c25613qMo31819i)), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 1572864 | ((i11 << 9) & 458752), 28);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: uc.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23450G.m29734f(arrayList, str2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m29735g(final Bitmap bitmap, final int i10, final String str, final String str2, final String str3, final C8400m c8400m, final boolean z10, final C7900e c7900e, final boolean z11, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        boolean z12;
        float f10 = C21181b.f69006a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1216120570);
        int i13 = (c25613qMo31819i.mo31797C(bitmap) ? 4 : 2) | i11;
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 = i10;
            i13 |= c25613qMo31819i.mo31815e(i12) ? 256 : 128;
        } else {
            i12 = i10;
        }
        int i14 = i13 | (c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(str3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(c8400m) ? 1048576 : 524288);
        if ((12582912 & i11) == 0) {
            z12 = z10;
            i14 |= c25613qMo31819i.mo31813c(z12) ? 8388608 : 4194304;
        } else {
            z12 = z10;
        }
        if (((i14 | (c25613qMo31819i.mo31797C(c7900e) ? 67108864 : 33554432) | (c25613qMo31819i.mo31813c(z11) ? 536870912 : 268435456)) & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float f11 = z11 ? C21181b.f69027u : C21181b.f69016j;
            InterfaceC7616s interfaceC7616sM24770c = C18637B.m24770c(InterfaceC7616s.a.f25880a);
            float f12 = C21181b.f69016j;
            C18650j.m24782a(C1516L.m2613b(C18660t.m24788c(interfaceC7616sM24770c, f12, f12, f12, f11), c8400m), 2, 0, C1853i.m3073c(-406324656, true, new C23446C(bitmap, i12, str3, str, str2, z12, c7900e), c25613qMo31819i), c25613qMo31819i, 3072, 4);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: uc.k
                {
                    float f13 = C21181b.f69006a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    float f13 = C21181b.f69006a;
                    C23450G.m29735g(bitmap, i10, str, str2, str3, c8400m, z10, c7900e, z11, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m29736h(final ArrayList arrayList, final boolean z10, final boolean z11, InterfaceC25604n interfaceC25604n, final int i10) {
        String str;
        C20611H c20611h;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-426602372);
        if ((((c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C25519E1 c25519e1 = C7607j.f25862b;
            Context context = (Context) c25613qMo31819i.mo31835y(c25519e1);
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(C20618O.f66925k, c25613qMo31819i);
            float f10 = ((Context) c25613qMo31819i.mo31835y(c25519e1)).getResources().getConfiguration().fontScale;
            C25519E1 c25519e2 = C7607j.f25861a;
            float fM6476b = C4294h.m6476b(((C4294h) c25613qMo31819i.mo31835y(c25519e2)).f14582a) - (C21181b.f69016j * 2);
            if (((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue()) {
                str = ((C20618O.d) interfaceC25623t0M1089c2.getValue()).f66941e;
            } else {
                str = (arrayList == null || (c20611h = (C20611H) C10083v.m14448d0(arrayList)) == null) ? null : c20611h.f66885c;
            }
            float f11 = ((double) f10) > 1.0d ? C21181b.f68999T : C21181b.f68998S;
            if (C4292f.m6471a(fM6476b, f11) >= 0) {
                fM6476b = f11;
            }
            C20611H c20611h2 = arrayList != null ? (C20611H) C10083v.m14448d0(arrayList) : null;
            Bitmap bitmapM29739k = m29739k(str, (((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue() || c20611h2 == null) ? R.drawable.placeholder_music_default_artwork : C21578I.m28284d(c20611h2), fM6476b, c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(1119282361);
            boolean z12 = !z10 && C4292f.m6471a(C4294h.m6476b(((C4294h) c25613qMo31819i.mo31835y(c25519e2)).f14582a), C21181b.f69002W) > 0;
            c25613qMo31819i.m31917Y(false);
            C1852h c1852hM3073c = C1853i.m3073c(542745542, true, new C23448E(bitmapM29739k, fM6476b, context, c20611h2, z12, z10, z11, interfaceC25623t0M1089c, interfaceC25623t0M1089c2, arrayList), c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C18650j.m24782a(null, 0, 0, c1852hM3073c, c25613q, 3072, 7);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(arrayList, z10, z11, i10) { // from class: uc.h

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ArrayList f78357a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f78358b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f78359c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z13 = this.f78358b;
                    boolean z14 = this.f78359c;
                    C23450G.m29736h(this.f78357a, z13, z14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final String m29737i(C20611H c20611h) {
        String string;
        boolean z10 = c20611h.f66887e;
        String str = c20611h.f66884b;
        if (z10) {
            C20618O.f66915a.getClass();
            SpannableString spannableStringM27173b = C20618O.m27173b(str);
            if (spannableStringM27173b != null && (string = spannableStringM27173b.toString()) != null) {
                return string;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static final List m29738j(ArrayList arrayList, boolean z10, String str) {
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        if (!z10) {
            return C10083v.m14440V(arrayList, 1);
        }
        C20611H c20611h = (C20611H) C10083v.m14448d0(arrayList);
        return C19981l.m26521c(c20611h != null ? c20611h.f66883a : null, str) ? C10083v.m14440V(arrayList, 1) : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final Bitmap m29739k(String str, int i10, float f10, InterfaceC25604n interfaceC25604n, int i11) {
        Object c23449f;
        String str2;
        interfaceC25604n.mo31810P(-922616489);
        Context context = (Context) interfaceC25604n.mo31835y(C7607j.f25862b);
        float fM27875a = C21181b.m27875a(f10);
        interfaceC25604n.mo31810P(483929401);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        Integer numValueOf = Integer.valueOf(i10);
        C4292f c4292f = new C4292f(f10);
        interfaceC25604n.mo31810P(483932802);
        boolean zMo31809O = interfaceC25604n.mo31809O(str) | interfaceC25604n.mo31797C(context) | ((((i11 & 896) ^ C13449BR.showDescription) > 256 && interfaceC25604n.mo31814d(f10)) || (i11 & C13449BR.showDescription) == 256) | interfaceC25604n.mo31814d(fM27875a) | interfaceC25604n.mo31815e(i10);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            str2 = str;
            c23449f = new C23449F(str2, context, f10, fM27875a, i10, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(c23449f);
        } else {
            c23449f = objMo31795A2;
            str2 = str;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31752e(str2, numValueOf, c4292f, (InterfaceC21237p) c23449f, interfaceC25604n);
        Bitmap bitmap = (Bitmap) interfaceC25623t0.getValue();
        interfaceC25604n.mo31804J();
        return bitmap;
    }
}
