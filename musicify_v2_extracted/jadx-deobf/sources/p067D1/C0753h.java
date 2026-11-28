package p067D1;

import android.content.Context;
import android.graphics.Typeface;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.C15504K0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.C0744n;
import p149Gj.C1710a;
import p170I.C2046C0;
import p170I.C2068N0;
import p258M5.C3615C;
import p424U5.C6639X;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: D1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0753h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2504c;

    public /* synthetic */ C0753h(Object obj, int i10, Object obj2) {
        this.f2502a = i10;
        this.f2503b = obj;
        this.f2504c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Typeface typefaceM1392c;
        InterfaceC0745A.a aVar = null;
        Object obj2 = this.f2504c;
        Object obj3 = this.f2503b;
        switch (this.f2502a) {
            case 0:
                C0754i c0754i = (C0754i) obj3;
                c0754i.f2508d.getClass();
                C0769x c0769x = (C0769x) obj2;
                AbstractC0751f abstractC0751f = c0769x.f2528a;
                if (abstractC0751f instanceof C0757l) {
                    ((C0757l) abstractC0751f).getClass();
                    throw null;
                }
                c0754i.f2509e.getClass();
                int i10 = c0769x.f2530c;
                C0761p c0761p = c0769x.f2529b;
                if (abstractC0751f == null || (abstractC0751f instanceof C0749d)) {
                    typefaceM1392c = C0767v.m1392c(null, c0761p, i10);
                } else {
                    if (!(abstractC0751f instanceof C0763r)) {
                        if (abstractC0751f instanceof C0764s) {
                            typefaceM1392c = (Typeface) ((C0764s) abstractC0751f).f2524f.f3269a;
                        }
                        if (aVar != null) {
                            return aVar;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceM1392c = C0767v.m1392c(((C0763r) abstractC0751f).f2522f, c0761p, i10);
                }
                aVar = new InterfaceC0745A.a(typefaceM1392c);
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalStateException("Could not load font");
            case 1:
                C2046C0 c2046c0 = (C2046C0) obj3;
                C2046C0<S>.d<?, ?> dVar = (C2046C0.d) obj2;
                c2046c0.f6630i.add(dVar);
                return new C2068N0(c2046c0, dVar);
            case 2:
                C3615C.b bVar = (C3615C.b) obj3;
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET state=? WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, C6639X.m9004i(bVar));
                    interfaceC21052cMo24558J0.mo13840J(2, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Integer.valueOf(C0744n.m1356g(_connection));
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 3:
                EmojiResult emojiResult = (EmojiResult) obj;
                if (!emojiResult.getEmojiGroups().isEmpty() || !emojiResult.getEmojiItems().isEmpty()) {
                    ((CustomTextView) obj3).setVisibility(8);
                    ((EmojiKeyboardEpoxyController) obj2).setData(emojiResult);
                }
                return Unit.f64582a;
            case 4:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i11 = LibraryPinsFragment.f45101Q;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(((LibraryPinsFragment) obj3).m16517y1((Context) obj2)));
            default:
                C15504K0 c15504k0 = (C15504K0) obj;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                if (((ManageSubscriptionsBaseVM) obj2) != accountSettingsSubscriptionFragment.f50649b) {
                    return Unit.f64582a;
                }
                accountSettingsSubscriptionFragment.m18985s1().setLoading(true);
                ActivityC9033t activity = accountSettingsSubscriptionFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    C19981l.m26522d(c15504k0);
                    baseActivity.m15658W(c15504k0);
                }
                return Unit.f64582a;
        }
    }
}
