package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p214K1.C3076h;
import p279N5.C3847B;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p581cb.C10170B0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.C21436c1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"", "message", "Lkotlin/Function0;", "", "onDismiss", "onRetry", "ErrorView", "(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V", "buttonLabel", "LO0/i;", "modifier", "onClick", "ErrorViewContents", "(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V", "Preview", "(Lz0/n;I)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ErrorViewKt {
    public static final void ErrorView(String message, InterfaceC21222a<Unit> onDismiss, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        String strM6520s;
        InterfaceC4280i interfaceC4280iM28181a;
        InterfaceC21222a<Unit> interfaceC21222a2;
        C25613q c25613q;
        C19981l.m26525g(message, "message");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1121820777);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(message) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (interfaceC21222a == null) {
                c25613qMo31819i.mo31810P(1022440204);
                strM6520s = C4303q.m6520s(c25613qMo31819i, C15686R.string.dialog_ok);
                interfaceC4280iM28181a = C21436c1.m28181a(aVar, "ok-button");
                c25613qMo31819i.m31917Y(false);
                interfaceC21222a2 = onDismiss;
            } else {
                c25613qMo31819i.mo31810P(1022586307);
                strM6520s = C4303q.m6520s(c25613qMo31819i, C15686R.string.retry_button_text);
                interfaceC4280iM28181a = C21436c1.m28181a(aVar, "retry-button");
                c25613qMo31819i.m31917Y(false);
                interfaceC21222a2 = interfaceC21222a;
            }
            ErrorViewContents(message, strM6520s, interfaceC4280iM28181a, interfaceC21222a2, c25613qMo31819i, i11 & 14, 0);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10170B0(1, onDismiss);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16083h(message, onDismiss, interfaceC21222a, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorView$lambda$2$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorView$lambda$3(String str, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        ErrorView(str, interfaceC21222a, interfaceC21222a2, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x018c  */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    /* JADX WARN: Code duplicated, block: B:71:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void ErrorViewContents(String message, String buttonLabel, InterfaceC4280i interfaceC4280i, InterfaceC21222a<Unit> onClick, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        InterfaceC4280i.a aVar;
        C20956E.a aVar2;
        int i14;
        boolean z10;
        Object objMo31795A;
        InterfaceC21222a<Unit> interfaceC21222a;
        InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(message, "message");
        C19981l.m26525g(buttonLabel, "buttonLabel");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1292028745);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(message) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(buttonLabel) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(onClick)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i15 != 0) {
                    interfaceC4280i2 = aVar;
                }
                float f10 = 16;
                InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(C5589f1.m8193d(aVar, 1.0f), f10, 85, f10, 25);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                InterfaceC4280i interfaceC4280iM28181a = C21436c1.m28181a(aVar, "error-view-message");
                AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                i14 = i12;
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                C23995S5.m30325b(message, interfaceC4280iM28181a, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getTitle1Emph(), c25613qMo31819i, (i12 & 14) | 48, 0, 130040);
                c25613qMo31819i = c25613qMo31819i;
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
                InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8194e(aVar, 1.0f).mo6436d1(interfaceC4280i4);
                c25613qMo31819i.mo31810P(5004770);
                if ((i14 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (!z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    interfaceC21222a = onClick;
                    objMo31795A = new C3847B(interfaceC21222a, 9);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    interfaceC21222a = onClick;
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(buttonLabel, interfaceC4280iMo6436d1, null, false, null, null, (InterfaceC21222a) objMo31795A, c25613qMo31819i, (i14 >> 3) & 14, 60);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i3 = interfaceC4280i4;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21222a = onClick;
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C16082g(message, buttonLabel, interfaceC4280i3, interfaceC21222a, i10, i11);
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(onClick)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                interfaceC4280i2 = aVar;
            }
            float f11 = 16;
            InterfaceC4280i interfaceC4280iM8151i2 = C5550O0.m8151i(C5589f1.m8193d(aVar, 1.0f), f11, 85, f11, 25);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8151i2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM28181a2 = C21436c1.m28181a(aVar, "error-view-message");
            AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
            i14 = i12;
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            C23995S5.m30325b(message, interfaceC4280iM28181a2, aMSUIKitTheme2.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme2.getTypography(c25613qMo31819i, 6).getTitle1Emph(), c25613qMo31819i, (i12 & 14) | 48, 0, 130040);
            c25613qMo31819i = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            InterfaceC4280i interfaceC4280iMo6436d2 = C5589f1.m8194e(aVar, 1.0f).mo6436d1(interfaceC4280i5);
            c25613qMo31819i.mo31810P(5004770);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z10) {
                interfaceC21222a = onClick;
                objMo31795A = new C3847B(interfaceC21222a, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                interfaceC21222a = onClick;
                objMo31795A = new C3847B(interfaceC21222a, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            LargeButtonKt.LargeButton(buttonLabel, interfaceC4280iMo6436d2, null, false, null, null, (InterfaceC21222a) objMo31795A, c25613qMo31819i, (i14 >> 3) & 14, 60);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i3 = interfaceC4280i5;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                interfaceC4280i2 = aVar;
            }
            float f12 = 16;
            InterfaceC4280i interfaceC4280iM8151i3 = C5550O0.m8151i(C5589f1.m8193d(aVar, 1.0f), f12, 85, f12, 25);
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8151i3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM28181a3 = C21436c1.m28181a(aVar, "error-view-message");
            AMSUIKitTheme aMSUIKitTheme3 = AMSUIKitTheme.INSTANCE;
            i14 = i12;
            InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
            C23995S5.m30325b(message, interfaceC4280iM28181a3, aMSUIKitTheme3.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme3.getTypography(c25613qMo31819i, 6).getTitle1Emph(), c25613qMo31819i, (i12 & 14) | 48, 0, 130040);
            c25613qMo31819i = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            InterfaceC4280i interfaceC4280iMo6436d3 = C5589f1.m8194e(aVar, 1.0f).mo6436d1(interfaceC4280i6);
            c25613qMo31819i.mo31810P(5004770);
            if ((i14 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z10) {
                interfaceC21222a = onClick;
                objMo31795A = new C3847B(interfaceC21222a, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                interfaceC21222a = onClick;
                objMo31795A = new C3847B(interfaceC21222a, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            LargeButtonKt.LargeButton(buttonLabel, interfaceC4280iMo6436d3, null, false, null, null, (InterfaceC21222a) objMo31795A, c25613qMo31819i, (i14 >> 3) & 14, 60);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i3 = interfaceC4280i6;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16082g(message, buttonLabel, interfaceC4280i3, interfaceC21222a, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorViewContents$lambda$6$lambda$5$lambda$4(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorViewContents$lambda$7(String str, String str2, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        ErrorViewContents(str, str2, interfaceC4280i, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    private static final void Preview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1458513979);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$ErrorViewKt.INSTANCE.m32681getLambda$1585085303$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.sheets.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ErrorViewKt.Preview$lambda$8(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$8(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        Preview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
