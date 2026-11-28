package U5;

import I.C1231c;
import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.fragment.V1;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.Y;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.f1;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5328d;
import p252m1.y0;
import p291o1.C5571k;
import p291o1.C5583s;
import p338q8.AbstractC6131tb;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22091b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f22090a = i10;
        this.f22091b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10 = true;
        M5.C.b bVarF = null;
        Object obj2 = this.f22091b;
        switch (this.f22090a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT state FROM workspec WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    if (cVarJ0.H0()) {
                        Integer numValueOf = cVarJ0.N(0) ? null : Integer.valueOf((int) cVarJ0.n0(0));
                        if (numValueOf != null) {
                            bVarF = X.f(numValueOf.intValue());
                            break;
                        }
                    }
                    return bVarF;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p252m1.A a10 = (p252m1.A) obj;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                View view = playlistFragment.f38932c;
                if (view == null) {
                    kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
                    throw null;
                }
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new V1(playlistFragment, a10));
                } else {
                    AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
                    if (abstractC6131tb == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    MaterialCardView materialCardView = abstractC6131tb.f73564Z.f71144X;
                    View view2 = playlistFragment.f38932c;
                    if (view2 == null) {
                        kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
                        throw null;
                    }
                    BaseActivityFragment.configureTooltipPointer$default(playlistFragment, materialCardView, view2, null, a10, 4, null);
                }
                return Unit.f62964a;
            case 2:
                Uri uri = (Uri) obj;
                int i10 = MainActivity.f40503n1;
                if (uri != null) {
                    uri.toString();
                    C3836e.c(uri, (MainActivity) obj2, null, 8);
                }
                return Unit.f62964a;
            case 3:
                Y y10 = (Y) obj;
                EmojiKeyboardViewModel emojiKeyboardViewModel = (EmojiKeyboardViewModel) ((com.apple.android.music.common.views.Q) obj2).f42451a.getValue();
                kotlin.jvm.internal.l.d(y10);
                emojiKeyboardViewModel.onLongPressed(y10);
                return Unit.f62964a;
            case 4:
                return ListenNowEpoxyController.prepareVideoForCard$lambda$131$lambda$128((Y7.d) obj2, (View) obj);
            case 5:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.a1(((Number) ((C1231c) obj2).d()).floatValue());
                return Unit.f62964a;
            case 6:
                Integer num = (Integer) obj;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj2;
                View view3 = genericProfileFragment.f47611c;
                if (view3 == null) {
                    kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Context context = genericProfileFragment.getContext();
                if (context != null) {
                    marginLayoutParams.topMargin = f1.d(context) + num.intValue();
                }
                view3.setLayoutParams(marginLayoutParams);
                return Unit.f62964a;
            case 7:
                Pair pair = (Pair) obj;
                int i11 = AccountSettingsSubscriptionActivity.f49111U0;
                Objects.toString(pair);
                int iIntValue = ((Number) pair.component1()).intValue();
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                if (iIntValue == 2) {
                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f49112S0;
                    if (manageSubscriptionsBaseVM != null) {
                        manageSubscriptionsBaseVM.loadSubscriptionData();
                    }
                } else if (iIntValue != 3) {
                    switch (iIntValue) {
                        case 103:
                            accountSettingsSubscriptionActivity.o0(true);
                            break;
                        case 104:
                            accountSettingsSubscriptionActivity.o0(false);
                            break;
                        case 105:
                            accountSettingsSubscriptionActivity.o0(false);
                            Bundle bundle = (Bundle) pair.getSecond();
                            Objects.toString(bundle);
                            if (bundle != null) {
                                ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
                                arrayList.add(new C3368b.d(accountSettingsSubscriptionActivity.getString(R.string.ok), null));
                                String string = bundle.getString("dialog_title");
                                C3368b.c cVar = new C3368b.c();
                                if (string == null) {
                                    string = accountSettingsSubscriptionActivity.getString(R.string.library_error_common_title);
                                    kotlin.jvm.internal.l.f(string, "getString(...)");
                                }
                                cVar.f40223a = string;
                                cVar.f40224b = bundle.getString("dialog_message");
                                cVar.f40225c = arrayList;
                                C3368b.e1(cVar).show(accountSettingsSubscriptionActivity.M(), "b");
                            }
                            break;
                        default:
                            pair.toString();
                            break;
                    }
                } else {
                    new J0();
                    accountSettingsSubscriptionActivity.s0(J0.e(accountSettingsSubscriptionActivity, "student", "offers", null, null, null), 1001);
                }
                return Unit.f62964a;
            case 8:
                ((InterfaceC7000t0) obj2).setValue((p252m1.A) obj);
                return Unit.f62964a;
            case 9:
                ClipDescription clipDescription = ((R0.d) obj).f16291a.getClipDescription();
                Iterable<L.a> iterable = (Iterable) ((Yb.a) obj2).invoke();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z10 = false;
                } else {
                    for (L.a aVar : iterable) {
                        if (kotlin.jvm.internal.l.c(aVar, L.a.f11308c) || clipDescription.hasMimeType(aVar.f11309a)) {
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 10:
                MediaEntity entity = (MediaEntity) obj;
                kotlin.jvm.internal.l.g(entity, "entity");
                ((C5328d) obj2).f63902k.invoke(entity);
                return Unit.f62964a;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p290o0.q qVar = (p290o0.q) obj2;
                o0.q.a aVar2 = qVar.f66439b0;
                if (aVar2 == null) {
                    z10 = false;
                } else {
                    aVar2.f66442c = zBooleanValue;
                    C5571k.g(qVar).Q();
                    C5571k.g(qVar).P();
                    C5583s.a(qVar);
                }
                return Boolean.valueOf(z10);
            default:
                ((y0.a) obj).h((y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
        }
    }
}
