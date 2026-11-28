package p421uc;

import G4.L;
import H0.i;
import O1.h;
import X2.C2699a;
import X2.C2701c;
import X2.C2704f;
import X2.F;
import X2.s;
import Y2.e;
import Z2.H;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.m;
import p042bi.v;
import p135g3.B;
import p135g3.f;
import p135g3.j;
import p135g3.t;
import p135g3.y;
import p242la.r;
import p254m3.a;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p322pc.C5708l;
import p322pc.I;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G {
    public static final void a(final Bitmap bitmap, final int i10, final String str, final String str2, String str3, final String str4, final m mVar, final boolean z10, final e eVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        String str5;
        int i13;
        boolean z11;
        String str6;
        float f10 = b.f67331a;
        C6994q c6994qI = interfaceC6988n.i(-1585347348);
        int i14 = (c6994qI.C(bitmap) ? 4 : 2) | i11;
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.e(i10) ? 256 : 128;
        }
        int i15 = i14 | (c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        int i16 = i12 & 32;
        if (i16 != 0) {
            i13 = i15 | 196608;
            str5 = str3;
        } else {
            str5 = str3;
            i13 = i15 | (c6994qI.O(str5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i17 = i13 | (c6994qI.O(str4) ? 1048576 : 524288) | (c6994qI.C(mVar) ? 8388608 : 4194304);
        if ((100663296 & i11) == 0) {
            z11 = z10;
            i17 |= c6994qI.c(z11) ? 67108864 : 33554432;
        } else {
            z11 = z10;
        }
        if (((i17 | (c6994qI.C(eVar) ? 536870912 : 268435456)) & 306783363) == 306783362 && c6994qI.j()) {
            c6994qI.I();
            str6 = str5;
        } else {
            str6 = i16 != 0 ? null : str5;
            j.a(B.f(B.a(s.a.f25535a), b.f67332a0), 1, 1, i.c(-775551434, true, new p(mVar, bitmap, i10, str4, str6, str, str2, z11, eVar), c6994qI), c6994qI, 3072, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final String str7 = str6;
            s0A0.f85921d = new p() { // from class: uc.m
                {
                    float f11 = b.f67331a;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    float f11 = b.f67331a;
                    G.a(bitmap, i10, str, str2, str7, str4, mVar, z10, eVar, interfaceC6988n2, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final boolean z10, final s.a aVar, final e eVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-959823585);
        if ((((c6994qI.c(z10) ? 4 : 2) | i10 | 48 | (c6994qI.C(eVar) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = s.a.f25535a;
            Context context = (Context) c6994qI.y(X2.j.f25517b);
            int i11 = z10 ? R.drawable.appwidget_pill_pause : R.drawable.appwidget_pill_play;
            String string = context.getString(z10 ? R.string.pause_button : R.string.play_button);
            l.d(string);
            a aVar2 = ((p114f3.a) c6994qI.y(X2.j.f25520e)).f57849e;
            f.a(L.b(t.d(H.a(C2701c.a(B.h(aVar), new C2699a(R.drawable.appwidget_listening_activity_platter), new C2704f(new F(aVar2)), 2), b.f67321Q), b.f67319O, 0.0f, b.f67320P, 0.0f, 10), eVar), null, i.c(-342037759, true, new r(i11, string, aVar2), c6994qI), c6994qI, BR.showDescription, 2);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, aVar, eVar, i10) { // from class: uc.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f76605a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ s.a f76606b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ e f76607c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    e eVar2 = this.f76607c;
                    G.b(this.f76605a, this.f76606b, eVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final ArrayList arrayList, final boolean z10, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(668230442);
        if ((((c6994qI.C(arrayList) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.c(z11) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Context context = (Context) c6994qI.y(X2.j.f25517b);
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(O.f65274m, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(O.f65273k, c6994qI);
            String str = null;
            p263mc.H h3 = arrayList != null ? (p263mc.H) v.d0(arrayList) : null;
            float f10 = b.f67325U;
            if (((Boolean) interfaceC7000t0C.getValue()).booleanValue()) {
                str = ((O.d) interfaceC7000t0C2.getValue()).f65288e;
            } else if (h3 != null) {
                str = h3.f65233c;
            }
            c6994q = c6994qI;
            y.a(null, 0, 0, i.c(-606174138, true, new t(k(str, (((Boolean) interfaceC7000t0C.getValue()).booleanValue() || h3 == null) ? R.drawable.placeholder_music_default_artwork : I.d(h3), f10, c6994qI, BR.showDescription), context, h3, z10, z11, interfaceC7000t0C, interfaceC7000t0C2, arrayList), c6994qI), c6994q, 3072, 7);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(arrayList, z10, z11, i10) { // from class: uc.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ArrayList f76611a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f76612b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f76613c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z12 = this.f76612b;
                    boolean z13 = this.f76613c;
                    G.c(this.f76611a, z12, z13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final Bitmap bitmap, final float f10, final int i10, final String str, final String str2, String str3, final String str4, final m mVar, final boolean z10, final e eVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        final String str5;
        int i13;
        boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-1118825205);
        int i14 = (c6994qI.C(bitmap) ? 4 : 2) | i11 | (c6994qI.d(f10) ? 32 : 16);
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.e(i10) ? 256 : 128;
        }
        int i15 = i14 | (c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        int i16 = i12 & 32;
        if (i16 != 0) {
            i13 = i15 | 196608;
            str5 = str3;
        } else {
            str5 = str3;
            i13 = i15 | (c6994qI.O(str5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i17 = i13 | (c6994qI.O(str4) ? 1048576 : 524288) | (c6994qI.C(mVar) ? 8388608 : 4194304);
        if ((100663296 & i11) == 0) {
            z11 = z10;
            i17 |= c6994qI.c(z11) ? 67108864 : 33554432;
        } else {
            z11 = z10;
        }
        if (((i17 | (c6994qI.C(eVar) ? 536870912 : 268435456)) & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String str6 = i16 != 0 ? null : str5;
            y.a(L.b(t.b(B.c(s.a.f25535a), b.f67341j), mVar), 0, 2, i.c(903119143, true, new x(f10, bitmap, i10, str4, z11, eVar, str6, ((Context) c6994qI.y(X2.j.f25517b)).getResources().getConfiguration().fontScale, str2, str), c6994qI), c6994qI, 3072, 2);
            str5 = str6;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: uc.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    String str7 = str4;
                    m mVar2 = mVar;
                    e eVar2 = eVar;
                    G.d(bitmap, f10, i10, str, str2, str5, str7, mVar2, z10, eVar2, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(ArrayList arrayList, String str, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        String str2;
        int i12;
        String str3;
        H h3;
        C6994q c6994qI = interfaceC6988n.i(1937680445);
        int i13 = (c6994qI.C(arrayList) ? 32 : 16) | i10;
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 = i13 | BR.showDescription;
            str2 = str;
        } else {
            str2 = str;
            i12 = i13 | (c6994qI.O(str2) ? 256 : 128);
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            str3 = str2;
        } else {
            str3 = i14 != 0 ? null : str2;
            H.Companion.getClass();
            c6994qI.P(896791545);
            E1 e10 = X2.j.f25516a;
            long j10 = ((h) c6994qI.y(e10)).f14399a;
            if (O1.f.a(h.c(j10), H.minWidthHorizontal) < 0 || O1.f.a(h.b(j10), H.minHeightHorizontal) < 0 || O1.f.a(h.b(j10), H.maxHeightHorizontal) > 0) {
                h3 = (O1.f.a(h.c(j10), H.minWidthVertical) < 0 || O1.f.a(h.b(j10), H.minHeightVertical) >= 0) ? H.VERTICAL : H.VERTICAL;
            } else {
                h3 = H.HORIZONTAL;
            }
            c6994qI.Y(false);
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(O.f65274m, c6994qI);
            c6994qI.P(-100155340);
            boolean z10 = h3 == H.VERTICAL && (str3 == null || ((Boolean) interfaceC7000t0C.getValue()).booleanValue()) && O1.f.a(h.b(((h) c6994qI.y(e10)).f14399a), b.f67327W) <= 0;
            c6994qI.Y(false);
            if (z10) {
                c6994qI.P(1190371951);
                f(arrayList, ((Boolean) interfaceC7000t0C.getValue()).booleanValue() ? null : str3, c6994qI, ((i12 >> 3) & 14) | 48);
                c6994qI.Y(false);
            } else {
                c6994qI.P(1190612604);
                C5708l.a(true, null, false, false, 0.0f, ((Boolean) interfaceC7000t0C.getValue()).booleanValue() ? null : str3, i.c(564138718, true, new y(str3, h3, arrayList, interfaceC7000t0C), c6994qI), c6994qI, 1573254, 26);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new r(arrayList, str3, i10, i11);
        }
    }

    public static final void f(final ArrayList arrayList, String str, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final String str2;
        C6994q c6994qI = interfaceC6988n.i(-1374174654);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(arrayList) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(true) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            str2 = str;
        } else {
            Context context = (Context) c6994qI.y(X2.j.f25517b);
            O.f65263a.getClass();
            str2 = str;
            C5708l.a(true, context.getString(R.string.appwidget_recently_played_title), false, false, 0.0f, str2, i.c(983099079, true, new z(context, arrayList, C4.f.c(O.f65274m, c6994qI), C4.f.c(O.f65273k, c6994qI)), c6994qI), c6994qI, ((i11 >> 3) & 14) | 1572864 | ((i11 << 9) & 458752), 28);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: uc.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    G.f(arrayList, str2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(final Bitmap bitmap, final int i10, final String str, final String str2, final String str3, final m mVar, final boolean z10, final e eVar, final boolean z11, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        boolean z12;
        float f10 = b.f67331a;
        C6994q c6994qI = interfaceC6988n.i(-1216120570);
        int i13 = (c6994qI.C(bitmap) ? 4 : 2) | i11;
        if ((i11 & BR.showDescription) == 0) {
            i12 = i10;
            i13 |= c6994qI.e(i12) ? 256 : 128;
        } else {
            i12 = i10;
        }
        int i14 = i13 | (c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(str3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(mVar) ? 1048576 : 524288);
        if ((12582912 & i11) == 0) {
            z12 = z10;
            i14 |= c6994qI.c(z12) ? 8388608 : 4194304;
        } else {
            z12 = z10;
        }
        if (((i14 | (c6994qI.C(eVar) ? 67108864 : 33554432) | (c6994qI.c(z11) ? 536870912 : 268435456)) & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f11 = z11 ? b.f67351u : b.f67341j;
            s sVarC = B.c(s.a.f25535a);
            float f12 = b.f67341j;
            j.a(L.b(t.c(sVarC, f12, f12, f12, f11), mVar), 2, 0, i.c(-406324656, true, new C(bitmap, i12, str3, str, str2, z12, eVar), c6994qI), c6994qI, 3072, 4);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: uc.k
                {
                    float f13 = b.f67331a;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    float f13 = b.f67331a;
                    G.g(bitmap, i10, str, str2, str3, mVar, z10, eVar, z11, interfaceC6988n2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(final ArrayList arrayList, final boolean z10, final boolean z11, InterfaceC6988n interfaceC6988n, final int i10) {
        String str;
        p263mc.H h3;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-426602372);
        if ((((c6994qI.C(arrayList) ? 4 : 2) | i10 | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.c(z11) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            E1 e10 = X2.j.f25517b;
            Context context = (Context) c6994qI.y(e10);
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = C4.f.c(O.f65274m, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = C4.f.c(O.f65273k, c6994qI);
            float f10 = ((Context) c6994qI.y(e10)).getResources().getConfiguration().fontScale;
            E1 e11 = X2.j.f25516a;
            float fB = h.b(((h) c6994qI.y(e11)).f14399a) - (b.f67341j * 2);
            if (((Boolean) interfaceC7000t0C.getValue()).booleanValue()) {
                str = ((O.d) interfaceC7000t0C2.getValue()).f65288e;
            } else {
                str = (arrayList == null || (h3 = (p263mc.H) v.d0(arrayList)) == null) ? null : h3.f65233c;
            }
            float f11 = ((double) f10) > 1.0d ? b.f67324T : b.f67323S;
            if (O1.f.a(fB, f11) >= 0) {
                fB = f11;
            }
            p263mc.H h10 = arrayList != null ? (p263mc.H) v.d0(arrayList) : null;
            Bitmap bitmapK = k(str, (((Boolean) interfaceC7000t0C.getValue()).booleanValue() || h10 == null) ? R.drawable.placeholder_music_default_artwork : I.d(h10), fB, c6994qI, 0);
            c6994qI.P(1119282361);
            boolean z12 = !z10 && O1.f.a(h.b(((h) c6994qI.y(e11)).f14399a), b.f67327W) > 0;
            c6994qI.Y(false);
            H0.h hVarC = i.c(542745542, true, new E(bitmapK, fB, context, h10, z12, z10, z11, interfaceC7000t0C, interfaceC7000t0C2, arrayList), c6994qI);
            c6994q = c6994qI;
            j.a(null, 0, 0, hVarC, c6994q, 3072, 7);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(arrayList, z10, z11, i10) { // from class: uc.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ArrayList f76608a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f76609b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f76610c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z13 = this.f76609b;
                    boolean z14 = this.f76610c;
                    G.h(this.f76608a, z13, z14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final String i(p263mc.H h3) {
        String string;
        boolean z10 = h3.f65235e;
        String str = h3.f65232b;
        if (z10) {
            O.f65263a.getClass();
            SpannableString spannableStringB = O.b(str);
            if (spannableStringB != null && (string = spannableStringB.toString()) != null) {
                return string;
            }
        }
        return str;
    }

    public static final List j(ArrayList arrayList, boolean z10, String str) {
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        if (!z10) {
            return v.V(arrayList, 1);
        }
        p263mc.H h3 = (p263mc.H) v.d0(arrayList);
        return l.c(h3 != null ? h3.f65231a : null, str) ? v.V(arrayList, 1) : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bitmap k(String str, int i10, float f10, InterfaceC6988n interfaceC6988n, int i11) {
        Object f11;
        String str2;
        interfaceC6988n.P(-922616489);
        Context context = (Context) interfaceC6988n.y(X2.j.f25517b);
        float fA = b.a(f10);
        interfaceC6988n.P(483929401);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.h(null);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        Integer numValueOf = Integer.valueOf(i10);
        O1.f fVar = new O1.f(f10);
        interfaceC6988n.P(483932802);
        boolean zO = interfaceC6988n.O(str) | interfaceC6988n.C(context) | ((((i11 & 896) ^ BR.showDescription) > 256 && interfaceC6988n.d(f10)) || (i11 & BR.showDescription) == 256) | interfaceC6988n.d(fA) | interfaceC6988n.e(i10);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            str2 = str;
            f11 = new F(str2, context, f10, fA, i10, interfaceC7000t0, null);
            interfaceC6988n.t(f11);
        } else {
            f11 = objA2;
            str2 = str;
        }
        interfaceC6988n.J();
        V.e(str2, numValueOf, fVar, (p) f11, interfaceC6988n);
        Bitmap bitmap = (Bitmap) interfaceC7000t0.getValue();
        interfaceC6988n.J();
        return bitmap;
    }
}
