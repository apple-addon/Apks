package Sb;

import Gj.C1149a;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt;
import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2171c4 {

    /* JADX INFO: renamed from: Sb.c4$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.StoreApiDialogsKt$StoreApiDialogs$4$1", f = "StoreApiDialogs.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DialogConnectorViewModel f20085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DialogConnectorViewModel dialogConnectorViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20085a = dialogConnectorViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20085a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            String value = this.f20085a.getCommerceUrl().getValue();
            if (value != null) {
                SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
                StoreListener.b(new G7.a(14, value, false));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.c4$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20086a;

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
            f20086a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10;
        AmsApi.AuthType authType;
        String str;
        String str2;
        p496yb.c cVar;
        p496yb.c cVar2;
        p496yb.c cVar3;
        int i11 = 1;
        int i12 = 2;
        C6994q c6994qI = interfaceC6988n.i(1454441722);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            DialogConnectorViewModel dialogConnectorViewModel = (DialogConnectorViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(DialogConnectorViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            Objects.toString(dialogConnectorViewModel);
            InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(dialogConnectorViewModel.getShouldShowAuthenticationDialog(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(dialogConnectorViewModel.getShouldShowStandardDialog(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(dialogConnectorViewModel.getShouldShowCommerceWebView(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C4 = p333q3.b.c(dialogConnectorViewModel.getShouldShowAMSAuthWithType(), c6994qI);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0C.getValue()).booleanValue();
            AuthenticateRequest.Type type = (AuthenticateRequest.Type) interfaceC7000t0C4.getValue();
            c6994qI.P(-497234920);
            boolean zC = c6994qI.c(zBooleanValue) | c6994qI.O(type);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                C4153i.f51285a.getClass();
                objA = Boolean.TRUE;
                c6994qI.t(objA);
            }
            boolean zBooleanValue2 = ((Boolean) objA).booleanValue();
            c6994qI.Y(false);
            ((Boolean) interfaceC7000t0C.getValue()).getClass();
            ((Boolean) interfaceC7000t0C2.getValue()).getClass();
            ((Boolean) interfaceC7000t0C3.getValue()).getClass();
            Objects.toString((AuthenticateRequest.Type) interfaceC7000t0C4.getValue());
            Objects.toString((AuthenticateRequest.Type) interfaceC7000t0C4.getValue());
            c6994qI.P(-497214621);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new Nj.B(i11);
                c6994qI.t(objA2);
            }
            p308oi.l lVar = (p308oi.l) objA2;
            c6994qI.Y(false);
            AuthenticateRequest.Type type2 = (AuthenticateRequest.Type) interfaceC7000t0C4.getValue();
            c6994qI.P(-497181965);
            if (type2 == null) {
                z10 = false;
            } else {
                c6994qI.P(-497180700);
                if (zBooleanValue2) {
                    int i13 = b.f20086a[type2.ordinal()];
                    if (i13 != 1) {
                        authType = i13 != 2 ? AmsApi.AuthType.Interactive : AmsApi.AuthType.SilentPreferred;
                    } else {
                        authType = AmsApi.AuthType.Silent;
                    }
                    AmsApi.AuthType authType2 = authType;
                    p139g7.a dialogState = dialogConnectorViewModel.getDialogState();
                    Bundle bundle = dialogState != null ? dialogState.f58654d : null;
                    c6994qI.P(433093409);
                    boolean zC2 = c6994qI.C(dialogConnectorViewModel);
                    Object objA3 = c6994qI.A();
                    if (zC2 || objA3 == c0912a) {
                        objA3 = new F7.o(dialogConnectorViewModel, i12);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    Bundle bundle2 = bundle;
                    z10 = false;
                    AuthenticationDialogAmsKt.AuthenticationDialogAms(authType2, bundle2, lVar, (p308oi.a) objA3, c6994qI, BR.showDescription, 0);
                } else {
                    z10 = false;
                    dialogConnectorViewModel.hideAMSAuthWithType();
                }
                c6994qI.Y(z10);
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(z10);
            c6994qI.P(-497152366);
            if (((Boolean) interfaceC7000t0C.getValue()).booleanValue() && zBooleanValue2) {
                AmsApi.AuthType authType3 = AmsApi.AuthType.Interactive;
                p139g7.a dialogState2 = dialogConnectorViewModel.getDialogState();
                Bundle bundle3 = dialogState2 != null ? dialogState2.f58654d : null;
                c6994qI.P(-497140833);
                boolean zC3 = c6994qI.C(dialogConnectorViewModel);
                Object objA4 = c6994qI.A();
                if (zC3 || objA4 == c0912a) {
                    objA4 = new F7.p(dialogConnectorViewModel, i12);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(z10);
                AuthenticationDialogAmsKt.AuthenticationDialogAms(authType3, bundle3, lVar, (p308oi.a) objA4, c6994qI, BR.showMoreOptionsButton, 0);
            }
            c6994qI.Y(z10);
            c6994qI.P(-497133660);
            if (((Boolean) interfaceC7000t0C2.getValue()).booleanValue()) {
                p139g7.a dialogState3 = dialogConnectorViewModel.getDialogState();
                if (dialogState3 == null || (cVar3 = dialogState3.f58651a) == null || (str = cVar3.f85196f) == null) {
                    str = "";
                }
                p139g7.a dialogState4 = dialogConnectorViewModel.getDialogState();
                if (dialogState4 == null || (cVar2 = dialogState4.f58651a) == null) {
                    str2 = null;
                } else {
                    String str3 = cVar2.f85195e;
                    str2 = str3 == null ? "" : str3;
                }
                p139g7.a dialogState5 = dialogConnectorViewModel.getDialogState();
                ArrayList arrayList = (dialogState5 == null || (cVar = dialogState5.f58651a) == null) ? null : cVar.f85192b;
                c6994qI.P(-497122052);
                boolean zC4 = c6994qI.C(dialogConnectorViewModel);
                Object objA5 = c6994qI.A();
                if (zC4 || objA5 == c0912a) {
                    objA5 = new F7.r(dialogConnectorViewModel, 2);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(z10);
                C1149a.c(str, str2, arrayList, (p308oi.l) objA5, c6994qI, 0);
            }
            c6994qI.Y(z10);
            if (((Boolean) interfaceC7000t0C3.getValue()).booleanValue()) {
                Unit unit2 = Unit.f62964a;
                c6994qI.P(-497111620);
                boolean zC5 = c6994qI.C(dialogConnectorViewModel);
                Object objA6 = c6994qI.A();
                if (zC5 || objA6 == c0912a) {
                    objA6 = new a(dialogConnectorViewModel, null);
                    c6994qI.t(objA6);
                }
                c6994qI.Y(z10);
                p506z0.V.g(unit2, (p308oi.p) objA6, c6994qI);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2164b4(i10);
        }
    }
}
