package p128Fj;

import android.net.Uri;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.connect.activity.C12289a;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask;
import com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals;
import com.apple.mediaservices.amskit.bindings.AgeSignalsOptional;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20672M;
import p252M.AbstractC3563a;
import p252M.C3565c;
import p389Sb.C6166w1;
import p478X0.InterfaceC7568e;
import p498Y0.C7882g;
import p609e.AbstractC18209t;
import p740l0.C20052b1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Fj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1465n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4518a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4519b;

    public /* synthetic */ C1465n(Object obj, int i10) {
        this.f4518a = i10;
        this.f4519b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object it) {
        int i10 = 1;
        Object obj = this.f4519b;
        switch (this.f4518a) {
            case 0:
                C19981l.m26525g(it, "it");
                return ((InterfaceC21222a) obj).invoke();
            case 1:
                List list = (List) it;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                if (interfaceC25623t0 != null) {
                    interfaceC25623t0.setValue(list);
                }
                return Unit.f64582a;
            case 2:
                AbstractC18209t addCallback = (AbstractC18209t) it;
                int i11 = IcloudMemberInviteOptionsFragment.f44656f;
                C19981l.m26525g(addCallback, "$this$addCallback");
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj;
                String string = icloudMemberInviteOptionsFragment.getString(R.string.family_cancel_inline_add_dialog_body);
                String string2 = icloudMemberInviteOptionsFragment.getString(R.string.sdcard_dialog_negative_btn);
                C19981l.m26524f(string2, "getString(...)");
                C15402V.b bVar = new C15402V.b(string2, (InterfaceC21222a) null, 6);
                String string3 = icloudMemberInviteOptionsFragment.getString(R.string.sdcard_dialog_positive_btn);
                C19981l.m26524f(string3, "getString(...)");
                icloudMemberInviteOptionsFragment.showAlertDialog(new C15402V(null, string, C10076o.m14390t(bVar, new C15402V.b(string3, new C6166w1(icloudMemberInviteOptionsFragment, i10), 2)), null, 57));
                return Unit.f64582a;
            case 3:
                return NewPlaylistFragment.onCreate$lambda$1((NewPlaylistFragment) obj, (Uri) it);
            case 4:
                StorePageFragment storePageFragment = (StorePageFragment) obj;
                if (((Boolean) it).booleanValue()) {
                    Loader loader = storePageFragment.f41320e;
                    if (loader != null) {
                        loader.m16163e(true);
                    }
                } else {
                    Loader loader2 = storePageFragment.f41320e;
                    if (loader2 != null) {
                        loader2.m16160b();
                    }
                }
                return Unit.f64582a;
            case 5:
                return ReportConcernViewModel.requestConcernsFromBag$lambda$5$lambda$3((C12289a) obj, (BagConfig) it);
            case 6:
                int[] gradientToUse = (int[]) it;
                C19981l.m26525g(gradientToUse, "gradientToUse");
                ArrayList arrayList = new ArrayList();
                int length = gradientToUse.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (gradientToUse[i12] != ((C13583A) obj).f47086P[0]) {
                        arrayList.add(Integer.valueOf(i12));
                    }
                }
                return arrayList;
            case 7:
                boolean zBooleanValue = ((Boolean) it).booleanValue();
                int i13 = AccountSettingsFragment.f50618U;
                ((AccountSettingsFragment) obj).m18984s1().setContactCheckAllowed(zBooleanValue);
                return Unit.f64582a;
            case 8:
                return GetAgeSignalsTask.perform$lambda$2$lambda$1((GoogleAgeSignals) obj, (AgeSignalsOptional) it);
            case 9:
                C20052b1 c20052b1 = (C20052b1) obj;
                c20052b1.m26577v2();
                c20052b1.f64776U.m26964d();
                AbstractC3563a abstractC3563aM5479a = C3565c.m5479a(c20052b1);
                if (abstractC3563aM5479a != null) {
                    abstractC3563aM5479a.m5478a();
                }
                return Unit.f64582a;
            default:
                InterfaceC7568e drawScaledContent = (InterfaceC7568e) it;
                C19981l.m26525g(drawScaledContent, "$this$drawScaledContent");
                C7882g.m10332a(drawScaledContent, ((C20672M) obj).f67168g);
                return Unit.f64582a;
        }
    }
}
