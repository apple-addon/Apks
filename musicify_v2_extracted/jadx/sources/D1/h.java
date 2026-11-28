package D1;

import Gj.C1149a;
import I.C0;
import I.N0;
import M5.C;
import U5.X;
import V.C2512c;
import V.InterfaceC2532x;
import android.content.Context;
import android.graphics.Typeface;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.K0;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2505c;

    public /* synthetic */ h(Object obj, int i10, Object obj2) {
        this.f2503a = i10;
        this.f2504b = obj;
        this.f2505c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Typeface typefaceC;
        A.a aVar = null;
        Object obj2 = this.f2505c;
        Object obj3 = this.f2504b;
        switch (this.f2503a) {
            case 0:
                i iVar = (i) obj3;
                iVar.f2509d.getClass();
                x xVar = (x) obj2;
                f fVar = xVar.f2529a;
                if (fVar instanceof l) {
                    ((l) fVar).getClass();
                    throw null;
                }
                iVar.f2510e.getClass();
                int i10 = xVar.f2531c;
                p pVar = xVar.f2530b;
                if (fVar == null || (fVar instanceof d)) {
                    typefaceC = v.c(null, pVar, i10);
                } else {
                    if (!(fVar instanceof r)) {
                        if (fVar instanceof s) {
                            typefaceC = (Typeface) ((s) fVar).f2525f.f3264a;
                        }
                        if (aVar != null) {
                            return aVar;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceC = v.c(((r) fVar).f2523f, pVar, i10);
                }
                aVar = new A.a(typefaceC);
                if (aVar != null) {
                    return aVar;
                }
                throw new IllegalStateException("Could not load font");
            case 1:
                C0 c10 = (C0) obj3;
                C0<S>.d<?, ?> dVar = (C0.d) obj2;
                c10.f6566i.add(dVar);
                return new N0(c10, dVar);
            case 2:
                C.b bVar = (C.b) obj3;
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET state=? WHERE id=?");
                try {
                    cVarJ0.y(1, X.i(bVar));
                    cVarJ0.J(2, str);
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            case 3:
                EmojiResult emojiResult = (EmojiResult) obj;
                if (!emojiResult.getEmojiGroups().isEmpty() || !emojiResult.getEmojiItems().isEmpty()) {
                    ((CustomTextView) obj3).setVisibility(8);
                    ((EmojiKeyboardEpoxyController) obj2).setData(emojiResult);
                }
                return Unit.f62964a;
            case 4:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i11 = LibraryPinsFragment.f43875Q;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(((LibraryPinsFragment) obj3).y1((Context) obj2)));
            default:
                K0 k10 = (K0) obj;
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                if (((ManageSubscriptionsBaseVM) obj2) != accountSettingsSubscriptionFragment.f49280b) {
                    return Unit.f62964a;
                }
                accountSettingsSubscriptionFragment.s1().setLoading(true);
                ActivityC2871t activity = accountSettingsSubscriptionFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    kotlin.jvm.internal.l.d(k10);
                    baseActivity.W(k10);
                }
                return Unit.f62964a;
        }
    }
}
