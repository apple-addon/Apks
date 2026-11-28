package p322pc;

import H0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p263mc.InterfaceC5482a;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC5482a, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f68353b;

        public a(float f10, boolean z10) {
            this.f68352a = f10;
            this.f68353b = z10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC5482a interfaceC5482a, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC5482a item = interfaceC5482a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(item) : interfaceC6988n2.C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                A.a(item, this.f68352a, this.f68353b, interfaceC6988n2, iIntValue & 14);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final boolean z10, final String str, final ArrayList arrayList, String str2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        String str3;
        int i12;
        final String str4;
        C6994q c6994qI = interfaceC6988n.i(1579171371);
        int i13 = (c6994qI.c(z10) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(arrayList) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str3 = str2;
        } else {
            str3 = str2;
            i12 = i13 | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            str4 = str3;
        } else {
            String str5 = i14 != 0 ? null : str3;
            C5708l.a(z10, str, false, false, 0.0f, str5, i.c(-1543023376, true, new D(str5, arrayList), c6994qI), c6994qI, (i12 & 14) | 1572864 | (i12 & 112) | ((i12 << 6) & 458752), 28);
            str4 = str5;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: pc.B
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    String str6 = str;
                    ArrayList arrayList2 = arrayList;
                    String str7 = str4;
                    E.a(z10, str6, arrayList2, str7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final List<? extends InterfaceC5482a> list, final float f10, final boolean z10, Integer num, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final Integer num2;
        C6994q c6994qI = interfaceC6988n.i(31938652);
        int i13 = (c6994qI.C(list) ? 4 : 2) | i10;
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
        } else {
            i12 = i13 | (c6994qI.O(num) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            num2 = num;
        } else {
            Integer num3 = i14 != 0 ? null : num;
            W.a(list, f10, null, 0, num3, 0.0f, i.c(1280400942, true, new a(f10, z10), c6994qI), c6994qI, (i12 & 14) | 1572912 | ((i12 << 3) & 57344));
            num2 = num3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(list, f10, z10, num2, i10, i11) { // from class: pc.C

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f68344a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ float f68345b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f68346c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Integer f68347d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f68348e;

                {
                    this.f68348e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(BR.thumbnailBGColor);
                    Integer num4 = this.f68347d;
                    int i15 = this.f68348e;
                    E.b(this.f68344a, this.f68345b, this.f68346c, num4, (InterfaceC6988n) obj, iM, i15);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(ArrayList arrayList, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-72860409);
        int i11 = (c6994qI.C(arrayList) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else if (arrayList == null || arrayList.isEmpty()) {
            c6994qI.P(-1346584759);
            ArrayList arrayList2 = new ArrayList(8);
            for (int i12 = 0; i12 < 8; i12++) {
                arrayList2.add(Integer.valueOf(i12));
            }
            c0.a(arrayList2, null, null, C5697a.f68460a, c6994qI, 24576);
            c6994qI.Y(false);
        } else {
            c6994qI.P(-1346396031);
            c0.a(arrayList, null, null, C5697a.f68461b, c6994qI, (i11 & 14) | 24576);
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection2.fragment.i(i10, 2, arrayList);
        }
    }
}
