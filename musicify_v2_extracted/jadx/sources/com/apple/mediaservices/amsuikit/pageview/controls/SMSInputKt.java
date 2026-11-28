package com.apple.mediaservices.amsuikit.pageview.controls;

import S.O0;
import Ta.V;
import com.apple.android.music.library3.librarypin.o;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "errorText", "LO0/i;", "modifier", "", "SMSInputError", "(Ljava/lang/String;LO0/i;Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SMSInputKt {
    public static final void SMSInputError(final String str, final O0.i modifier, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        l.g(modifier, "modifier");
        C6994q c6994qI = interfaceC6988n.i(-82750492);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(modifier) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            if (str == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.e
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            O0.i iVar = modifier;
                            int i12 = i10;
                            return SMSInputKt.SMSInputError$lambda$0(str, iVar, i12, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            float f10 = 15;
            O0.i iVarI = O0.i(modifier, f10, 10, f10, 0);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            c6994q = c6994qI;
            S5.b(str, iVarI, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m521getSystemRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getSubhead(), c6994q, i11 & 14, 0, 131064);
        }
        S0 s0A1 = c6994q.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new V(str, modifier, i10, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSInputError$lambda$0(String str, O0.i iVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        SMSInputError(str, iVar, interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSInputError$lambda$1(String str, O0.i iVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        SMSInputError(str, iVar, interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }
}
