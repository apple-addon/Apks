package sc;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p581cb.C10260o0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23175p {
    /* JADX INFO: renamed from: a */
    public static final void m29476a(int i10, InterfaceC4280i.a aVar, String str, String str2, List items, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(items, "items");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1864063294);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(items) ? 32 : 16) | C13449BR.showDescription | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            int i12 = i11 << 3;
            C23184y.m29478b(str, false, false, str2, C1853i.m3073c(767137822, true, new C23174o(items), c25613qMo31819i), c25613qMo31819i, (i12 & 112) | 196614 | (i12 & 57344), 12);
        }
        InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10260o0(i10, aVar2, str, str2, items);
        }
    }
}
