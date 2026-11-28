package R4;

import O4.G;
import T0.InterfaceC2347o;
import W.A0;
import Wb.A;
import X.U;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p024b0.R0;
import p252m1.y0;
import p312p1.InterfaceC5645a1;
import p453w7.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16881b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f16880a = i10;
        this.f16881b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f16881b;
        switch (this.f16880a) {
            case 0:
                G destination = (G) obj;
                kotlin.jvm.internal.l.g(destination, "destination");
                return Boolean.valueOf(!((m) obj2).l.containsKey(Integer.valueOf(destination.f14633b.f16919e)));
            case 1:
                y0.a.k((y0.a) obj, (y0) obj2, 0, 0);
                return Unit.f62964a;
            case 2:
                return Integer.valueOf(p425ui.j.h(p347qi.a.b(((A) obj2).d()), 0, ((Integer) obj).intValue()));
            case 3:
                U u9 = (U) obj2;
                A0 a10 = (A0) obj;
                M0.g gVarA = M0.g.a.a();
                p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
                M0.g gVarB = M0.g.a.b(gVarA);
                try {
                    a10.a(u9.f25236e);
                    Unit unit = Unit.f62964a;
                    return Unit.f62964a;
                } finally {
                    M0.g.a.d(gVarA, gVarB, lVarE);
                }
            case 4:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$2((MusicContentFragment) obj2, (Integer) obj);
            case 5:
                BagConfig bagConfig = (BagConfig) obj;
                String str = PlayerMainFragment.f46629g0;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) obj2;
                if (playerMainFragment.isStateSaved()) {
                    playerMainFragment.f46647b = true;
                } else {
                    playerMainFragment.j1(bagConfig);
                }
                return Unit.f62964a;
            case 6:
                RedeemCodeDetailsResponse redeemCodeDetailsResponse = (RedeemCodeDetailsResponse) obj;
                Objects.toString(redeemCodeDetailsResponse);
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                Objects.toString(redeemCodeDetailsResponse);
                giftCardRedeemDialog.e1(false);
                ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
                ActivityC2871t activity = giftCardRedeemDialog.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                String string = giftCardRedeemDialog.getString(R.string.settings_redeem_code_success_title);
                arrayList.add(new C3368b.d(giftCardRedeemDialog.getString(R.string.ok), new com.apple.android.music.settings.fragment.d(giftCardRedeemDialog)));
                if (baseActivity != null) {
                    C3368b.c cVar = new C3368b.c();
                    cVar.f40223a = null;
                    cVar.f40224b = string;
                    cVar.f40225c = arrayList;
                    cVar.f40226d = false;
                    baseActivity.l0(cVar);
                }
                return Unit.f62964a;
            case 7:
                List<MediaEntity> list = (List) obj;
                Objects.toString(list);
                List list2 = list;
                M0.q qVar = (M0.q) obj2;
                if (list2 == null || list2.isEmpty()) {
                    qVar.clear();
                } else {
                    qVar.clear();
                    ArrayList arrayList2 = new ArrayList();
                    if (list != null) {
                        for (MediaEntity mediaEntity : list) {
                            mediaEntity.getTitle();
                            arrayList2.add(new p0(mediaEntity, new G5.f(mediaEntity, 7)));
                        }
                    }
                    M0.q qVar2 = new M0.q();
                    qVar2.addAll(arrayList2);
                    qVar.addAll(qVar2);
                }
                return Unit.f62964a;
            case 8:
                ((InterfaceC2347o) obj2).x(false);
                return Unit.f62964a;
            default:
                R0 KeyboardActions = (R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) obj2;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
                return Unit.f62964a;
        }
    }
}
