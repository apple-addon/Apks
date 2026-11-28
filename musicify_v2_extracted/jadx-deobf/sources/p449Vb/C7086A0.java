package p449Vb;

import android.content.Context;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider;
import com.apple.android.music.search.fragments.viewpager.ViewOnClickListenerC14729l;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment.C14939f;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p194J2.C2443a;
import p292Nj.C4101g;
import p438V0.InterfaceC6967M;
import p457W.C7279B0;
import p477X.AbstractC7532U;
import p477X.C7522J;
import p477X.C7525M;
import p558b0.C9602H;
import p756m0.C20448q;
import p757m1.InterfaceC20463C0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p902ui.C23539j;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25641z0;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: Vb.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7086A0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24016b;

    public /* synthetic */ C7086A0(Object obj, int i10) {
        this.f24015a = i10;
        this.f24016b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7522J c7522j;
        int i10 = 1;
        C7522J c7522j2 = null;
        Object obj2 = this.f24016b;
        switch (this.f24015a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 1:
                ?? ValueOf = (Float) obj;
                float fFloatValue = ValueOf.floatValue();
                AbstractC7532U abstractC7532U = (AbstractC7532U) obj2;
                abstractC7532U.getClass();
                long jM3840c = C2443a.m3840c(abstractC7532U);
                float f10 = abstractC7532U.f25578i + fFloatValue;
                long jM29135c = C22829a.m29135c(f10);
                abstractC7532U.f25578i = f10 - jM29135c;
                if (Math.abs(fFloatValue) >= 1.0E-4f) {
                    long j10 = jM3840c + jM29135c;
                    long jM29862j = C23539j.m29862j(j10, abstractC7532U.f25577h, abstractC7532U.f25576g);
                    ?? r10 = j10 != jM29862j;
                    long j11 = jM29862j - jM3840c;
                    float f11 = j11;
                    abstractC7532U.f25579j = f11;
                    if (Math.abs(j11) != 0) {
                        abstractC7532U.f25568H.setValue(Boolean.valueOf(f11 > 0.0f));
                        abstractC7532U.f25569I.setValue(Boolean.valueOf(f11 < 0.0f));
                    }
                    int i11 = (int) j11;
                    int i12 = -i11;
                    C7522J c7522jM9975m = ((C7522J) abstractC7532U.f25585p.getValue()).m9975m(i12);
                    if (c7522jM9975m == null || (c7522j = abstractC7532U.f25571b) == null) {
                        c7522j2 = c7522jM9975m;
                    } else {
                        C7522J c7522jM9975m2 = c7522j.m9975m(i12);
                        if (c7522jM9975m2 != null) {
                            abstractC7532U.f25571b = c7522jM9975m2;
                            c7522j2 = c7522jM9975m;
                        }
                    }
                    if (c7522j2 != null) {
                        abstractC7532U.m9980h(c7522j2, abstractC7532U.f25570a, true);
                        C7279B0.m9740b(abstractC7532U.f25564D);
                    } else {
                        C7525M c7525m = abstractC7532U.f25573d;
                        AbstractC7532U abstractC7532U2 = c7525m.f25538a;
                        float fM9988q = abstractC7532U2.m9988q() != 0 ? i11 / abstractC7532U2.m9988q() : 0.0f;
                        C25641z0 c25641z0 = c7525m.f25540c;
                        c25641z0.mo31896o(c25641z0.mo31756a() + fM9988q);
                        InterfaceC20463C0 interfaceC20463C0 = (InterfaceC20463C0) abstractC7532U.f25595z.getValue();
                        if (interfaceC20463C0 != null) {
                            interfaceC20463C0.mo27009f();
                        }
                    }
                    if (r10 != false) {
                        ValueOf = Long.valueOf(j11);
                    }
                    fFloatValue = ValueOf.floatValue();
                }
                return Float.valueOf(fFloatValue);
            case 2:
                return new C9602H((C20448q) obj2);
            case 3:
                return ((LibraryItemListPlaybackQueueItemProvider) obj2).lambda$listenForEntityChangeNotifications$0((C11954v0) obj);
            case 4:
                RedeemCodeResponse redeemCodeResponse = (RedeemCodeResponse) obj;
                Objects.toString(redeemCodeResponse);
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                if (redeemCodeResponse == null || !redeemCodeResponse.isSuccess()) {
                    ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
                    Context context = giftCardRedeemDialog.getContext();
                    arrayList.add(new C11378b.d(context != null ? context.getString(R.string.ok) : null, new ViewOnClickListenerC14729l(giftCardRedeemDialog, i10)));
                    ActivityC9033t activity = giftCardRedeemDialog.getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (redeemCodeResponse != null) {
                        redeemCodeResponse.getUserPresentableErrorMessage();
                    }
                    giftCardRedeemDialog.m18964e1(false);
                    if (baseActivity != null) {
                        C11378b.c cVar = new C11378b.c();
                        cVar.f41406a = null;
                        cVar.f41408c = arrayList;
                        cVar.f41407b = redeemCodeResponse != null ? redeemCodeResponse.getUserPresentableErrorMessage() : null;
                        cVar.f41409d = false;
                        baseActivity.mo15647l0(cVar);
                    }
                } else {
                    giftCardRedeemDialog.m18963d1().postRedeemCodeDetails();
                }
                return Unit.f64582a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i13 = SettingsFragment.f50859Y;
                if (zBooleanValue) {
                    SettingsFragment settingsFragment = (SettingsFragment) obj2;
                    C4101g.m6221c(C0911a.m1575g(settingsFragment), null, null, settingsFragment.new C14939f(null), 3);
                }
                return Unit.f64582a;
            case 6:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                float fFloatValue2 = ((Number) ((InterfaceC21222a) obj2).invoke()).floatValue();
                float f12 = (0.05f * fFloatValue2) + 1.0f;
                graphicsLayer.mo9355r0(f12);
                graphicsLayer.mo9351f1(f12);
                graphicsLayer.mo9354r(C23539j.m29859g(1.0f - fFloatValue2, 0.0f, 1.0f));
                return Unit.f64582a;
            default:
                InterfaceC6967M graphicsLayer2 = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.mo9340F(((InterfaceC25614q0) obj2).mo31756a());
                return Unit.f64582a;
        }
    }
}
