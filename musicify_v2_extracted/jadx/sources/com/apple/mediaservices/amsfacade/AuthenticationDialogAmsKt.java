package com.apple.mediaservices.amsfacade;

import H0.i;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Landroid/os/Bundle;", "signInBundle", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "onComplete", "Lkotlin/Function0;", "onDismiss", "AuthenticationDialogAms", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V", "", "TAG", "Ljava/lang/String;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "pageViewState", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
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
    public static final void AuthenticationDialogAms(AmsApi.AuthType authType, Bundle bundle, final l<? super ErrorCode, Unit> onComplete, final p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        AmsApi.AuthType authType2;
        int i12;
        Bundle bundle2;
        int i13;
        int i14;
        AmsApi.AuthType authType3;
        Context context;
        g0 g0VarA;
        p374s3.a defaultViewModelCreationExtras;
        AmsAuthViewModel amsAuthViewModel;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        AmsApi amsApi;
        boolean z10;
        boolean zC;
        Object objA2;
        Bundle bundle3;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objA3;
        PageViewState pageViewStateAuthenticationDialogAms$lambda$0;
        final AmsApi.AuthType authType4;
        final Bundle bundle4;
        S0 s0A0;
        kotlin.jvm.internal.l.g(onComplete, "onComplete");
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-303949203);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            authType2 = authType;
        } else if ((i10 & 6) == 0) {
            authType2 = authType;
            i12 = (c6994qI.O(authType2) ? 4 : 2) | i10;
        } else {
            authType2 = authType;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                bundle2 = bundle;
                i12 |= c6994qI.C(bundle2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= BR.showDescription;
            } else if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.C(onComplete)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c6994qI.C(onDismiss)) {
                    i14 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                if (i15 != 0) {
                    authType3 = AmsApi.AuthType.Interactive;
                } else {
                    authType3 = authType2;
                }
                if (i16 != 0) {
                    bundle2 = null;
                }
                context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                g0VarA = p393t3.a.a(c6994qI);
                if (g0VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (g0VarA instanceof InterfaceC2919q) {
                    defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                }
                amsAuthViewModel = (AmsAuthViewModel) p393t3.b.a(G.f62970a.b(AmsAuthViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
                InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(amsAuthViewModel.getPageViewState(), c6994qI);
                c6994qI.P(75543845);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = AmsApiKt.getAmsApi();
                    c6994qI.t(objA);
                }
                amsApi = (AmsApi) objA;
                c6994qI.Y(false);
                c6994qI.P(75555163);
                boolean zC2 = c6994qI.C(amsAuthViewModel);
                if ((i12 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | zC2 | c6994qI.C(context) | c6994qI.C(bundle2);
                objA2 = c6994qI.A();
                if (!zC || objA2 == c0912a) {
                    bundle3 = bundle2;
                    AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$1 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                    c6994qI.t(authenticationDialogAmsKt$AuthenticationDialogAms$1$1);
                    objA2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$1;
                } else {
                    bundle3 = bundle2;
                }
                c6994qI.Y(false);
                V.g(authType3, (p) objA2, c6994qI);
                Unit unit = Unit.f62964a;
                c6994qI.P(75559560);
                boolean zC3 = c6994qI.C(amsAuthViewModel);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z14 = zC3 | z11;
                if ((i12 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z14;
                objA3 = c6994qI.A();
                if (z13 || objA3 == c0912a) {
                    objA3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                V.g(unit, (p) objA3, c6994qI);
                pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC7000t0C);
                if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                    amsApi.getPageViewWrapper$app_fuseRelease().invoke(i.c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c6994qI), c6994qI, 54);
                }
                authType4 = authType3;
                bundle4 = bundle3;
            } else {
                c6994qI.I();
                authType4 = authType2;
                bundle4 = bundle2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsfacade.b
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        l lVar = onComplete;
                        p308oi.a aVar = onDismiss;
                        int i17 = i10;
                        int i18 = i11;
                        return AuthenticationDialogAmsKt.AuthenticationDialogAms$lambda$5(authType4, bundle4, lVar, aVar, i17, i18, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }
        i12 |= 48;
        bundle2 = bundle;
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.C(onComplete)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c6994qI.C(onDismiss)) {
                i14 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
            }
            amsAuthViewModel = (AmsAuthViewModel) p393t3.b.a(G.f62970a.b(AmsAuthViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(amsAuthViewModel.getPageViewState(), c6994qI);
            c6994qI.P(75543845);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = AmsApiKt.getAmsApi();
                c6994qI.t(objA);
            }
            amsApi = (AmsApi) objA;
            c6994qI.Y(false);
            c6994qI.P(75555163);
            boolean zC4 = c6994qI.C(amsAuthViewModel);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = z10 | zC4 | c6994qI.C(context) | c6994qI.C(bundle2);
            objA2 = c6994qI.A();
            if (zC) {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$2 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c6994qI.t(authenticationDialogAmsKt$AuthenticationDialogAms$1$2);
                objA2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$2;
            } else {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c6994qI.t(authenticationDialogAmsKt$AuthenticationDialogAms$1$3);
                objA2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$3;
            }
            c6994qI.Y(false);
            V.g(authType3, (p) objA2, c6994qI);
            Unit unit2 = Unit.f62964a;
            c6994qI.P(75559560);
            boolean zC5 = c6994qI.C(amsAuthViewModel);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z15 = zC5 | z11;
            if ((i12 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z15;
            objA3 = c6994qI.A();
            if (z13) {
                objA3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c6994qI.t(objA3);
            } else {
                objA3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.g(unit2, (p) objA3, c6994qI);
            pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC7000t0C2);
            if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                amsApi.getPageViewWrapper$app_fuseRelease().invoke(i.c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c6994qI), c6994qI, 54);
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
            context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
            }
            amsAuthViewModel = (AmsAuthViewModel) p393t3.b.a(G.f62970a.b(AmsAuthViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(amsAuthViewModel.getPageViewState(), c6994qI);
            c6994qI.P(75543845);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = AmsApiKt.getAmsApi();
                c6994qI.t(objA);
            }
            amsApi = (AmsApi) objA;
            c6994qI.Y(false);
            c6994qI.P(75555163);
            boolean zC6 = c6994qI.C(amsAuthViewModel);
            if ((i12 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = z10 | zC6 | c6994qI.C(context) | c6994qI.C(bundle2);
            objA2 = c6994qI.A();
            if (zC) {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$4 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c6994qI.t(authenticationDialogAmsKt$AuthenticationDialogAms$1$4);
                objA2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$4;
            } else {
                bundle3 = bundle2;
                AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 authenticationDialogAmsKt$AuthenticationDialogAms$1$5 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(amsAuthViewModel, authType3, context, bundle3, null);
                c6994qI.t(authenticationDialogAmsKt$AuthenticationDialogAms$1$5);
                objA2 = authenticationDialogAmsKt$AuthenticationDialogAms$1$5;
            }
            c6994qI.Y(false);
            V.g(authType3, (p) objA2, c6994qI);
            Unit unit3 = Unit.f62964a;
            c6994qI.P(75559560);
            boolean zC7 = c6994qI.C(amsAuthViewModel);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z16 = zC7 | z11;
            if ((i12 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z16;
            objA3 = c6994qI.A();
            if (z13) {
                objA3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c6994qI.t(objA3);
            } else {
                objA3 = new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(amsAuthViewModel, onComplete, onDismiss, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.g(unit3, (p) objA3, c6994qI);
            pageViewStateAuthenticationDialogAms$lambda$0 = AuthenticationDialogAms$lambda$0(interfaceC7000t0C3);
            if (pageViewStateAuthenticationDialogAms$lambda$0 != null) {
                amsApi.getPageViewWrapper$app_fuseRelease().invoke(i.c(-984178640, true, new AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1(pageViewStateAuthenticationDialogAms$lambda$0, amsAuthViewModel, onDismiss), c6994qI), c6994qI, 54);
            }
            authType4 = authType3;
            bundle4 = bundle3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsfacade.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    l lVar = onComplete;
                    p308oi.a aVar = onDismiss;
                    int i17 = i10;
                    int i18 = i11;
                    return AuthenticationDialogAmsKt.AuthenticationDialogAms$lambda$5(authType4, bundle4, lVar, aVar, i17, i18, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    private static final PageViewState AuthenticationDialogAms$lambda$0(D1<PageViewState> d10) {
        return d10.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthenticationDialogAms$lambda$5(AmsApi.AuthType authType, Bundle bundle, l lVar, p308oi.a aVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        AuthenticationDialogAms(authType, bundle, lVar, aVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
