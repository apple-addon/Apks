package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p408Ta.C6392V;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"", "errorText", "LO0/i;", "modifier", "", "SMSInputError", "(Ljava/lang/String;LO0/i;Lz0/n;I)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SMSInputKt {
    public static final void SMSInputError(final String str, final InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C19981l.m26525g(modifier, "modifier");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-82750492);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(modifier) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            if (str == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.e
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            InterfaceC4280i interfaceC4280i = modifier;
                            int i12 = i10;
                            return SMSInputKt.SMSInputError$lambda$0(str, interfaceC4280i, i12, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            float f10 = 15;
            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(modifier, f10, 10, f10, 0);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, interfaceC4280iM8151i, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32826getSystemRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getSubhead(), c25613q, i11 & 14, 0, 131064);
        }
        C25550S0 c25550s0M31919a1 = c25613q.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C6392V(str, modifier, i10, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSInputError$lambda$0(String str, InterfaceC4280i interfaceC4280i, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        SMSInputError(str, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSInputError$lambda$1(String str, InterfaceC4280i interfaceC4280i, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        SMSInputError(str, interfaceC4280i, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
