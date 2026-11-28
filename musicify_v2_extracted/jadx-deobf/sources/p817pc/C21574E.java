package p817pc;

import com.apple.android.music.collection2.fragment.C11199i;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.InterfaceC20626a;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21574E {

    /* JADX INFO: renamed from: pc.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC20626a, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f70041a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f70042b;

        public a(float f10, boolean z10) {
            this.f70041a = f10;
            this.f70042b = z10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC20626a interfaceC20626a, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC20626a item = interfaceC20626a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(item) : interfaceC25604n2.mo31797C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C21570A.m28265a(item, this.f70041a, this.f70042b, interfaceC25604n2, iIntValue & 14);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28266a(final boolean z10, final String str, final ArrayList arrayList, String str2, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        String str3;
        int i12;
        final String str4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1579171371);
        int i13 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(arrayList) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str3 = str2;
        } else {
            str3 = str2;
            i12 = i13 | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str4 = str3;
        } else {
            String str5 = i14 != 0 ? null : str3;
            C21610l.m28289a(z10, str, false, false, 0.0f, str5, C1853i.m3073c(-1543023376, true, new C21573D(str5, arrayList), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 1572864 | (i12 & 112) | ((i12 << 6) & 458752), 28);
            str4 = str5;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.B
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str6 = str;
                    ArrayList arrayList2 = arrayList;
                    String str7 = str4;
                    C21574E.m28266a(z10, str6, arrayList2, str7, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m28267b(final List<? extends InterfaceC20626a> list, final float f10, final boolean z10, Integer num, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final Integer num2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(31938652);
        int i13 = (c25613qMo31819i.mo31797C(list) ? 4 : 2) | i10;
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
        } else {
            i12 = i13 | (c25613qMo31819i.mo31809O(num) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            num2 = num;
        } else {
            Integer num3 = i14 != 0 ? null : num;
            C21591W.m28286a(list, f10, null, 0, num3, 0.0f, C1853i.m3073c(1280400942, true, new a(f10, z10), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 1572912 | ((i12 << 3) & 57344));
            num2 = num3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(list, f10, z10, num2, i10, i11) { // from class: pc.C

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f70033a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ float f70034b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f70035c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Integer f70036d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f70037e;

                {
                    this.f70037e = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                    Integer num4 = this.f70036d;
                    int i15 = this.f70037e;
                    C21574E.m28267b(this.f70033a, this.f70034b, this.f70035c, num4, (InterfaceC25604n) obj, iM16738m, i15);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m28268c(ArrayList arrayList, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-72860409);
        int i11 = (c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (arrayList == null || arrayList.isEmpty()) {
            c25613qMo31819i.mo31810P(-1346584759);
            ArrayList arrayList2 = new ArrayList(8);
            for (int i12 = 0; i12 < 8; i12++) {
                arrayList2.add(Integer.valueOf(i12));
            }
            C21600c0.m28287a(arrayList2, null, null, C21595a.f70149a, c25613qMo31819i, 24576);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31810P(-1346396031);
            C21600c0.m28287a(arrayList, null, null, C21595a.f70150b, c25613qMo31819i, (i11 & 14) | 24576);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11199i(i10, 2, arrayList);
        }
    }
}
