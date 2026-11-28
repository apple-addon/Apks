package p281nc;

import H0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import kotlin.Unit;
import p308oi.p;
import p322pc.C5708l;
import p322pc.c0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final void a(final boolean z10, final String str, final ArrayList arrayList, String str2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        String str3;
        int i12;
        final String str4;
        C6994q c6994qI = interfaceC6988n.i(-329521730);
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
            C5708l.a(z10, str, false, false, 0.0f, str5, i.c(-1954258343, true, new i(str5, arrayList), c6994qI), c6994qI, (i12 & 14) | 1572864 | (i12 & 112) | ((i12 << 6) & 458752), 28);
            str4 = str5;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: nc.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    String str6 = str;
                    ArrayList arrayList2 = arrayList;
                    String str7 = str4;
                    j.a(z10, str6, arrayList2, str7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final void b(ArrayList arrayList, InterfaceC6988n interfaceC6988n, final int i10) {
        final ArrayList arrayList2;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(198030865);
        int i11 = (c6994qI.C(arrayList) ? 4 : 2) | i10;
        if ((i11 & 3) != 2 || !c6994qI.j()) {
            if (arrayList != null) {
                arrayList2 = arrayList;
                c0.a(arrayList2, null, null, o.f65854a, c6994qI, (i11 & 14) | 24576);
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(i10, arrayList2) { // from class: nc.h

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ ArrayList f65835a;

                    {
                        this.f65835a = arrayList2;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        j.b(this.f65835a, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        arrayList2 = arrayList;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, arrayList2) { // from class: nc.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ ArrayList f65835a;

                {
                    this.f65835a = arrayList2;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    j.b(this.f65835a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
