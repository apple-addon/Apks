package Fj;

import Sb.C2307w1;
import android.net.Uri;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.player.A;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ui.modal.V;
import com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask;
import com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals;
import com.apple.mediaservices.amskit.bindings.AgeSignalsOptional;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p233l0.b1;
import p268mh.M;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4499b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f4498a = i10;
        this.f4499b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object it) {
        int i10 = 1;
        Object obj = this.f4499b;
        switch (this.f4498a) {
            case 0:
                kotlin.jvm.internal.l.g(it, "it");
                return ((p308oi.a) obj).invoke();
            case 1:
                List list = (List) it;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                if (interfaceC7000t0 != null) {
                    interfaceC7000t0.setValue(list);
                }
                return Unit.f62964a;
            case 2:
                p089e.t addCallback = (p089e.t) it;
                int i11 = IcloudMemberInviteOptionsFragment.f43438f;
                kotlin.jvm.internal.l.g(addCallback, "$this$addCallback");
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj;
                String string = icloudMemberInviteOptionsFragment.getString(R.string.family_cancel_inline_add_dialog_body);
                String string2 = icloudMemberInviteOptionsFragment.getString(R.string.sdcard_dialog_negative_btn);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                V.b bVar = new V.b(string2, (p308oi.a) null, 6);
                String string3 = icloudMemberInviteOptionsFragment.getString(R.string.sdcard_dialog_positive_btn);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                icloudMemberInviteOptionsFragment.showAlertDialog(new V(null, string, p042bi.o.t(bVar, new V.b(string3, new C2307w1(icloudMemberInviteOptionsFragment, i10), 2)), null, 57));
                return Unit.f62964a;
            case 3:
                return NewPlaylistFragment.onCreate$lambda$1((NewPlaylistFragment) obj, (Uri) it);
            case 4:
                StorePageFragment storePageFragment = (StorePageFragment) obj;
                if (((Boolean) it).booleanValue()) {
                    Loader loader = storePageFragment.f40139e;
                    if (loader != null) {
                        loader.e(true);
                    }
                } else {
                    Loader loader2 = storePageFragment.f40139e;
                    if (loader2 != null) {
                        loader2.b();
                    }
                }
                return Unit.f62964a;
            case 5:
                return ReportConcernViewModel.requestConcernsFromBag$lambda$5$lambda$3((com.apple.android.music.connect.activity.a) obj, (BagConfig) it);
            case 6:
                int[] gradientToUse = (int[]) it;
                kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                ArrayList arrayList = new ArrayList();
                int length = gradientToUse.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (gradientToUse[i12] != ((A) obj).f45825P[0]) {
                        arrayList.add(Integer.valueOf(i12));
                    }
                }
                return arrayList;
            case 7:
                boolean zBooleanValue = ((Boolean) it).booleanValue();
                int i13 = AccountSettingsFragment.f49250U;
                ((AccountSettingsFragment) obj).s1().setContactCheckAllowed(zBooleanValue);
                return Unit.f62964a;
            case 8:
                return GetAgeSignalsTask.perform$lambda$2$lambda$1((GoogleAgeSignals) obj, (AgeSignalsOptional) it);
            case 9:
                b1 b1Var = (b1) obj;
                b1Var.v2();
                b1Var.f63155U.d();
                M.a aVarA = M.c.a(b1Var);
                if (aVarA != null) {
                    aVarA.a();
                }
                return Unit.f62964a;
            default:
                X0.e drawScaledContent = (X0.e) it;
                kotlin.jvm.internal.l.g(drawScaledContent, "$this$drawScaledContent");
                Y0.g.a(drawScaledContent, ((M) obj).f65512g);
                return Unit.f62964a;
        }
    }
}
