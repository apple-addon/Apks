package sc;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23173n {
    /* JADX INFO: renamed from: a */
    public static final void m29475a(InterfaceC4280i.a aVar, final String str, final String str2, final String str3, final List listItems, final String listSectionTitle, final int i10, final String str4, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613q;
        C19981l.m26525g(listItems, "listItems");
        C19981l.m26525g(listSectionTitle, "listSectionTitle");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1219552616);
        int i12 = i11 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(listItems) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(listSectionTitle) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31815e(i10) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(str4) ? 8388608 : 4194304);
        if ((4793491 & i12) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            C23176q c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            boolean z10 = str4 != null;
            c25613q = c25613qMo31819i;
            C23184y.m29478b(str4 != null ? listSectionTitle : null, z10, false, str4, C1853i.m3073c(-632690040, true, new C23172m(str3, i10, str, c23176q, str2, listSectionTitle, listItems), c25613qMo31819i), c25613q, 196614 | ((i12 >> 9) & 57344), 8);
        }
        final InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, str3, listItems, listSectionTitle, i10, str4, i11) { // from class: sc.l

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f77360b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f77361c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f77362d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List f77363e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ String f77364f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ int f77365g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ String f77366h;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i13 = this.f77365g;
                    String str5 = this.f77366h;
                    C23173n.m29475a(this.f77359a, this.f77360b, this.f77361c, this.f77362d, this.f77363e, this.f77364f, i13, str5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
