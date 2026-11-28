package p424U5;

import android.content.ClipDescription;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnLayoutChangeListenerC10942V1;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.views.C12101Q;
import com.apple.android.music.common.views.C12119Y;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p170I.C2098c;
import p233L.C3405a;
import p258M5.C3615C;
import p357R0.C4912d;
import p438V0.InterfaceC6967M;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p508Yb.C7967a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20458A;
import p785o0.C20947q;
import p786o1.C21008k;
import p786o1.C21024s;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22656tb;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: U5.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6623G implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22373a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22374b;

    public /* synthetic */ C6623G(Object obj, int i10) {
        this.f22373a = i10;
        this.f22374b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10 = true;
        C3615C.b bVarM9001f = null;
        Object obj2 = this.f22374b;
        switch (this.f22373a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT state FROM workspec WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        Integer numValueOf = interfaceC21052cMo24558J0.mo13841N(0) ? null : Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(0));
                        if (numValueOf != null) {
                            bVarM9001f = C6639X.m9001f(numValueOf.intValue());
                            break;
                        }
                    }
                    return bVarM9001f;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                View view = playlistFragment.f40104c;
                if (view == null) {
                    C19981l.m26531m("collaborationToolbarTooltipViewLayout");
                    throw null;
                }
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10942V1(playlistFragment, interfaceC20458A));
                } else {
                    AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
                    if (abstractC22656tb == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    MaterialCardView materialCardView = abstractC22656tb.f75272Z.f72852X;
                    View view2 = playlistFragment.f40104c;
                    if (view2 == null) {
                        C19981l.m26531m("collaborationToolbarTooltipViewLayout");
                        throw null;
                    }
                    BaseActivityFragment.configureTooltipPointer$default(playlistFragment, materialCardView, view2, null, interfaceC20458A, 4, null);
                }
                return Unit.f64582a;
            case 2:
                Uri uri = (Uri) obj;
                int i10 = MainActivity.f41689n1;
                if (uri != null) {
                    uri.toString();
                    C13397e.m16992c(uri, (MainActivity) obj2, null, 8);
                }
                return Unit.f64582a;
            case 3:
                C12119Y c12119y = (C12119Y) obj;
                EmojiKeyboardViewModel emojiKeyboardViewModel = (EmojiKeyboardViewModel) ((C12101Q) obj2).f43652a.getValue();
                C19981l.m26522d(c12119y);
                emojiKeyboardViewModel.onLongPressed(c12119y);
                return Unit.f64582a;
            case 4:
                return ListenNowEpoxyController.prepareVideoForCard$lambda$131$lambda$128((TextureViewSurfaceTextureListenerC7945d) obj2, (View) obj);
            case 5:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9348a1(((Number) ((C2098c) obj2).m3481d()).floatValue());
                return Unit.f64582a;
            case 6:
                Integer num = (Integer) obj;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj2;
                View view3 = genericProfileFragment.f48898c;
                if (view3 == null) {
                    C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Context context = genericProfileFragment.getContext();
                if (context != null) {
                    marginLayoutParams.topMargin = C15557f1.m19400d(context) + num.intValue();
                }
                view3.setLayoutParams(marginLayoutParams);
                return Unit.f64582a;
            case 7:
                Pair pair = (Pair) obj;
                int i11 = AccountSettingsSubscriptionActivity.f50478U0;
                Objects.toString(pair);
                int iIntValue = ((Number) pair.component1()).intValue();
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                if (iIntValue == 2) {
                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f50479S0;
                    if (manageSubscriptionsBaseVM != null) {
                        manageSubscriptionsBaseVM.loadSubscriptionData();
                    }
                } else if (iIntValue != 3) {
                    switch (iIntValue) {
                        case 103:
                            accountSettingsSubscriptionActivity.m15649o0(true);
                            break;
                        case 104:
                            accountSettingsSubscriptionActivity.m15649o0(false);
                            break;
                        case 105:
                            accountSettingsSubscriptionActivity.m15649o0(false);
                            Bundle bundle = (Bundle) pair.getSecond();
                            Objects.toString(bundle);
                            if (bundle != null) {
                                ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
                                arrayList.add(new C11378b.d(accountSettingsSubscriptionActivity.getString(R.string.ok), null));
                                String string = bundle.getString("dialog_title");
                                C11378b.c cVar = new C11378b.c();
                                if (string == null) {
                                    string = accountSettingsSubscriptionActivity.getString(R.string.library_error_common_title);
                                    C19981l.m26524f(string, "getString(...)");
                                }
                                cVar.f41406a = string;
                                cVar.f41407b = bundle.getString("dialog_message");
                                cVar.f41408c = arrayList;
                                C11378b.m15723e1(cVar).show(accountSettingsSubscriptionActivity.m12337M(), "b");
                            }
                            break;
                        default:
                            pair.toString();
                            break;
                    }
                } else {
                    new C15502J0();
                    accountSettingsSubscriptionActivity.m15653s0(C15502J0.m19361e(accountSettingsSubscriptionActivity, "student", "offers", null, null, null), 1001);
                }
                return Unit.f64582a;
            case 8:
                ((InterfaceC25623t0) obj2).setValue((InterfaceC20458A) obj);
                return Unit.f64582a;
            case 9:
                ClipDescription clipDescription = ((C4912d) obj).f16491a.getClipDescription();
                Iterable<C3405a> iterable = (Iterable) ((C7967a) obj2).invoke();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z10 = false;
                } else {
                    for (C3405a c3405a : iterable) {
                        if (C19981l.m26521c(c3405a, C3405a.f11434c) || clipDescription.hasMimeType(c3405a.f11435a)) {
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 10:
                MediaEntity entity = (MediaEntity) obj;
                C19981l.m26525g(entity, "entity");
                ((C20227d) obj2).f65536k.invoke(entity);
                return Unit.f64582a;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C20947q c20947q = (C20947q) obj2;
                C20947q.a aVar = c20947q.f68108b0;
                if (aVar == null) {
                    z10 = false;
                } else {
                    aVar.f68111c = zBooleanValue;
                    C21008k.m27770g(c20947q).m27572Q();
                    C21008k.m27770g(c20947q).m27571P();
                    C21024s.m27795a(c20947q);
                }
                return Boolean.valueOf(z10);
            default:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
        }
    }
}
