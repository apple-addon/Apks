package com.apple.mediaservices.amsuikit.pageview.controls;

import E1.M;
import J3.C1366x;
import K.C1565w;
import S.A;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import V0.a0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import com.apple.mediaservices.amsuikit.ui.components.ModalTopBarKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\r\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "LO0/i;", "modifier", "continueButtonModifier", "onContinue", "", "isLoading", "continueEnabled", "Lkotlin/Function1;", "LS/A;", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "SMSScaffold", "(Loi/a;LO0/i;LO0/i;Loi/a;ZZLoi/q;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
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
    public static final void SMSScaffold(final p308oi.a<Unit> onDismissRequest, O0.i iVar, O0.i iVar2, final p308oi.a<Unit> onContinue, final boolean z10, final boolean z11, final q<? super A, ? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar3;
        int i13;
        O0.i iVar4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        O0.i.a aVar;
        O0.i iVar5;
        E.a aVar2;
        boolean z12;
        Object objA;
        boolean z13;
        final O0.i iVar6;
        boolean z14;
        Object objA2;
        final O0.i iVar7;
        S0 s0A0;
        l.g(onDismissRequest, "onDismissRequest");
        l.g(onContinue, "onContinue");
        l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-1786391796);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                iVar3 = iVar;
                i12 |= c6994qI.O(iVar3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    iVar4 = iVar2;
                    if (c6994qI.O(iVar4)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if (c6994qI.C(onContinue)) {
                        i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i15 = 1024;
                    }
                    i12 |= i15;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (c6994qI.c(z10)) {
                        i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i16;
                }
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        if (c6994qI.c(z11)) {
                            i17 = 131072;
                        } else {
                            i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (c6994qI.C(content)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                    if ((599187 & i12) == 599186 || !c6994qI.j()) {
                        aVar = O0.i.a.f14365a;
                        if (i19 != 0) {
                            iVar5 = aVar;
                        } else {
                            iVar5 = iVar3;
                        }
                        if (i13 != 0) {
                            iVar4 = aVar;
                        }
                        O0.e.a aVar3 = O0.c.a.f14351n;
                        O0.i iVarD1 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                        C2057e.l lVar = C2057e.f18733c;
                        C2103z c2103zA = C2099x.a(lVar, aVar3, c6994qI, 48);
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        J0 j0T = c6994qI.T();
                        O0.i iVarC = O0.h.c(iVarD1, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        aVar2 = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar2);
                        } else {
                            c6994qI.r();
                        }
                        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                        H1.c(c2103zA, cVar, c6994qI);
                        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
                        H1.c(j0T, eVar, c6994qI);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                        H1.a(c6994qI, numValueOf, bVar);
                        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                        H1.b(c6994qI, c0784a);
                        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                        H1.c(iVarC, dVar, c6994qI);
                        B b10 = B.f18549a;
                        c6994qI.P(5004770);
                        if ((i12 & 14) == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objA = c6994qI.A();
                        z13 = z12;
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        if (z13 || objA == c0912a) {
                            objA = new f(0, onDismissRequest);
                            c6994qI.t(objA);
                        }
                        c6994qI.Y(false);
                        O0.i iVar8 = iVar4;
                        ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                        O0.i iVarH = O0.h(aVar, 20, 0.0f, 2);
                        C2103z c2103zA2 = C2099x.a(lVar, O0.c.a.f14350m, c6994qI, 0);
                        int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                        J0 j0T2 = c6994qI.T();
                        O0.i iVarC2 = O0.h.c(iVarH, c6994qI);
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar2);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(c2103zA2, cVar, c6994qI);
                        H1.c(j0T2, eVar, c6994qI);
                        C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                        H1.c(iVarC2, dVar, c6994qI);
                        content.invoke(b10, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                        c6994qI.Y(true);
                        M.c(b10.a(1.0f, true), c6994qI);
                        String strS = O1.q.s(c6994qI, R.string.continue_button_text);
                        iVar6 = iVar8;
                        O0.i iVarE = C2062f1.e(iVar6, 1.0f);
                        ButtonLoadingState buttonLoadingStateFromBool$default = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                        c6994qI.P(5004770);
                        if ((i12 & 7168) == 2048) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objA2 = c6994qI.A();
                        if (z14 || objA2 == c0912a) {
                            objA2 = new g(0, onContinue);
                            c6994qI.t(objA2);
                        }
                        c6994qI.Y(false);
                        LargeButtonKt.LargeButton(strS, iVarE, null, z11, null, buttonLoadingStateFromBool$default, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                        c6994qI = c6994qI;
                        M.c(C2062f1.f(aVar, 25), c6994qI);
                        c6994qI.Y(true);
                        iVar7 = iVar5;
                    } else {
                        c6994qI.I();
                        iVar7 = iVar3;
                        iVar6 = iVar4;
                    }
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                p308oi.a aVar4 = onDismissRequest;
                                p308oi.a aVar5 = onContinue;
                                q qVar = content;
                                int i20 = i10;
                                int i21 = i11;
                                return SMSScaffoldKt.SMSScaffold$lambda$6(aVar4, iVar7, iVar6, aVar5, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                            }
                        };
                    }
                }
                i12 |= 196608;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar4 = O0.c.a.f14351n;
                    O0.i iVarD2 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar2 = C2057e.f18733c;
                    C2103z c2103zA3 = C2099x.a(lVar2, aVar4, c6994qI, 48);
                    int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T3 = c6994qI.T();
                    O0.i iVarC3 = O0.h.c(iVarD2, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA3, cVar2, c6994qI);
                    InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T3, eVar2, c6994qI);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf2, bVar2);
                    InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a2);
                    InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC3, dVar2, c6994qI);
                    B b11 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar9 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH2 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA4 = C2099x.a(lVar2, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T4 = c6994qI.T();
                    O0.i iVarC4 = O0.h.c(iVarH2, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA4, cVar2, c6994qI);
                    H1.c(j0T4, eVar2, c6994qI);
                    C1366x.f(iHashCode4, c6994qI, bVar2, c6994qI, c0784a2);
                    H1.c(iVarC4, dVar2, c6994qI);
                    content.invoke(b11, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b11.a(1.0f, true), c6994qI);
                    String strS2 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar9;
                    O0.i iVarE2 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default2 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS2, iVarE2, null, z11, null, buttonLoadingStateFromBool$default2, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar5 = O0.c.a.f14351n;
                    O0.i iVarD3 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar3 = C2057e.f18733c;
                    C2103z c2103zA5 = C2099x.a(lVar3, aVar5, c6994qI, 48);
                    int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T5 = c6994qI.T();
                    O0.i iVarC5 = O0.h.c(iVarD3, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar3 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA5, cVar3, c6994qI);
                    InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T5, eVar3, c6994qI);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    InterfaceC5563g.a.b bVar3 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf3, bVar3);
                    InterfaceC5563g.a.C0784a c0784a3 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a3);
                    InterfaceC5563g.a.d dVar3 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC5, dVar3, c6994qI);
                    B b12 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar10 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH3 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA6 = C2099x.a(lVar3, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode6 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T6 = c6994qI.T();
                    O0.i iVarC6 = O0.h.c(iVarH3, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA6, cVar3, c6994qI);
                    H1.c(j0T6, eVar3, c6994qI);
                    C1366x.f(iHashCode6, c6994qI, bVar3, c6994qI, c0784a3);
                    H1.c(iVarC6, dVar3, c6994qI);
                    content.invoke(b12, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b12.a(1.0f, true), c6994qI);
                    String strS3 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar10;
                    O0.i iVarE3 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default3 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS3, iVarE3, null, z11, null, buttonLoadingStateFromBool$default3, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            p308oi.a aVar6 = onDismissRequest;
                            p308oi.a aVar7 = onContinue;
                            q qVar = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(aVar6, iVar7, iVar6, aVar7, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= BR.showDescription;
            iVar4 = iVar2;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(onContinue)) {
                    i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c6994qI.c(z10)) {
                    i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    if (c6994qI.c(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar6 = O0.c.a.f14351n;
                    O0.i iVarD4 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar4 = C2057e.f18733c;
                    C2103z c2103zA7 = C2099x.a(lVar4, aVar6, c6994qI, 48);
                    int iHashCode7 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T7 = c6994qI.T();
                    O0.i iVarC7 = O0.h.c(iVarD4, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar4 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA7, cVar4, c6994qI);
                    InterfaceC5563g.a.e eVar4 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T7, eVar4, c6994qI);
                    Integer numValueOf4 = Integer.valueOf(iHashCode7);
                    InterfaceC5563g.a.b bVar4 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf4, bVar4);
                    InterfaceC5563g.a.C0784a c0784a4 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a4);
                    InterfaceC5563g.a.d dVar4 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC7, dVar4, c6994qI);
                    B b13 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a4 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar11 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH4 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA8 = C2099x.a(lVar4, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode8 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T8 = c6994qI.T();
                    O0.i iVarC8 = O0.h.c(iVarH4, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA8, cVar4, c6994qI);
                    H1.c(j0T8, eVar4, c6994qI);
                    C1366x.f(iHashCode8, c6994qI, bVar4, c6994qI, c0784a4);
                    H1.c(iVarC8, dVar4, c6994qI);
                    content.invoke(b13, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b13.a(1.0f, true), c6994qI);
                    String strS4 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar11;
                    O0.i iVarE4 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default4 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS4, iVarE4, null, z11, null, buttonLoadingStateFromBool$default4, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar7 = O0.c.a.f14351n;
                    O0.i iVarD5 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar5 = C2057e.f18733c;
                    C2103z c2103zA9 = C2099x.a(lVar5, aVar7, c6994qI, 48);
                    int iHashCode9 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T9 = c6994qI.T();
                    O0.i iVarC9 = O0.h.c(iVarD5, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar5 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA9, cVar5, c6994qI);
                    InterfaceC5563g.a.e eVar5 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T9, eVar5, c6994qI);
                    Integer numValueOf5 = Integer.valueOf(iHashCode9);
                    InterfaceC5563g.a.b bVar5 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf5, bVar5);
                    InterfaceC5563g.a.C0784a c0784a5 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a5);
                    InterfaceC5563g.a.d dVar5 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC9, dVar5, c6994qI);
                    B b14 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a5 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar12 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH5 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA10 = C2099x.a(lVar5, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode10 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T10 = c6994qI.T();
                    O0.i iVarC10 = O0.h.c(iVarH5, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA10, cVar5, c6994qI);
                    H1.c(j0T10, eVar5, c6994qI);
                    C1366x.f(iHashCode10, c6994qI, bVar5, c6994qI, c0784a5);
                    H1.c(iVarC10, dVar5, c6994qI);
                    content.invoke(b14, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b14.a(1.0f, true), c6994qI);
                    String strS5 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar12;
                    O0.i iVarE5 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default5 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS5, iVarE5, null, z11, null, buttonLoadingStateFromBool$default5, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            p308oi.a aVar8 = onDismissRequest;
                            p308oi.a aVar9 = onContinue;
                            q qVar = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(aVar8, iVar7, iVar6, aVar9, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar8 = O0.c.a.f14351n;
                O0.i iVarD6 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar6 = C2057e.f18733c;
                C2103z c2103zA11 = C2099x.a(lVar6, aVar8, c6994qI, 48);
                int iHashCode11 = Long.hashCode(c6994qI.f86140T);
                J0 j0T11 = c6994qI.T();
                O0.i iVarC11 = O0.h.c(iVarD6, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar6 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA11, cVar6, c6994qI);
                InterfaceC5563g.a.e eVar6 = InterfaceC5563g.a.f66770e;
                H1.c(j0T11, eVar6, c6994qI);
                Integer numValueOf6 = Integer.valueOf(iHashCode11);
                InterfaceC5563g.a.b bVar6 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf6, bVar6);
                InterfaceC5563g.a.C0784a c0784a6 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a6);
                InterfaceC5563g.a.d dVar6 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC11, dVar6, c6994qI);
                B b15 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a6 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar13 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH6 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA12 = C2099x.a(lVar6, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode12 = Long.hashCode(c6994qI.f86140T);
                J0 j0T12 = c6994qI.T();
                O0.i iVarC12 = O0.h.c(iVarH6, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA12, cVar6, c6994qI);
                H1.c(j0T12, eVar6, c6994qI);
                C1366x.f(iHashCode12, c6994qI, bVar6, c6994qI, c0784a6);
                H1.c(iVarC12, dVar6, c6994qI);
                content.invoke(b15, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b15.a(1.0f, true), c6994qI);
                String strS6 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar13;
                O0.i iVarE6 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default6 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS6, iVarE6, null, z11, null, buttonLoadingStateFromBool$default6, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            } else {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar9 = O0.c.a.f14351n;
                O0.i iVarD7 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar7 = C2057e.f18733c;
                C2103z c2103zA13 = C2099x.a(lVar7, aVar9, c6994qI, 48);
                int iHashCode13 = Long.hashCode(c6994qI.f86140T);
                J0 j0T13 = c6994qI.T();
                O0.i iVarC13 = O0.h.c(iVarD7, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar7 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA13, cVar7, c6994qI);
                InterfaceC5563g.a.e eVar7 = InterfaceC5563g.a.f66770e;
                H1.c(j0T13, eVar7, c6994qI);
                Integer numValueOf7 = Integer.valueOf(iHashCode13);
                InterfaceC5563g.a.b bVar7 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf7, bVar7);
                InterfaceC5563g.a.C0784a c0784a7 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a7);
                InterfaceC5563g.a.d dVar7 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC13, dVar7, c6994qI);
                B b16 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a7 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar14 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH7 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA14 = C2099x.a(lVar7, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode14 = Long.hashCode(c6994qI.f86140T);
                J0 j0T14 = c6994qI.T();
                O0.i iVarC14 = O0.h.c(iVarH7, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA14, cVar7, c6994qI);
                H1.c(j0T14, eVar7, c6994qI);
                C1366x.f(iHashCode14, c6994qI, bVar7, c6994qI, c0784a7);
                H1.c(iVarC14, dVar7, c6994qI);
                content.invoke(b16, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b16.a(1.0f, true), c6994qI);
                String strS7 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar14;
                O0.i iVarE7 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default7 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS7, iVarE7, null, z11, null, buttonLoadingStateFromBool$default7, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        p308oi.a aVar10 = onDismissRequest;
                        p308oi.a aVar11 = onContinue;
                        q qVar = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(aVar10, iVar7, iVar6, aVar11, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        iVar3 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar4 = iVar2;
                if (c6994qI.O(iVar4)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(onContinue)) {
                    i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c6994qI.c(z10)) {
                    i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i16;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    if (c6994qI.c(z11)) {
                        i17 = 131072;
                    } else {
                        i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i17;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (c6994qI.C(content)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((599187 & i12) == 599186) {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar10 = O0.c.a.f14351n;
                    O0.i iVarD8 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar8 = C2057e.f18733c;
                    C2103z c2103zA15 = C2099x.a(lVar8, aVar10, c6994qI, 48);
                    int iHashCode15 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T15 = c6994qI.T();
                    O0.i iVarC15 = O0.h.c(iVarD8, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar8 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA15, cVar8, c6994qI);
                    InterfaceC5563g.a.e eVar8 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T15, eVar8, c6994qI);
                    Integer numValueOf8 = Integer.valueOf(iHashCode15);
                    InterfaceC5563g.a.b bVar8 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf8, bVar8);
                    InterfaceC5563g.a.C0784a c0784a8 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a8);
                    InterfaceC5563g.a.d dVar8 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC15, dVar8, c6994qI);
                    B b17 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a8 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar15 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH8 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA16 = C2099x.a(lVar8, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode16 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T16 = c6994qI.T();
                    O0.i iVarC16 = O0.h.c(iVarH8, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA16, cVar8, c6994qI);
                    H1.c(j0T16, eVar8, c6994qI);
                    C1366x.f(iHashCode16, c6994qI, bVar8, c6994qI, c0784a8);
                    H1.c(iVarC16, dVar8, c6994qI);
                    content.invoke(b17, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b17.a(1.0f, true), c6994qI);
                    String strS8 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar15;
                    O0.i iVarE8 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default8 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS8, iVarE8, null, z11, null, buttonLoadingStateFromBool$default8, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                } else {
                    aVar = O0.i.a.f14365a;
                    if (i19 != 0) {
                        iVar5 = aVar;
                    } else {
                        iVar5 = iVar3;
                    }
                    if (i13 != 0) {
                        iVar4 = aVar;
                    }
                    O0.e.a aVar11 = O0.c.a.f14351n;
                    O0.i iVarD9 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                    C2057e.l lVar9 = C2057e.f18733c;
                    C2103z c2103zA17 = C2099x.a(lVar9, aVar11, c6994qI, 48);
                    int iHashCode17 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T17 = c6994qI.T();
                    O0.i iVarC17 = O0.h.c(iVarD9, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    InterfaceC5563g.a.c cVar9 = InterfaceC5563g.a.f66771f;
                    H1.c(c2103zA17, cVar9, c6994qI);
                    InterfaceC5563g.a.e eVar9 = InterfaceC5563g.a.f66770e;
                    H1.c(j0T17, eVar9, c6994qI);
                    Integer numValueOf9 = Integer.valueOf(iHashCode17);
                    InterfaceC5563g.a.b bVar9 = InterfaceC5563g.a.f66772g;
                    H1.a(c6994qI, numValueOf9, bVar9);
                    InterfaceC5563g.a.C0784a c0784a9 = InterfaceC5563g.a.f66773h;
                    H1.b(c6994qI, c0784a9);
                    InterfaceC5563g.a.d dVar9 = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC17, dVar9, c6994qI);
                    B b18 = B.f18549a;
                    c6994qI.P(5004770);
                    if ((i12 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    z13 = z12;
                    InterfaceC6988n.a.C0912a c0912a9 = InterfaceC6988n.a.f86081a;
                    if (z13) {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    } else {
                        objA = new f(0, onDismissRequest);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    O0.i iVar16 = iVar4;
                    ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                    O0.i iVarH9 = O0.h(aVar, 20, 0.0f, 2);
                    C2103z c2103zA18 = C2099x.a(lVar9, O0.c.a.f14350m, c6994qI, 0);
                    int iHashCode18 = Long.hashCode(c6994qI.f86140T);
                    J0 j0T18 = c6994qI.T();
                    O0.i iVarC18 = O0.h.c(iVarH9, c6994qI);
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2103zA18, cVar9, c6994qI);
                    H1.c(j0T18, eVar9, c6994qI);
                    C1366x.f(iHashCode18, c6994qI, bVar9, c6994qI, c0784a9);
                    H1.c(iVarC18, dVar9, c6994qI);
                    content.invoke(b18, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                    c6994qI.Y(true);
                    M.c(b18.a(1.0f, true), c6994qI);
                    String strS9 = O1.q.s(c6994qI, R.string.continue_button_text);
                    iVar6 = iVar16;
                    O0.i iVarE9 = C2062f1.e(iVar6, 1.0f);
                    ButtonLoadingState buttonLoadingStateFromBool$default9 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                    c6994qI.P(5004770);
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objA2 = c6994qI.A();
                    if (z14) {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new g(0, onContinue);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    LargeButtonKt.LargeButton(strS9, iVarE9, null, z11, null, buttonLoadingStateFromBool$default9, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar, 25), c6994qI);
                    c6994qI.Y(true);
                    iVar7 = iVar5;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            p308oi.a aVar12 = onDismissRequest;
                            p308oi.a aVar13 = onContinue;
                            q qVar = content;
                            int i20 = i10;
                            int i21 = i11;
                            return SMSScaffoldKt.SMSScaffold$lambda$6(aVar12, iVar7, iVar6, aVar13, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                }
            }
            i12 |= 196608;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar12 = O0.c.a.f14351n;
                O0.i iVarD10 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar10 = C2057e.f18733c;
                C2103z c2103zA19 = C2099x.a(lVar10, aVar12, c6994qI, 48);
                int iHashCode19 = Long.hashCode(c6994qI.f86140T);
                J0 j0T19 = c6994qI.T();
                O0.i iVarC19 = O0.h.c(iVarD10, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar10 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA19, cVar10, c6994qI);
                InterfaceC5563g.a.e eVar10 = InterfaceC5563g.a.f66770e;
                H1.c(j0T19, eVar10, c6994qI);
                Integer numValueOf10 = Integer.valueOf(iHashCode19);
                InterfaceC5563g.a.b bVar10 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf10, bVar10);
                InterfaceC5563g.a.C0784a c0784a10 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a10);
                InterfaceC5563g.a.d dVar10 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC19, dVar10, c6994qI);
                B b19 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a10 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar17 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH10 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA110 = C2099x.a(lVar10, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode110 = Long.hashCode(c6994qI.f86140T);
                J0 j0T110 = c6994qI.T();
                O0.i iVarC110 = O0.h.c(iVarH10, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA110, cVar10, c6994qI);
                H1.c(j0T110, eVar10, c6994qI);
                C1366x.f(iHashCode110, c6994qI, bVar10, c6994qI, c0784a10);
                H1.c(iVarC110, dVar10, c6994qI);
                content.invoke(b19, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b19.a(1.0f, true), c6994qI);
                String strS10 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar17;
                O0.i iVarE10 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default10 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS10, iVarE10, null, z11, null, buttonLoadingStateFromBool$default10, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            } else {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar13 = O0.c.a.f14351n;
                O0.i iVarD11 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar11 = C2057e.f18733c;
                C2103z c2103zA111 = C2099x.a(lVar11, aVar13, c6994qI, 48);
                int iHashCode111 = Long.hashCode(c6994qI.f86140T);
                J0 j0T111 = c6994qI.T();
                O0.i iVarC111 = O0.h.c(iVarD11, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar11 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA111, cVar11, c6994qI);
                InterfaceC5563g.a.e eVar11 = InterfaceC5563g.a.f66770e;
                H1.c(j0T111, eVar11, c6994qI);
                Integer numValueOf11 = Integer.valueOf(iHashCode111);
                InterfaceC5563g.a.b bVar11 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf11, bVar11);
                InterfaceC5563g.a.C0784a c0784a11 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a11);
                InterfaceC5563g.a.d dVar11 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC111, dVar11, c6994qI);
                B b110 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a11 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar18 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH11 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA112 = C2099x.a(lVar11, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode112 = Long.hashCode(c6994qI.f86140T);
                J0 j0T112 = c6994qI.T();
                O0.i iVarC112 = O0.h.c(iVarH11, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA112, cVar11, c6994qI);
                H1.c(j0T112, eVar11, c6994qI);
                C1366x.f(iHashCode112, c6994qI, bVar11, c6994qI, c0784a11);
                H1.c(iVarC112, dVar11, c6994qI);
                content.invoke(b110, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b110.a(1.0f, true), c6994qI);
                String strS11 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar18;
                O0.i iVarE11 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default11 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS11, iVarE11, null, z11, null, buttonLoadingStateFromBool$default11, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        p308oi.a aVar14 = onDismissRequest;
                        p308oi.a aVar15 = onContinue;
                        q qVar = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(aVar14, iVar7, iVar6, aVar15, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar4 = iVar2;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c6994qI.C(onContinue)) {
                i15 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i12 |= i15;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (c6994qI.c(z10)) {
                i16 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i16;
        }
        if ((i11 & 32) != 0) {
            if ((i10 & 196608) == 0) {
                if (c6994qI.c(z11)) {
                    i17 = 131072;
                } else {
                    i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i17;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (c6994qI.C(content)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((599187 & i12) == 599186) {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar14 = O0.c.a.f14351n;
                O0.i iVarD12 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar12 = C2057e.f18733c;
                C2103z c2103zA113 = C2099x.a(lVar12, aVar14, c6994qI, 48);
                int iHashCode113 = Long.hashCode(c6994qI.f86140T);
                J0 j0T113 = c6994qI.T();
                O0.i iVarC113 = O0.h.c(iVarD12, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar12 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA113, cVar12, c6994qI);
                InterfaceC5563g.a.e eVar12 = InterfaceC5563g.a.f66770e;
                H1.c(j0T113, eVar12, c6994qI);
                Integer numValueOf12 = Integer.valueOf(iHashCode113);
                InterfaceC5563g.a.b bVar12 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf12, bVar12);
                InterfaceC5563g.a.C0784a c0784a12 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a12);
                InterfaceC5563g.a.d dVar12 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC113, dVar12, c6994qI);
                B b111 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a12 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar19 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH12 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA114 = C2099x.a(lVar12, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode114 = Long.hashCode(c6994qI.f86140T);
                J0 j0T114 = c6994qI.T();
                O0.i iVarC114 = O0.h.c(iVarH12, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA114, cVar12, c6994qI);
                H1.c(j0T114, eVar12, c6994qI);
                C1366x.f(iHashCode114, c6994qI, bVar12, c6994qI, c0784a12);
                H1.c(iVarC114, dVar12, c6994qI);
                content.invoke(b111, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b111.a(1.0f, true), c6994qI);
                String strS12 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar19;
                O0.i iVarE12 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default12 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS12, iVarE12, null, z11, null, buttonLoadingStateFromBool$default12, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            } else {
                aVar = O0.i.a.f14365a;
                if (i19 != 0) {
                    iVar5 = aVar;
                } else {
                    iVar5 = iVar3;
                }
                if (i13 != 0) {
                    iVar4 = aVar;
                }
                O0.e.a aVar15 = O0.c.a.f14351n;
                O0.i iVarD13 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
                C2057e.l lVar13 = C2057e.f18733c;
                C2103z c2103zA115 = C2099x.a(lVar13, aVar15, c6994qI, 48);
                int iHashCode115 = Long.hashCode(c6994qI.f86140T);
                J0 j0T115 = c6994qI.T();
                O0.i iVarC115 = O0.h.c(iVarD13, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                InterfaceC5563g.a.c cVar13 = InterfaceC5563g.a.f66771f;
                H1.c(c2103zA115, cVar13, c6994qI);
                InterfaceC5563g.a.e eVar13 = InterfaceC5563g.a.f66770e;
                H1.c(j0T115, eVar13, c6994qI);
                Integer numValueOf13 = Integer.valueOf(iHashCode115);
                InterfaceC5563g.a.b bVar13 = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf13, bVar13);
                InterfaceC5563g.a.C0784a c0784a13 = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a13);
                InterfaceC5563g.a.d dVar13 = InterfaceC5563g.a.f66769d;
                H1.c(iVarC115, dVar13, c6994qI);
                B b112 = B.f18549a;
                c6994qI.P(5004770);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                z13 = z12;
                InterfaceC6988n.a.C0912a c0912a13 = InterfaceC6988n.a.f86081a;
                if (z13) {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                } else {
                    objA = new f(0, onDismissRequest);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVar110 = iVar4;
                ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
                O0.i iVarH13 = O0.h(aVar, 20, 0.0f, 2);
                C2103z c2103zA116 = C2099x.a(lVar13, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode116 = Long.hashCode(c6994qI.f86140T);
                J0 j0T116 = c6994qI.T();
                O0.i iVarC116 = O0.h.c(iVarH13, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA116, cVar13, c6994qI);
                H1.c(j0T116, eVar13, c6994qI);
                C1366x.f(iHashCode116, c6994qI, bVar13, c6994qI, c0784a13);
                H1.c(iVarC116, dVar13, c6994qI);
                content.invoke(b112, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
                c6994qI.Y(true);
                M.c(b112.a(1.0f, true), c6994qI);
                String strS13 = O1.q.s(c6994qI, R.string.continue_button_text);
                iVar6 = iVar110;
                O0.i iVarE13 = C2062f1.e(iVar6, 1.0f);
                ButtonLoadingState buttonLoadingStateFromBool$default13 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
                c6994qI.P(5004770);
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14) {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new g(0, onContinue);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                LargeButtonKt.LargeButton(strS13, iVarE13, null, z11, null, buttonLoadingStateFromBool$default13, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar, 25), c6994qI);
                c6994qI.Y(true);
                iVar7 = iVar5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        p308oi.a aVar16 = onDismissRequest;
                        p308oi.a aVar17 = onContinue;
                        q qVar = content;
                        int i20 = i10;
                        int i21 = i11;
                        return SMSScaffoldKt.SMSScaffold$lambda$6(aVar16, iVar7, iVar6, aVar17, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 196608;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (c6994qI.C(content)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i12 |= i18;
        }
        if ((599187 & i12) == 599186) {
            aVar = O0.i.a.f14365a;
            if (i19 != 0) {
                iVar5 = aVar;
            } else {
                iVar5 = iVar3;
            }
            if (i13 != 0) {
                iVar4 = aVar;
            }
            O0.e.a aVar16 = O0.c.a.f14351n;
            O0.i iVarD14 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
            C2057e.l lVar14 = C2057e.f18733c;
            C2103z c2103zA117 = C2099x.a(lVar14, aVar16, c6994qI, 48);
            int iHashCode117 = Long.hashCode(c6994qI.f86140T);
            J0 j0T117 = c6994qI.T();
            O0.i iVarC117 = O0.h.c(iVarD14, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar14 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA117, cVar14, c6994qI);
            InterfaceC5563g.a.e eVar14 = InterfaceC5563g.a.f66770e;
            H1.c(j0T117, eVar14, c6994qI);
            Integer numValueOf14 = Integer.valueOf(iHashCode117);
            InterfaceC5563g.a.b bVar14 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf14, bVar14);
            InterfaceC5563g.a.C0784a c0784a14 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a14);
            InterfaceC5563g.a.d dVar14 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC117, dVar14, c6994qI);
            B b113 = B.f18549a;
            c6994qI.P(5004770);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objA = c6994qI.A();
            z13 = z12;
            InterfaceC6988n.a.C0912a c0912a14 = InterfaceC6988n.a.f86081a;
            if (z13) {
                objA = new f(0, onDismissRequest);
                c6994qI.t(objA);
            } else {
                objA = new f(0, onDismissRequest);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVar111 = iVar4;
            ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
            O0.i iVarH14 = O0.h(aVar, 20, 0.0f, 2);
            C2103z c2103zA118 = C2099x.a(lVar14, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode118 = Long.hashCode(c6994qI.f86140T);
            J0 j0T118 = c6994qI.T();
            O0.i iVarC118 = O0.h.c(iVarH14, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA118, cVar14, c6994qI);
            H1.c(j0T118, eVar14, c6994qI);
            C1366x.f(iHashCode118, c6994qI, bVar14, c6994qI, c0784a14);
            H1.c(iVarC118, dVar14, c6994qI);
            content.invoke(b113, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
            c6994qI.Y(true);
            M.c(b113.a(1.0f, true), c6994qI);
            String strS14 = O1.q.s(c6994qI, R.string.continue_button_text);
            iVar6 = iVar111;
            O0.i iVarE14 = C2062f1.e(iVar6, 1.0f);
            ButtonLoadingState buttonLoadingStateFromBool$default14 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
            c6994qI.P(5004770);
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                objA2 = new g(0, onContinue);
                c6994qI.t(objA2);
            } else {
                objA2 = new g(0, onContinue);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            LargeButtonKt.LargeButton(strS14, iVarE14, null, z11, null, buttonLoadingStateFromBool$default14, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
            c6994qI = c6994qI;
            M.c(C2062f1.f(aVar, 25), c6994qI);
            c6994qI.Y(true);
            iVar7 = iVar5;
        } else {
            aVar = O0.i.a.f14365a;
            if (i19 != 0) {
                iVar5 = aVar;
            } else {
                iVar5 = iVar3;
            }
            if (i13 != 0) {
                iVar4 = aVar;
            }
            O0.e.a aVar17 = O0.c.a.f14351n;
            O0.i iVarD15 = C1565w.b(C2062f1.d(aVar, 1.0f), AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a).d1(iVar5);
            C2057e.l lVar15 = C2057e.f18733c;
            C2103z c2103zA119 = C2099x.a(lVar15, aVar17, c6994qI, 48);
            int iHashCode119 = Long.hashCode(c6994qI.f86140T);
            J0 j0T119 = c6994qI.T();
            O0.i iVarC119 = O0.h.c(iVarD15, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar15 = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA119, cVar15, c6994qI);
            InterfaceC5563g.a.e eVar15 = InterfaceC5563g.a.f66770e;
            H1.c(j0T119, eVar15, c6994qI);
            Integer numValueOf15 = Integer.valueOf(iHashCode119);
            InterfaceC5563g.a.b bVar15 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf15, bVar15);
            InterfaceC5563g.a.C0784a c0784a15 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a15);
            InterfaceC5563g.a.d dVar15 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC119, dVar15, c6994qI);
            B b114 = B.f18549a;
            c6994qI.P(5004770);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objA = c6994qI.A();
            z13 = z12;
            InterfaceC6988n.a.C0912a c0912a15 = InterfaceC6988n.a.f86081a;
            if (z13) {
                objA = new f(0, onDismissRequest);
                c6994qI.t(objA);
            } else {
                objA = new f(0, onDismissRequest);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVar112 = iVar4;
            ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, c6994qI, 0, 1);
            O0.i iVarH15 = O0.h(aVar, 20, 0.0f, 2);
            C2103z c2103zA1110 = C2099x.a(lVar15, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode1110 = Long.hashCode(c6994qI.f86140T);
            J0 j0T1110 = c6994qI.T();
            O0.i iVarC1110 = O0.h.c(iVarH15, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA1110, cVar15, c6994qI);
            H1.c(j0T1110, eVar15, c6994qI);
            C1366x.f(iHashCode1110, c6994qI, bVar15, c6994qI, c0784a15);
            H1.c(iVarC1110, dVar15, c6994qI);
            content.invoke(b114, c6994qI, Integer.valueOf(6 | ((i12 >> 15) & 112)));
            c6994qI.Y(true);
            M.c(b114.a(1.0f, true), c6994qI);
            String strS15 = O1.q.s(c6994qI, R.string.continue_button_text);
            iVar6 = iVar112;
            O0.i iVarE15 = C2062f1.e(iVar6, 1.0f);
            ButtonLoadingState buttonLoadingStateFromBool$default15 = ButtonLoadingState.Companion.fromBool$default(ButtonLoadingState.INSTANCE, z10, null, 2, null);
            c6994qI.P(5004770);
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                objA2 = new g(0, onContinue);
                c6994qI.t(objA2);
            } else {
                objA2 = new g(0, onContinue);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            LargeButtonKt.LargeButton(strS15, iVarE15, null, z11, null, buttonLoadingStateFromBool$default15, (p308oi.a) objA2, c6994qI, (i12 >> 6) & 7168, 20);
            c6994qI = c6994qI;
            M.c(C2062f1.f(aVar, 25), c6994qI);
            c6994qI.Y(true);
            iVar7 = iVar5;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar18 = onDismissRequest;
                    p308oi.a aVar19 = onContinue;
                    q qVar = content;
                    int i20 = i10;
                    int i21 = i11;
                    return SMSScaffoldKt.SMSScaffold$lambda$6(aVar18, iVar7, iVar6, aVar19, z10, z11, qVar, i20, i21, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$5$lambda$1$lambda$0(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$5$lambda$4$lambda$3(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SMSScaffold$lambda$6(p308oi.a aVar, O0.i iVar, O0.i iVar2, p308oi.a aVar2, boolean z10, boolean z11, q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        SMSScaffold(aVar, iVar, iVar2, aVar2, z10, z11, qVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
