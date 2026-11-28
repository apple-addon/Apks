package com.apple.mediaservices.amsfacade;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/os/Bundle;", "signInBundle", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "onComplete", "Lkotlin/Function0;", "onDismiss", "AuthenticationDialogAms", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V", "", "TAG", "Ljava/lang/String;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "pageViewState", "app_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticationDialogAmsKt {
    private static final String TAG = "AmsAuthDialog";

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x014c  */
    /* JADX WARN: Code duplicated, block: B:81:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x0193  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void AuthenticationDialogAms(AmsApi.AuthType authType, Bundle bundle, final InterfaceC21233l<? super ErrorCode, Unit> onComplete, final InterfaceC21222a<Unit> onDismiss, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        AmsApi.AuthType authType2;
        int i12;
        Bundle bundle2;
        int i13;
        int i14;
        AmsApi.AuthType authType3;
        Context context;
        InterfaceC9169g0 interfaceC9169g0M29555a;
        AbstractC23015a defaultViewModelCreationExtras;
        AmsAuthViewModel amsAuthViewModel;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        AmsApi amsApi;
        boolean z10;
        boolean zMo31797C;
        Object objMo31795A2;
        Bundle bundle3;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objMo31795A3;
        PageViewState pageViewStateAuthenticationDialogAms$lambda$0;
        final AmsApi.AuthType authType4;
        final Bundle bundle4;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onComplete, "onComplete");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-303949203);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            authType2 = authType;
        } else if ((i10 & 6) == 0) {
            authType2 = authType;
            i12 = (c25613qMo31819i.mo31809O(authType2) ? 4 : 2) | i10;
        } else {
            authType2 = authType;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                bundle2 = bundle;
                i12 |= c25613qMo31819i.mo31797C(bundle2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= C13449BR.showDescription;
            } else if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31797C(onComplete)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(onDismiss)) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                if (i15 != 0) {
                    authType3 = AmsApi.AuthType.Interactive;
                } else {
                    authType3 = authType2;
                }
                if (i16 != 0) {
                    bundle2 = null;
                }
                context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
                if (interfaceC9169g0M29555a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                    defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
                }
                amsAuthViewModel = (AmsAuthViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(AmsAuthViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
                InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(amsAuthViewModel.getPageViewState(), c25613qMo31819i);
                c25613qMo31819i.mo31810P(75543845);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = AmsApiKt.getAmsApi();
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                amsApi = (AmsApi) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(75555163);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(amsAuthViewModel);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zMo31797C = z10 | zMo31797C2 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31797C(bundle2);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!zMo31797C || objMo31795A2 == c26305a) {
                    bundle3 = bundle2;
                    AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$1 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                    c25613qMo31819i.mo31830t(authenticationDialogAmsKt$AuthenticationDialogAms$1$1);
                    objMo31795A2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$1;
                } else {
                    bundle3 = bundle2;
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(authType3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
                Unit unit = Unit.f64582a;
                c25613qMo31819i.mo31810P(75559560);
                boolean zMo31797C3 = c25613qMo31819i.mo31797C(amsAuthViewModel);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z14 = zMo31797C3 | z11;
                if ((i12 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z14;
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (z13 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
                pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC25623t0M28510c);
                if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                    amsApi.getPageViewWrapper$app_fuseRelease().invoke(C1853i.m3073c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c25613qMo31819i), c25613qMo31819i, 54);
                }
                authType4 = authType3;
                bundle4 = bundle3;
            } else {
                c25613qMo31819i.mo31803I();
                authType4 = authType2;
                bundle4 = bundle2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsfacade.b
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        InterfaceC21233l interfaceC21233l = onComplete;
                        InterfaceC21222a interfaceC21222a = onDismiss;
                        int i17 = i10;
                        int i18 = i11;
                        return AuthenticationDialogAmsKt.AuthenticationDialogAms$lambda$5(authType4, bundle4, interfaceC21233l, interfaceC21222a, i17, i18, (InterfaceC25604n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        bundle2 = bundle;
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31797C(onComplete)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(onDismiss)) {
                i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                authType3 = AmsApi.AuthType.Interactive;
            } else {
                authType3 = authType2;
            }
            if (i16 != 0) {
                bundle2 = null;
            }
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            amsAuthViewModel = (AmsAuthViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(AmsAuthViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(amsAuthViewModel.getPageViewState(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(75543845);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = AmsApiKt.getAmsApi();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            amsApi = (AmsApi) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(75555163);
            boolean zMo31797C4 = c25613qMo31819i.mo31797C(amsAuthViewModel);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zMo31797C = z10 | zMo31797C4 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31797C(bundle2);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$2 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c25613qMo31819i.mo31830t(authenticationDialogAmsKt$AuthenticationDialogAms$1$2);
                objMo31795A2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$2;
            } else {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c25613qMo31819i.mo31830t(authenticationDialogAmsKt$AuthenticationDialogAms$1$3);
                objMo31795A2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$3;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(authType3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            Unit unit2 = Unit.f64582a;
            c25613qMo31819i.mo31810P(75559560);
            boolean zMo31797C5 = c25613qMo31819i.mo31797C(amsAuthViewModel);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z15 = zMo31797C5 | z11;
            if ((i12 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z15;
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC25623t0M28510c2);
            if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                amsApi.getPageViewWrapper$app_fuseRelease().invoke(C1853i.m3073c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c25613qMo31819i), c25613qMo31819i, 54);
            }
            authType4 = authType3;
            bundle4 = bundle3;
        } else {
            if (i15 != 0) {
                authType3 = AmsApi.AuthType.Interactive;
            } else {
                authType3 = authType2;
            }
            if (i16 != 0) {
                bundle2 = null;
            }
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (interfaceC9169g0M29555a instanceof InterfaceC9183q) {
                defaultViewModelCreationExtras = ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = AbstractC23015a.a.f76903b;
            }
            amsAuthViewModel = (AmsAuthViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(AmsAuthViewModel.class), interfaceC9169g0M29555a, defaultViewModelCreationExtras, c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(amsAuthViewModel.getPageViewState(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(75543845);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = AmsApiKt.getAmsApi();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            amsApi = (AmsApi) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(75555163);
            boolean zMo31797C6 = c25613qMo31819i.mo31797C(amsAuthViewModel);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zMo31797C = z10 | zMo31797C6 | c25613qMo31819i.mo31797C(context) | c25613qMo31819i.mo31797C(bundle2);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C) {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$4 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c25613qMo31819i.mo31830t(authenticationDialogAmsKt$AuthenticationDialogAms$1$4);
                objMo31795A2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$4;
            } else {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$5 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c25613qMo31819i.mo31830t(authenticationDialogAmsKt$AuthenticationDialogAms$1$5);
                objMo31795A2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$5;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(authType3, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            Unit unit3 = Unit.f64582a;
            c25613qMo31819i.mo31810P(75559560);
            boolean zMo31797C7 = c25613qMo31819i.mo31797C(amsAuthViewModel);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z16 = zMo31797C7 | z11;
            if ((i12 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z16;
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit3, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC25623t0M28510c3);
            if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                amsApi.getPageViewWrapper$app_fuseRelease().invoke(C1853i.m3073c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c25613qMo31819i), c25613qMo31819i, 54);
            }
            authType4 = authType3;
            bundle4 = bundle3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsfacade.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21233l interfaceC21233l = onComplete;
                    InterfaceC21222a interfaceC21222a = onDismiss;
                    int i17 = i10;
                    int i18 = i11;
                    return AuthenticationDialogAmsKt.AuthenticationDialogAms$lambda$5(authType4, bundle4, interfaceC21233l, interfaceC21222a, i17, i18, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    private static final PageViewState AuthenticationDialogAms$lambda$0(InterfaceC25516D1<PageViewState> interfaceC25516D1) {
        return interfaceC25516D1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthenticationDialogAms$lambda$5(AmsApi.AuthType authType, Bundle bundle, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        AuthenticationDialogAms(authType, bundle, interfaceC21233l, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
