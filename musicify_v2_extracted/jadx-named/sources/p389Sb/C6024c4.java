package p389Sb;

import ai.C8541r;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import p116F7.C1332o;
import p116F7.C1333p;
import p116F7.C1335r;
import p137G7.C1573a;
import p149Gj.C1710a;
import p292Nj.C4042B;
import p292Nj.InterfaceC4052G;
import p655g7.C18683a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p974yb.C25371c;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.c4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6024c4 {

    /* JADX INFO: renamed from: Sb.c4$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.StoreApiDialogsKt$StoreApiDialogs$4$1", m24904f = "StoreApiDialogs.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DialogConnectorViewModel f20342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DialogConnectorViewModel dialogConnectorViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20342a = dialogConnectorViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20342a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            String value = this.f20342a.getCommerceUrl().getValue();
            if (value != null) {
                SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
                StoreListener.m19378b(new C1573a(14, value, false));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.c4$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20343a;

        static {
            int[] iArr = new int[AuthenticateRequest.Type.values().length];
            try {
                iArr[AuthenticateRequest.Type.Silent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthenticateRequest.Type.SilentPreferred.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20343a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8391a(InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10;
        AmsApi.AuthType authType;
        String str;
        String str2;
        C25371c c25371c;
        C25371c c25371c2;
        C25371c c25371c3;
        int i11 = 1;
        int i12 = 2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1454441722);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            DialogConnectorViewModel dialogConnectorViewModel = (DialogConnectorViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(DialogConnectorViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            Objects.toString(dialogConnectorViewModel);
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(dialogConnectorViewModel.getShouldShowAuthenticationDialog(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(dialogConnectorViewModel.getShouldShowStandardDialog(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(dialogConnectorViewModel.getShouldShowCommerceWebView(), c25613qMo31819i);
            InterfaceC25623t0 interfaceC25623t0M28510c4 = C21844b.m28510c(dialogConnectorViewModel.getShouldShowAMSAuthWithType(), c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0M28510c.getValue()).booleanValue();
            AuthenticateRequest.Type type = (AuthenticateRequest.Type) interfaceC25623t0M28510c4.getValue();
            c25613qMo31819i.mo31810P(-497234920);
            boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue) | c25613qMo31819i.mo31809O(type);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31813c || objMo31795A == c26305a) {
                C15564i.f52666a.getClass();
                objMo31795A = Boolean.TRUE;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            boolean zBooleanValue2 = ((Boolean) objMo31795A).booleanValue();
            c25613qMo31819i.m31917Y(false);
            ((Boolean) interfaceC25623t0M28510c.getValue()).getClass();
            ((Boolean) interfaceC25623t0M28510c2.getValue()).getClass();
            ((Boolean) interfaceC25623t0M28510c3.getValue()).getClass();
            Objects.toString((AuthenticateRequest.Type) interfaceC25623t0M28510c4.getValue());
            Objects.toString((AuthenticateRequest.Type) interfaceC25623t0M28510c4.getValue());
            c25613qMo31819i.mo31810P(-497214621);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C4042B(i11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            AuthenticateRequest.Type type2 = (AuthenticateRequest.Type) interfaceC25623t0M28510c4.getValue();
            c25613qMo31819i.mo31810P(-497181965);
            if (type2 == null) {
                z10 = false;
            } else {
                c25613qMo31819i.mo31810P(-497180700);
                if (zBooleanValue2) {
                    int i13 = b.f20343a[type2.ordinal()];
                    if (i13 != 1) {
                        authType = i13 != 2 ? AmsApi.AuthType.Interactive : AmsApi.AuthType.SilentPreferred;
                    } else {
                        authType = AmsApi.AuthType.Silent;
                    }
                    AmsApi.AuthType authType2 = authType;
                    C18683a dialogState = dialogConnectorViewModel.getDialogState();
                    Bundle bundle = dialogState != null ? dialogState.f60209d : null;
                    c25613qMo31819i.mo31810P(433093409);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(dialogConnectorViewModel);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C1332o(dialogConnectorViewModel, i12);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    Bundle bundle2 = bundle;
                    z10 = false;
                    AuthenticationDialogAmsKt.AuthenticationDialogAms(authType2, bundle2, interfaceC21233l, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, C13449BR.showDescription, 0);
                } else {
                    z10 = false;
                    dialogConnectorViewModel.hideAMSAuthWithType();
                }
                c25613qMo31819i.m31917Y(z10);
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-497152366);
            if (((Boolean) interfaceC25623t0M28510c.getValue()).booleanValue() && zBooleanValue2) {
                AmsApi.AuthType authType3 = AmsApi.AuthType.Interactive;
                C18683a dialogState2 = dialogConnectorViewModel.getDialogState();
                Bundle bundle3 = dialogState2 != null ? dialogState2.f60209d : null;
                c25613qMo31819i.mo31810P(-497140833);
                boolean zMo31797C2 = c25613qMo31819i.mo31797C(dialogConnectorViewModel);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C1333p(dialogConnectorViewModel, i12);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(z10);
                AuthenticationDialogAmsKt.AuthenticationDialogAms(authType3, bundle3, interfaceC21233l, (InterfaceC21222a) objMo31795A4, c25613qMo31819i, C13449BR.showMoreOptionsButton, 0);
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-497133660);
            if (((Boolean) interfaceC25623t0M28510c2.getValue()).booleanValue()) {
                C18683a dialogState3 = dialogConnectorViewModel.getDialogState();
                if (dialogState3 == null || (c25371c3 = dialogState3.f60206a) == null || (str = c25371c3.f87089f) == null) {
                    str = "";
                }
                C18683a dialogState4 = dialogConnectorViewModel.getDialogState();
                if (dialogState4 == null || (c25371c2 = dialogState4.f60206a) == null) {
                    str2 = null;
                } else {
                    String str3 = c25371c2.f87088e;
                    str2 = str3 == null ? "" : str3;
                }
                C18683a dialogState5 = dialogConnectorViewModel.getDialogState();
                ArrayList arrayList = (dialogState5 == null || (c25371c = dialogState5.f60206a) == null) ? null : c25371c.f87085b;
                c25613qMo31819i.mo31810P(-497122052);
                boolean zMo31797C3 = c25613qMo31819i.mo31797C(dialogConnectorViewModel);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31797C3 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C1335r(dialogConnectorViewModel, 2);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(z10);
                C1710a.m2889c(str, str2, arrayList, (InterfaceC21233l) objMo31795A5, c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(z10);
            if (((Boolean) interfaceC25623t0M28510c3.getValue()).booleanValue()) {
                Unit unit2 = Unit.f64582a;
                c25613qMo31819i.mo31810P(-497111620);
                boolean zMo31797C4 = c25613qMo31819i.mo31797C(dialogConnectorViewModel);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31797C4 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new a(dialogConnectorViewModel, null);
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                c25613qMo31819i.m31917Y(z10);
                C25555V.m31754g(unit2, (InterfaceC21237p) objMo31795A6, c25613qMo31819i);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6016b4(i10);
        }
    }
}
