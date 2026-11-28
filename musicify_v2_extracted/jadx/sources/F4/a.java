package F4;

import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import F3.m;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3822a = new K();

    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<p450w4.c> interfaceC0997o) {
        B3.a aVarA;
        K k10 = this.f3822a;
        k10.L(bArr, i11 + i10);
        k10.N(i10);
        ArrayList arrayList = new ArrayList();
        while (k10.a() > 0) {
            m.m("Incomplete Mp4Webvtt Top Level box header found.", k10.a() >= 8);
            int iM = k10.m();
            if (k10.m() == 1987343459) {
                int i12 = iM - 8;
                CharSequence charSequenceF = null;
                B3.a.C0012a c0012aA = null;
                while (i12 > 0) {
                    m.m("Incomplete vtt cue box header found.", i12 >= 8);
                    int iM2 = k10.m();
                    int iM3 = k10.m();
                    int i13 = iM2 - 8;
                    byte[] bArr2 = k10.f1638a;
                    int i14 = k10.f1639b;
                    int i15 = d0.f1720a;
                    String str = new String(bArr2, i14, i13, StandardCharsets.UTF_8);
                    k10.O(i13);
                    i12 = (i12 - 8) - i13;
                    if (iM3 == 1937011815) {
                        f.d dVar = new f.d();
                        f.e(str, dVar);
                        c0012aA = dVar.a();
                    } else if (iM3 == 1885436268) {
                        charSequenceF = f.f(null, str.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (c0012aA != null) {
                    c0012aA.f851a = charSequenceF;
                    c0012aA.f852b = null;
                    aVarA = c0012aA.a();
                } else {
                    Pattern pattern = f.f3846a;
                    f.d dVar2 = new f.d();
                    dVar2.f3861c = charSequenceF;
                    aVarA = dVar2.a().a();
                }
                arrayList.add(aVarA);
            } else {
                k10.O(iM - 8);
            }
        }
        interfaceC0997o.accept(new p450w4.c(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }
}
