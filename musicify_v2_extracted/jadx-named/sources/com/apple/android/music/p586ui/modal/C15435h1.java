package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23958N2;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15435h1 {
    /* JADX INFO: renamed from: a */
    public static final void m19258a(final int i10, final InterfaceC4280i interfaceC4280i, final String text, final InterfaceC21222a onDismiss, InterfaceC25604n interfaceC25604n, final boolean z10) {
        C25613q c25613q;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1632277183);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(null) ? 32 : 16) | (c25613qMo31819i.mo31809O(text) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onDismiss) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23958N2.m30303a(onDismiss, interfaceC4280i, C23958N2.m30308f(z10, c25613qMo31819i, (i11 >> 9) & 14, 2), 0.0f, false, null, 0L, 0L, 0.0f, 0L, null, null, null, C1853i.m3073c(-133088479, true, new C15432g1(text), c25613qMo31819i), c25613q, ((i11 >> 12) & 14) | ((i11 << 3) & 112), 3072, 8184);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC4280i, text, onDismiss, z10) { // from class: com.apple.android.music.ui.modal.f1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4280i f52275a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f52276b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f52277c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f52278d;

                {
                    this.f52275a = interfaceC4280i;
                    this.f52276b = text;
                    this.f52277c = z10;
                    this.f52278d = onDismiss;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z11 = this.f52277c;
                    InterfaceC21222a interfaceC21222a = this.f52278d;
                    C15435h1.m19258a(iM16738m, this.f52275a, this.f52276b, interfaceC21222a, (InterfaceC25604n) obj, z11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
