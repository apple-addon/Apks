package p361R4;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.settings.fragment.ViewOnClickListenerC14797d;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1550f;
import p253M0.AbstractC3574g;
import p253M0.C3584q;
import p298O4.C4350G;
import p398T0.InterfaceC6251o;
import p457W.InterfaceC7277A0;
import p469Wb.C7435A;
import p477X.AbstractC7532U;
import p558b0.InterfaceC9632R0;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;
import p837qi.C22829a;
import p902ui.C23539j;
import p927w7.C24377p0;

/* JADX INFO: renamed from: R4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5013j implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17094a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17095b;

    public /* synthetic */ C5013j(Object obj, int i10) {
        this.f17094a = i10;
        this.f17095b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f17095b;
        switch (this.f17094a) {
            case 0:
                C4350G destination = (C4350G) obj;
                C19981l.m26525g(destination, "destination");
                return Boolean.valueOf(!((C5016m) obj2).f17114l.containsKey(Integer.valueOf(destination.f14820b.f17135e)));
            case 1:
                AbstractC20556y0.a.m27088k((AbstractC20556y0.a) obj, (AbstractC20556y0) obj2, 0, 0);
                return Unit.f64582a;
            case 2:
                return Integer.valueOf(C23539j.m29860h(C22829a.m29134b(((C7435A) obj2).m9883d()), 0, ((Integer) obj).intValue()));
            case 3:
                AbstractC7532U abstractC7532U = (AbstractC7532U) obj2;
                InterfaceC7277A0 interfaceC7277A0 = (InterfaceC7277A0) obj;
                AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
                AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
                try {
                    interfaceC7277A0.mo9737a(abstractC7532U.f25574e);
                    Unit unit = Unit.f64582a;
                    return Unit.f64582a;
                } finally {
                    AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                }
            case 4:
                return MusicContentFragment$initializePlayerUI$1.onChanged$lambda$2((MusicContentFragment) obj2, (Integer) obj);
            case 5:
                BagConfig bagConfig = (BagConfig) obj;
                String str = PlayerMainFragment.f47900g0;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) obj2;
                if (playerMainFragment.isStateSaved()) {
                    playerMainFragment.f47918b = true;
                } else {
                    playerMainFragment.m17392j1(bagConfig);
                }
                return Unit.f64582a;
            case 6:
                RedeemCodeDetailsResponse redeemCodeDetailsResponse = (RedeemCodeDetailsResponse) obj;
                Objects.toString(redeemCodeDetailsResponse);
                GiftCardRedeemDialog giftCardRedeemDialog = (GiftCardRedeemDialog) obj2;
                Objects.toString(redeemCodeDetailsResponse);
                giftCardRedeemDialog.m18964e1(false);
                ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
                ActivityC9033t activity = giftCardRedeemDialog.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                String string = giftCardRedeemDialog.getString(R.string.settings_redeem_code_success_title);
                arrayList.add(new C11378b.d(giftCardRedeemDialog.getString(R.string.ok), new ViewOnClickListenerC14797d(giftCardRedeemDialog)));
                if (baseActivity != null) {
                    C11378b.c cVar = new C11378b.c();
                    cVar.f41406a = null;
                    cVar.f41407b = string;
                    cVar.f41408c = arrayList;
                    cVar.f41409d = false;
                    baseActivity.mo15647l0(cVar);
                }
                return Unit.f64582a;
            case 7:
                List<MediaEntity> list = (List) obj;
                Objects.toString(list);
                List list2 = list;
                C3584q c3584q = (C3584q) obj2;
                if (list2 == null || list2.isEmpty()) {
                    c3584q.clear();
                } else {
                    c3584q.clear();
                    ArrayList arrayList2 = new ArrayList();
                    if (list != null) {
                        for (MediaEntity mediaEntity : list) {
                            mediaEntity.getTitle();
                            arrayList2.add(new C24377p0(mediaEntity, new C1550f(mediaEntity, 7)));
                        }
                    }
                    C3584q c3584q2 = new C3584q();
                    c3584q2.addAll(arrayList2);
                    c3584q.addAll(c3584q2);
                }
                return Unit.f64582a;
            case 8:
                ((InterfaceC6251o) obj2).mo8556x(false);
                return Unit.f64582a;
            default:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) obj2;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
                return Unit.f64582a;
        }
    }
}
