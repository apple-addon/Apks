package Vb;

import Nj.C1699g;
import android.content.Context;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment.f;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import p506z0.C7012z0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23710b;

    public /* synthetic */ A0(Object obj, int i10) {
        this.f23709a = i10;
        this.f23710b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        X.J j10;
        int i10 = 1;
        X.J j11 = null;
        Object obj2 = this.f23710b;
        switch (this.f23709a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 0);
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 1:
                ?? ValueOf = (Float) obj;
                float fFloatValue = ValueOf.floatValue();
                X.U u9 = (X.U) obj2;
                u9.getClass();
                long jC = J2.a.c(u9);
                float f10 = u9.f25240i + fFloatValue;
                long jC2 = p347qi.a.c(f10);
                u9.f25240i = f10 - jC2;
                if (Math.abs(fFloatValue) >= 1.0E-4f) {
                    long j12 = jC + jC2;
                    long j13 = p425ui.j.j(j12, u9.f25239h, u9.f25238g);
                    ?? r10 = j12 != j13;
                    long j14 = j13 - jC;
                    float f11 = j14;
                    u9.f25241j = f11;
                    if (Math.abs(j14) != 0) {
                        u9.f25230H.setValue(Boolean.valueOf(f11 > 0.0f));
                        u9.f25231I.setValue(Boolean.valueOf(f11 < 0.0f));
                    }
                    int i11 = (int) j14;
                    int i12 = -i11;
                    X.J jM = ((X.J) u9.f25246p.getValue()).m(i12);
                    if (jM == null || (j10 = u9.f25233b) == null) {
                        j11 = jM;
                    } else {
                        X.J jM2 = j10.m(i12);
                        if (jM2 != null) {
                            u9.f25233b = jM2;
                            j11 = jM;
                        }
                    }
                    if (j11 != null) {
                        u9.h(j11, u9.f25232a, true);
                        W.B0.b(u9.f25226D);
                    } else {
                        X.M m10 = u9.f25235d;
                        X.U u10 = m10.f25200a;
                        float fQ = u10.q() != 0 ? i11 / u10.q() : 0.0f;
                        C7012z0 c7012z0 = m10.f25202c;
                        c7012z0.o(c7012z0.a() + fQ);
                        p252m1.C0 c10 = (p252m1.C0) u9.f25255z.getValue();
                        if (c10 != null) {
                            c10.f();
                        }
                    }
                    if (r10 != false) {
                        ValueOf = Long.valueOf(j14);
                    }
                    fFloatValue = ValueOf.floatValue();
                }
                return Float.valueOf(fFloatValue);
            case 2:
                return new p024b0.H((p251m0.q) obj2);
            case 3:
                return ((LibraryItemListPlaybackQueueItemProvider) obj2).lambda$listenForEntityChangeNotifications$0((com.apple.android.music.common.v0) obj);
            case 4:
                RedeemCodeResponse redeemCodeResponse = (RedeemCodeResponse) obj;
                Objects.toString(redeemCodeResponse);
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                if (redeemCodeResponse == null || !redeemCodeResponse.isSuccess()) {
                    ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
                    Context context = giftCardRedeemDialog.getContext();
                    arrayList.add(new C3368b.d(context != null ? context.getString(R.string.ok) : null, new com.apple.android.music.search.fragments.viewpager.l(giftCardRedeemDialog, i10)));
                    ActivityC2871t activity = giftCardRedeemDialog.getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (redeemCodeResponse != null) {
                        redeemCodeResponse.getUserPresentableErrorMessage();
                    }
                    giftCardRedeemDialog.e1(false);
                    if (baseActivity != null) {
                        C3368b.c cVar = new C3368b.c();
                        cVar.f40223a = null;
                        cVar.f40225c = arrayList;
                        cVar.f40224b = redeemCodeResponse != null ? redeemCodeResponse.getUserPresentableErrorMessage() : null;
                        cVar.f40226d = false;
                        baseActivity.l0(cVar);
                    }
                } else {
                    giftCardRedeemDialog.d1().postRedeemCodeDetails();
                }
                return Unit.f62964a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i13 = SettingsFragment.f49489Y;
                if (zBooleanValue) {
                    SettingsFragment settingsFragment = (SettingsFragment) obj2;
                    C1699g.c(E.a.g(settingsFragment), null, null, settingsFragment.new f(null), 3);
                }
                return Unit.f62964a;
            case 6:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                float fFloatValue2 = ((Number) ((p308oi.a) obj2).invoke()).floatValue();
                float f12 = (0.05f * fFloatValue2) + 1.0f;
                graphicsLayer.r0(f12);
                graphicsLayer.f1(f12);
                graphicsLayer.r(p425ui.j.g(1.0f - fFloatValue2, 0.0f, 1.0f));
                return Unit.f62964a;
            default:
                V0.M graphicsLayer2 = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer2, "$this$graphicsLayer");
                graphicsLayer2.F(((InterfaceC6995q0) obj2).a());
                return Unit.f62964a;
        }
    }
}
