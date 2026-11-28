package p113F4;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: F4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1269a implements InterfaceC24308n {

    /* JADX INFO: renamed from: a */
    public final C0497K f3834a = new C0497K();

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        C0229a c0229aM477a;
        C0497K c0497k = this.f3834a;
        c0497k.m881L(bArr, i11 + i10);
        c0497k.m883N(i10);
        ArrayList arrayList = new ArrayList();
        while (c0497k.m885a() > 0) {
            C1255m.m2199m("Incomplete Mp4Webvtt Top Level box header found.", c0497k.m885a() >= 8);
            int iM894m = c0497k.m894m();
            if (c0497k.m894m() == 1987343459) {
                int i12 = iM894m - 8;
                CharSequence charSequenceM2232f = null;
                C0229a.a aVarM2234a = null;
                while (i12 > 0) {
                    C1255m.m2199m("Incomplete vtt cue box header found.", i12 >= 8);
                    int iM894m2 = c0497k.m894m();
                    int iM894m3 = c0497k.m894m();
                    int i13 = iM894m2 - 8;
                    byte[] bArr2 = c0497k.f1631a;
                    int i14 = c0497k.f1632b;
                    int i15 = C0519d0.f1713a;
                    String str = new String(bArr2, i14, i13, StandardCharsets.UTF_8);
                    c0497k.m884O(i13);
                    i12 = (i12 - 8) - i13;
                    if (iM894m3 == 1937011815) {
                        C1274f.d dVar = new C1274f.d();
                        C1274f.m2231e(str, dVar);
                        aVarM2234a = dVar.m2234a();
                    } else if (iM894m3 == 1885436268) {
                        charSequenceM2232f = C1274f.m2232f(null, str.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceM2232f == null) {
                    charSequenceM2232f = "";
                }
                if (aVarM2234a != null) {
                    aVarM2234a.f831a = charSequenceM2232f;
                    aVarM2234a.f832b = null;
                    c0229aM477a = aVarM2234a.m477a();
                } else {
                    Pattern pattern = C1274f.f3859a;
                    C1274f.d dVar2 = new C1274f.d();
                    dVar2.f3874c = charSequenceM2232f;
                    c0229aM477a = dVar2.m2234a().m477a();
                }
                arrayList.add(c0229aM477a);
            } else {
                c0497k.m884O(iM894m - 8);
            }
        }
        interfaceC0540o.accept(new C24297c(arrayList, C16311C.TIME_UNSET, C16311C.TIME_UNSET));
    }
}
