package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.p588ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2533x;
import p212K.C3058w;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p438V0.C6981a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\r\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "LO0/i;", "modifier", "continueButtonModifier", "onContinue", "", "isLoading", "continueEnabled", "Lkotlin/Function1;", "LS/A;", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "SMSScaffold", "(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SMSScaffoldKt {
    /* JADX WARN: Code duplicated, block: B:102:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01de  */
    /* JADX WARN: Code duplicated, block: B:106:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0231  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    /* JADX WARN: Code duplicated, block: B:114:0x0240  */
    /* JADX WARN: Code duplicated, block: B:118:0x0279  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:95:0x0178  */
    /* JADX WARN: Code duplicated, block: B:98:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0185  */
    public static final void SMSScaffold(final InterfaceC21222a<Unit> onDismissRequest, InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, final InterfaceC21222a<Unit> onContinue, final boolean z10, final boolean z11, final InterfaceC21238q<? super InterfaceC5512A, ? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i3;
        int i13;
        InterfaceC4280i interfaceC4280i4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        InterfaceC4280i.a aVar;
        InterfaceC4280i interfaceC4280i5;
        C20956E.a aVar2;
        boolean z12;
        Object objMo31795A;
        boolean z13;
        final InterfaceC4280i interfaceC4280i6;
        boolean z14;
        Object objMo31795A2;
        final InterfaceC4280i interfaceC4280i7;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onContinue, "onContinue");
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1786391796);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i3 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC4280i4 = interfaceC4280i2;
                    if (c25613qMo31819i.mo31809O(interfaceC4280i4)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if (c25613qMo31819i.mo31797C(onContinue)) {
                        i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i12 |= i15;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (c25613qMo31819i.mo31813c(z10)) {
                        i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        if (c25613qMo31819i.mo31813c(z11)) {
                            i17 = 131072;
                        } else {
                            i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31797C(content)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                    if ((599187 & i12) == 599186 || !c25613qMo31819i.mo31820j()) {
                        aVar = InterfaceC4280i.a.f14547a;
                        if (i19 != 0) {
                            interfaceC4280i5 = aVar;
                        } else {
                            interfaceC4280i5 = interfaceC4280i3;
                        }
                        if (i13 != 0) {
                            interfaceC4280i4 = aVar;
                        }
                        C4276e.a aVar3 = InterfaceC4274c.a.f14533n;
                        InterfaceC4280i interfaceC4280iMo6436d1 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                        C5584e.l lVar = C5584e.f18974c;
                        C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar3, c25613qMo31819i, 48);
                        int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar2 = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar2);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                        C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
                        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                        C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                        C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                        C25528H1.m31691b(c25613qMo31819i, c26255a);
                        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                        C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                        C5515B c5515b = C5515B.f18790a;
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i12 & 14) == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        z13 = z12;
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        if (z13 || objMo31795A == c26305a) {
                            objMo31795A = new C16016f(0, onDismissRequest);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280i8 = interfaceC4280i4;
                        ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                        InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                        C5647z c5647zM8244a2 = C5641x.m8244a(lVar, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                        int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar2);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                        content.invoke(c5515b, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(c5515b.mo8121a(1.0f, true), c25613qMo31819i);
                        String strM6520s = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                        interfaceC4280i6 = interfaceC4280i8;
                        InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                        ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                        c25613qMo31819i.mo31810P(5004770);
                        if ((i12 & 7168) == 2048) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (z14 || objMo31795A2 == c26305a) {
                            objMo31795A2 = new C16017g(0, onContinue);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        c25613qMo31819i.m31917Y(false);
                        LargeButtonKt.LargeButton(strM6520s, interfaceC4280iM8194e, null, z11, null, buttonLoadingStateFromBool$default, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                        c25613qMo31819i = c25613qMo31819i;
                        C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(true);
                        interfaceC4280i7 = interfaceC4280i5;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC4280i7 = interfaceC4280i3;
                        interfaceC4280i6 = interfaceC4280i4;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                InterfaceC21222a interfaceC21222a = onDismissRequest;
                                InterfaceC21222a interfaceC21222a2 = onContinue;
                                InterfaceC21238q interfaceC21238q = content;
                                int i20 = i10;
                                int i21 = i11;
                                return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar4 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d2 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar2 = C5584e.f18974c;
                    C5647z c5647zM8244a3 = C5641x.m8244a(lVar2, aVar4, c25613qMo31819i, 48);
                    int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a3, cVar2, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar2);
                    InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a2);
                    InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
                    C5515B c5515b2 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i9 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a4 = C5641x.m8244a(lVar2, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a4, cVar2, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613qMo31819i);
                    C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                    C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613qMo31819i);
                    content.invoke(c5515b2, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b2.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s2 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i9;
                    InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default2 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s2, interfaceC4280iM8194e2, null, z11, null, buttonLoadingStateFromBool$default2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar5 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d3 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar3 = C5584e.f18974c;
                    C5647z c5647zM8244a5 = C5641x.m8244a(lVar3, aVar5, c25613qMo31819i, 48);
                    int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar3 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a5, cVar3, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T5, eVar3, c25613qMo31819i);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar3);
                    InterfaceC21000g.a.C26255a c26255a3 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a3);
                    InterfaceC21000g.a.d dVar3 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c5, dVar3, c25613qMo31819i);
                    C5515B c5515b3 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i10 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h3 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a6 = C5641x.m8244a(lVar3, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8150h3, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a6, cVar3, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T6, eVar3, c25613qMo31819i);
                    C2533x.m4044f(iHashCode6, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a3);
                    C25528H1.m31692c(interfaceC4280iM6435c6, dVar3, c25613qMo31819i);
                    content.invoke(c5515b3, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b3.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s3 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i10;
                    InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default3 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s3, interfaceC4280iM8194e3, null, z11, null, buttonLoadingStateFromBool$default3, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            InterfaceC21222a interfaceC21222a = onDismissRequest;
                            InterfaceC21222a interfaceC21222a2 = onContinue;
                            InterfaceC21238q interfaceC21238q = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC4280i4 = interfaceC4280i2;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(onContinue)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31813c(z10)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar6 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d4 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar4 = C5584e.f18974c;
                    C5647z c5647zM8244a7 = C5641x.m8244a(lVar4, aVar6, c25613qMo31819i, 48);
                    int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iMo6436d4, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar4 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a7, cVar4, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar4 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T7, eVar4, c25613qMo31819i);
                    Integer numValueOf4 = Integer.valueOf(iHashCode7);
                    InterfaceC21000g.a.b bVar4 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf4, bVar4);
                    InterfaceC21000g.a.C26255a c26255a4 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a4);
                    InterfaceC21000g.a.d dVar4 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c7, dVar4, c25613qMo31819i);
                    C5515B c5515b4 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a4 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i11 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h4 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a8 = C5641x.m8244a(lVar4, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode8 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iM8150h4, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a8, cVar4, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T8, eVar4, c25613qMo31819i);
                    C2533x.m4044f(iHashCode8, c25613qMo31819i, bVar4, c25613qMo31819i, c26255a4);
                    C25528H1.m31692c(interfaceC4280iM6435c8, dVar4, c25613qMo31819i);
                    content.invoke(c5515b4, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b4.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s4 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i11;
                    InterfaceC4280i interfaceC4280iM8194e4 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default4 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s4, interfaceC4280iM8194e4, null, z11, null, buttonLoadingStateFromBool$default4, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar7 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d5 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar5 = C5584e.f18974c;
                    C5647z c5647zM8244a9 = C5641x.m8244a(lVar5, aVar7, c25613qMo31819i, 48);
                    int iHashCode9 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iMo6436d5, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar5 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a9, cVar5, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar5 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T9, eVar5, c25613qMo31819i);
                    Integer numValueOf5 = Integer.valueOf(iHashCode9);
                    InterfaceC21000g.a.b bVar5 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf5, bVar5);
                    InterfaceC21000g.a.C26255a c26255a5 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a5);
                    InterfaceC21000g.a.d dVar5 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c9, dVar5, c25613qMo31819i);
                    C5515B c5515b5 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a5 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i12 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h5 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a10 = C5641x.m8244a(lVar5, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode10 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280iM8150h5, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a10, cVar5, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T10, eVar5, c25613qMo31819i);
                    C2533x.m4044f(iHashCode10, c25613qMo31819i, bVar5, c25613qMo31819i, c26255a5);
                    C25528H1.m31692c(interfaceC4280iM6435c10, dVar5, c25613qMo31819i);
                    content.invoke(c5515b5, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b5.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s5 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i12;
                    InterfaceC4280i interfaceC4280iM8194e5 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default5 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s5, interfaceC4280iM8194e5, null, z11, null, buttonLoadingStateFromBool$default5, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            InterfaceC21222a interfaceC21222a = onDismissRequest;
                            InterfaceC21222a interfaceC21222a2 = onContinue;
                            InterfaceC21238q interfaceC21238q = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar8 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d6 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar6 = C5584e.f18974c;
                C5647z c5647zM8244a11 = C5641x.m8244a(lVar6, aVar8, c25613qMo31819i, 48);
                int iHashCode11 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11 = C4279h.m6435c(interfaceC4280iMo6436d6, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar6 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a11, cVar6, c25613qMo31819i);
                InterfaceC21000g.a.e eVar6 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T11, eVar6, c25613qMo31819i);
                Integer numValueOf6 = Integer.valueOf(iHashCode11);
                InterfaceC21000g.a.b bVar6 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf6, bVar6);
                InterfaceC21000g.a.C26255a c26255a6 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a6);
                InterfaceC21000g.a.d dVar6 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c11, dVar6, c25613qMo31819i);
                C5515B c5515b6 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a6 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i13 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h6 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a12 = C5641x.m8244a(lVar6, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode12 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T12 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c12 = C4279h.m6435c(interfaceC4280iM8150h6, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a12, cVar6, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T12, eVar6, c25613qMo31819i);
                C2533x.m4044f(iHashCode12, c25613qMo31819i, bVar6, c25613qMo31819i, c26255a6);
                C25528H1.m31692c(interfaceC4280iM6435c12, dVar6, c25613qMo31819i);
                content.invoke(c5515b6, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b6.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s6 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i13;
                InterfaceC4280i interfaceC4280iM8194e6 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default6 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s6, interfaceC4280iM8194e6, null, z11, null, buttonLoadingStateFromBool$default6, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar9 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d7 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar7 = C5584e.f18974c;
                C5647z c5647zM8244a13 = C5641x.m8244a(lVar7, aVar9, c25613qMo31819i, 48);
                int iHashCode13 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T13 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c13 = C4279h.m6435c(interfaceC4280iMo6436d7, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar7 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a13, cVar7, c25613qMo31819i);
                InterfaceC21000g.a.e eVar7 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T13, eVar7, c25613qMo31819i);
                Integer numValueOf7 = Integer.valueOf(iHashCode13);
                InterfaceC21000g.a.b bVar7 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf7, bVar7);
                InterfaceC21000g.a.C26255a c26255a7 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a7);
                InterfaceC21000g.a.d dVar7 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c13, dVar7, c25613qMo31819i);
                C5515B c5515b7 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a7 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i14 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h7 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a14 = C5641x.m8244a(lVar7, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode14 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T14 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c14 = C4279h.m6435c(interfaceC4280iM8150h7, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a14, cVar7, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T14, eVar7, c25613qMo31819i);
                C2533x.m4044f(iHashCode14, c25613qMo31819i, bVar7, c25613qMo31819i, c26255a7);
                C25528H1.m31692c(interfaceC4280iM6435c14, dVar7, c25613qMo31819i);
                content.invoke(c5515b7, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b7.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s7 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i14;
                InterfaceC4280i interfaceC4280iM8194e7 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default7 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s7, interfaceC4280iM8194e7, null, z11, null, buttonLoadingStateFromBool$default7, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21222a interfaceC21222a = onDismissRequest;
                        InterfaceC21222a interfaceC21222a2 = onContinue;
                        InterfaceC21238q interfaceC21238q = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i3 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i4 = interfaceC4280i2;
                if (c25613qMo31819i.mo31809O(interfaceC4280i4)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(onContinue)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31813c(z10)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31797C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar10 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d8 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar8 = C5584e.f18974c;
                    C5647z c5647zM8244a15 = C5641x.m8244a(lVar8, aVar10, c25613qMo31819i, 48);
                    int iHashCode15 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T15 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c15 = C4279h.m6435c(interfaceC4280iMo6436d8, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar8 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a15, cVar8, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar8 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T15, eVar8, c25613qMo31819i);
                    Integer numValueOf8 = Integer.valueOf(iHashCode15);
                    InterfaceC21000g.a.b bVar8 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf8, bVar8);
                    InterfaceC21000g.a.C26255a c26255a8 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a8);
                    InterfaceC21000g.a.d dVar8 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c15, dVar8, c25613qMo31819i);
                    C5515B c5515b8 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a8 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i15 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h8 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a16 = C5641x.m8244a(lVar8, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode16 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T16 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c16 = C4279h.m6435c(interfaceC4280iM8150h8, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a16, cVar8, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T16, eVar8, c25613qMo31819i);
                    C2533x.m4044f(iHashCode16, c25613qMo31819i, bVar8, c25613qMo31819i, c26255a8);
                    C25528H1.m31692c(interfaceC4280iM6435c16, dVar8, c25613qMo31819i);
                    content.invoke(c5515b8, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b8.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s8 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i15;
                    InterfaceC4280i interfaceC4280iM8194e8 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default8 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s8, interfaceC4280iM8194e8, null, z11, null, buttonLoadingStateFromBool$default8, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                } else {
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i19 != 0) {
                        interfaceC4280i5 = aVar;
                    } else {
                        interfaceC4280i5 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        interfaceC4280i4 = aVar;
                    }
                    C4276e.a aVar11 = InterfaceC4274c.a.f14533n;
                    InterfaceC4280i interfaceC4280iMo6436d9 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                    C5584e.l lVar9 = C5584e.f18974c;
                    C5647z c5647zM8244a17 = C5641x.m8244a(lVar9, aVar11, c25613qMo31819i, 48);
                    int iHashCode17 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T17 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c17 = C4279h.m6435c(interfaceC4280iMo6436d9, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar9 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5647zM8244a17, cVar9, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar9 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T17, eVar9, c25613qMo31819i);
                    Integer numValueOf9 = Integer.valueOf(iHashCode17);
                    InterfaceC21000g.a.b bVar9 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf9, bVar9);
                    InterfaceC21000g.a.C26255a c26255a9 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a9);
                    InterfaceC21000g.a.d dVar9 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c17, dVar9, c25613qMo31819i);
                    C5515B c5515b9 = C5515B.f18790a;
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    z13 = z12;
                    InterfaceC25604n.a.C26305a c26305a9 = InterfaceC25604n.a.f87992a;
                    if (z13) {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C16016f(0, onDismissRequest);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280i16 = interfaceC4280i4;
                    ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                    InterfaceC4280i interfaceC4280iM8150h9 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                    C5647z c5647zM8244a18 = C5641x.m8244a(lVar9, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode18 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T18 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c18 = C4279h.m6435c(interfaceC4280iM8150h9, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a18, cVar9, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T18, eVar9, c25613qMo31819i);
                    C2533x.m4044f(iHashCode18, c25613qMo31819i, bVar9, c25613qMo31819i, c26255a9);
                    C25528H1.m31692c(interfaceC4280iM6435c18, dVar9, c25613qMo31819i);
                    content.invoke(c5515b9, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(c5515b9.mo8121a(1.0f, true), c25613qMo31819i);
                    String strM6520s9 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                    interfaceC4280i6 = interfaceC4280i16;
                    InterfaceC4280i interfaceC4280iM8194e9 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default9 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c25613qMo31819i.mo31810P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z14) {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C16017g(0, onContinue);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    LargeButtonKt.LargeButton(strM6520s9, interfaceC4280iM8194e9, null, z11, null, buttonLoadingStateFromBool$default9, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(true);
                    interfaceC4280i7 = interfaceC4280i5;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            InterfaceC21222a interfaceC21222a = onDismissRequest;
                            InterfaceC21222a interfaceC21222a2 = onContinue;
                            InterfaceC21238q interfaceC21238q = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar12 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d10 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar10 = C5584e.f18974c;
                C5647z c5647zM8244a19 = C5641x.m8244a(lVar10, aVar12, c25613qMo31819i, 48);
                int iHashCode19 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T19 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c19 = C4279h.m6435c(interfaceC4280iMo6436d10, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar10 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a19, cVar10, c25613qMo31819i);
                InterfaceC21000g.a.e eVar10 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T19, eVar10, c25613qMo31819i);
                Integer numValueOf10 = Integer.valueOf(iHashCode19);
                InterfaceC21000g.a.b bVar10 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf10, bVar10);
                InterfaceC21000g.a.C26255a c26255a10 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a10);
                InterfaceC21000g.a.d dVar10 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c19, dVar10, c25613qMo31819i);
                C5515B c5515b10 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a10 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i17 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h10 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a110 = C5641x.m8244a(lVar10, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode110 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T110 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c110 = C4279h.m6435c(interfaceC4280iM8150h10, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a110, cVar10, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T110, eVar10, c25613qMo31819i);
                C2533x.m4044f(iHashCode110, c25613qMo31819i, bVar10, c25613qMo31819i, c26255a10);
                C25528H1.m31692c(interfaceC4280iM6435c110, dVar10, c25613qMo31819i);
                content.invoke(c5515b10, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b10.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s10 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i17;
                InterfaceC4280i interfaceC4280iM8194e10 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default10 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s10, interfaceC4280iM8194e10, null, z11, null, buttonLoadingStateFromBool$default10, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar13 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d11 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar11 = C5584e.f18974c;
                C5647z c5647zM8244a111 = C5641x.m8244a(lVar11, aVar13, c25613qMo31819i, 48);
                int iHashCode111 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111 = C4279h.m6435c(interfaceC4280iMo6436d11, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar11 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a111, cVar11, c25613qMo31819i);
                InterfaceC21000g.a.e eVar11 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T111, eVar11, c25613qMo31819i);
                Integer numValueOf11 = Integer.valueOf(iHashCode111);
                InterfaceC21000g.a.b bVar11 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf11, bVar11);
                InterfaceC21000g.a.C26255a c26255a11 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a11);
                InterfaceC21000g.a.d dVar11 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c111, dVar11, c25613qMo31819i);
                C5515B c5515b11 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a11 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i18 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h11 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a112 = C5641x.m8244a(lVar11, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode112 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T112 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c112 = C4279h.m6435c(interfaceC4280iM8150h11, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a112, cVar11, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T112, eVar11, c25613qMo31819i);
                C2533x.m4044f(iHashCode112, c25613qMo31819i, bVar11, c25613qMo31819i, c26255a11);
                C25528H1.m31692c(interfaceC4280iM6435c112, dVar11, c25613qMo31819i);
                content.invoke(c5515b11, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b11.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s11 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i18;
                InterfaceC4280i interfaceC4280iM8194e11 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default11 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s11, interfaceC4280iM8194e11, null, z11, null, buttonLoadingStateFromBool$default11, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21222a interfaceC21222a = onDismissRequest;
                        InterfaceC21222a interfaceC21222a2 = onContinue;
                        InterfaceC21238q interfaceC21238q = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i4 = interfaceC4280i2;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(onContinue)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i12 |= i15;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31813c(z10)) {
                i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i16;
        }
        if ((i11 & 32) != 0) {
            if ((i10 & 196608) == 0) {
                if (c25613qMo31819i.mo31813c(z11)) {
                    i17 = 131072;
                } else {
                    i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c25613qMo31819i.mo31797C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar14 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d12 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar12 = C5584e.f18974c;
                C5647z c5647zM8244a113 = C5641x.m8244a(lVar12, aVar14, c25613qMo31819i, 48);
                int iHashCode113 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T113 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c113 = C4279h.m6435c(interfaceC4280iMo6436d12, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar12 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a113, cVar12, c25613qMo31819i);
                InterfaceC21000g.a.e eVar12 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T113, eVar12, c25613qMo31819i);
                Integer numValueOf12 = Integer.valueOf(iHashCode113);
                InterfaceC21000g.a.b bVar12 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf12, bVar12);
                InterfaceC21000g.a.C26255a c26255a12 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a12);
                InterfaceC21000g.a.d dVar12 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c113, dVar12, c25613qMo31819i);
                C5515B c5515b12 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a12 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i19 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h12 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a114 = C5641x.m8244a(lVar12, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode114 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T114 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c114 = C4279h.m6435c(interfaceC4280iM8150h12, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a114, cVar12, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T114, eVar12, c25613qMo31819i);
                C2533x.m4044f(iHashCode114, c25613qMo31819i, bVar12, c25613qMo31819i, c26255a12);
                C25528H1.m31692c(interfaceC4280iM6435c114, dVar12, c25613qMo31819i);
                content.invoke(c5515b12, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b12.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s12 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i19;
                InterfaceC4280i interfaceC4280iM8194e12 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default12 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s12, interfaceC4280iM8194e12, null, z11, null, buttonLoadingStateFromBool$default12, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            } else {
                aVar = InterfaceC4280i.a.f14547a;
                if (i19 != 0) {
                    interfaceC4280i5 = aVar;
                } else {
                    interfaceC4280i5 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    interfaceC4280i4 = aVar;
                }
                C4276e.a aVar15 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iMo6436d13 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
                C5584e.l lVar13 = C5584e.f18974c;
                C5647z c5647zM8244a115 = C5641x.m8244a(lVar13, aVar15, c25613qMo31819i, 48);
                int iHashCode115 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T115 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c115 = C4279h.m6435c(interfaceC4280iMo6436d13, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar13 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a115, cVar13, c25613qMo31819i);
                InterfaceC21000g.a.e eVar13 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T115, eVar13, c25613qMo31819i);
                Integer numValueOf13 = Integer.valueOf(iHashCode115);
                InterfaceC21000g.a.b bVar13 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf13, bVar13);
                InterfaceC21000g.a.C26255a c26255a13 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a13);
                InterfaceC21000g.a.d dVar13 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c115, dVar13, c25613qMo31819i);
                C5515B c5515b13 = C5515B.f18790a;
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                z13 = z12;
                InterfaceC25604n.a.C26305a c26305a13 = InterfaceC25604n.a.f87992a;
                if (z13) {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C16016f(0, onDismissRequest);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280i110 = interfaceC4280i4;
                ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
                InterfaceC4280i interfaceC4280iM8150h13 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
                C5647z c5647zM8244a116 = C5641x.m8244a(lVar13, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode116 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T116 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c116 = C4279h.m6435c(interfaceC4280iM8150h13, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a116, cVar13, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T116, eVar13, c25613qMo31819i);
                C2533x.m4044f(iHashCode116, c25613qMo31819i, bVar13, c25613qMo31819i, c26255a13);
                C25528H1.m31692c(interfaceC4280iM6435c116, dVar13, c25613qMo31819i);
                content.invoke(c5515b13, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(c5515b13.mo8121a(1.0f, true), c25613qMo31819i);
                String strM6520s13 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
                interfaceC4280i6 = interfaceC4280i110;
                InterfaceC4280i interfaceC4280iM8194e13 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default13 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c25613qMo31819i.mo31810P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z14) {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C16017g(0, onContinue);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                LargeButtonKt.LargeButton(strM6520s13, interfaceC4280iM8194e13, null, z11, null, buttonLoadingStateFromBool$default13, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
                c25613qMo31819i.m31917Y(true);
                interfaceC4280i7 = interfaceC4280i5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21222a interfaceC21222a = onDismissRequest;
                        InterfaceC21222a interfaceC21222a2 = onContinue;
                        InterfaceC21238q interfaceC21238q = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c25613qMo31819i.mo31797C(content)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i12 |= i18;
        }
        if ((599187 & i12) == 599186) {
            aVar = InterfaceC4280i.a.f14547a;
            if (i19 != 0) {
                interfaceC4280i5 = aVar;
            } else {
                interfaceC4280i5 = interfaceC4280i3;
            }
            if (i13 != 0) {
                interfaceC4280i4 = aVar;
            }
            C4276e.a aVar16 = InterfaceC4274c.a.f14533n;
            InterfaceC4280i interfaceC4280iMo6436d14 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
            C5584e.l lVar14 = C5584e.f18974c;
            C5647z c5647zM8244a117 = C5641x.m8244a(lVar14, aVar16, c25613qMo31819i, 48);
            int iHashCode117 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T117 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c117 = C4279h.m6435c(interfaceC4280iMo6436d14, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar14 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a117, cVar14, c25613qMo31819i);
            InterfaceC21000g.a.e eVar14 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T117, eVar14, c25613qMo31819i);
            Integer numValueOf14 = Integer.valueOf(iHashCode117);
            InterfaceC21000g.a.b bVar14 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf14, bVar14);
            InterfaceC21000g.a.C26255a c26255a14 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a14);
            InterfaceC21000g.a.d dVar14 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c117, dVar14, c25613qMo31819i);
            C5515B c5515b14 = C5515B.f18790a;
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            z13 = z12;
            InterfaceC25604n.a.C26305a c26305a14 = InterfaceC25604n.a.f87992a;
            if (z13) {
                objMo31795A = new C16016f(0, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16016f(0, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i111 = interfaceC4280i4;
            ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
            InterfaceC4280i interfaceC4280iM8150h14 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
            C5647z c5647zM8244a118 = C5641x.m8244a(lVar14, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode118 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T118 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c118 = C4279h.m6435c(interfaceC4280iM8150h14, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a118, cVar14, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T118, eVar14, c25613qMo31819i);
            C2533x.m4044f(iHashCode118, c25613qMo31819i, bVar14, c25613qMo31819i, c26255a14);
            C25528H1.m31692c(interfaceC4280iM6435c118, dVar14, c25613qMo31819i);
            content.invoke(c5515b14, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(c5515b14.mo8121a(1.0f, true), c25613qMo31819i);
            String strM6520s14 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
            interfaceC4280i6 = interfaceC4280i111;
            InterfaceC4280i interfaceC4280iM8194e14 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
            ButtonLoadingState buttonLoadingStateFromBool$default14 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A2 = new C16017g(0, onContinue);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16017g(0, onContinue);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            LargeButtonKt.LargeButton(strM6520s14, interfaceC4280iM8194e14, null, z11, null, buttonLoadingStateFromBool$default14, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
            c25613qMo31819i = c25613qMo31819i;
            C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i7 = interfaceC4280i5;
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            if (i19 != 0) {
                interfaceC4280i5 = aVar;
            } else {
                interfaceC4280i5 = interfaceC4280i3;
            }
            if (i13 != 0) {
                interfaceC4280i4 = aVar;
            }
            C4276e.a aVar17 = InterfaceC4274c.a.f14533n;
            InterfaceC4280i interfaceC4280iMo6436d15 = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32809getSystemBackgroundSecondary0d7_KjU(), C6981a0.f23513a).mo6436d1(interfaceC4280i5);
            C5584e.l lVar15 = C5584e.f18974c;
            C5647z c5647zM8244a119 = C5641x.m8244a(lVar15, aVar17, c25613qMo31819i, 48);
            int iHashCode119 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T119 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c119 = C4279h.m6435c(interfaceC4280iMo6436d15, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar15 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a119, cVar15, c25613qMo31819i);
            InterfaceC21000g.a.e eVar15 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T119, eVar15, c25613qMo31819i);
            Integer numValueOf15 = Integer.valueOf(iHashCode119);
            InterfaceC21000g.a.b bVar15 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf15, bVar15);
            InterfaceC21000g.a.C26255a c26255a15 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a15);
            InterfaceC21000g.a.d dVar15 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c119, dVar15, c25613qMo31819i);
            C5515B c5515b15 = C5515B.f18790a;
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            z13 = z12;
            InterfaceC25604n.a.C26305a c26305a15 = InterfaceC25604n.a.f87992a;
            if (z13) {
                objMo31795A = new C16016f(0, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16016f(0, onDismissRequest);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280i112 = interfaceC4280i4;
            ModalTopBarKt.m32731ModalTopBar3JVO9M(0L, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0, 1);
            InterfaceC4280i interfaceC4280iM8150h15 = C5550O0.m8150h(aVar, 20, 0.0f, 2);
            C5647z c5647zM8244a1110 = C5641x.m8244a(lVar15, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode1110 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T1110 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c1110 = C4279h.m6435c(interfaceC4280iM8150h15, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a1110, cVar15, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T1110, eVar15, c25613qMo31819i);
            C2533x.m4044f(iHashCode1110, c25613qMo31819i, bVar15, c25613qMo31819i, c26255a15);
            C25528H1.m31692c(interfaceC4280iM6435c1110, dVar15, c25613qMo31819i);
            content.invoke(c5515b15, c25613qMo31819i, Integer.valueOf(6 | ((i12 >> 15) & 112)));
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(c5515b15.mo8121a(1.0f, true), c25613qMo31819i);
            String strM6520s15 = C4303q.m6520s(c25613qMo31819i, C15686R.string.continue_button_text);
            interfaceC4280i6 = interfaceC4280i112;
            InterfaceC4280i interfaceC4280iM8194e15 = C5589f1.m8194e(interfaceC4280i6, 1.0f);
            ButtonLoadingState buttonLoadingStateFromBool$default15 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
            c25613qMo31819i.mo31810P(5004770);
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z14) {
                objMo31795A2 = new C16017g(0, onContinue);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C16017g(0, onContinue);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            LargeButtonKt.LargeButton(strM6520s15, interfaceC4280iM8194e15, null, z11, null, buttonLoadingStateFromBool$default15, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, (i12 >> 6) & 7168, 20);
            c25613qMo31819i = c25613qMo31819i;
            C0953M.m1662c(C5589f1.m8195f(aVar, 25), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i7 = interfaceC4280i5;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a = onDismissRequest;
                    InterfaceC21222a interfaceC21222a2 = onContinue;
                    InterfaceC21238q interfaceC21238q = content;
                    int i20 = i10;
                    int i21 = i11;
                    return SMSScaffoldKt.SMSScaffold$lambda$6(interfaceC21222a, interfaceC4280i7, interfaceC4280i6, interfaceC21222a2, z10, z11, interfaceC21238q, i20, i21, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$5$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$5$lambda$4$lambda$3(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$6(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, InterfaceC21222a interfaceC21222a2, boolean z10, boolean z11, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        SMSScaffold(interfaceC21222a, interfaceC4280i, interfaceC4280i2, interfaceC21222a2, z10, z11, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
