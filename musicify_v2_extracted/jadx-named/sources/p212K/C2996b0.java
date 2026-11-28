package p212K;

import androidx.databinding.ViewDataBinding;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.player.C13583A;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20149D1;
import p170I.C2147s0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p438V0.InterfaceC6967M;
import p457W.C7288G;
import p457W.C7290H;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p558b0.EnumC9621N0;
import p567b9.AbstractC9876b;
import p609e.AbstractC18209t;
import p740l0.C20052b1;
import p740l0.C20055c1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24167p1;
import p920w0.C24230y1;
import p926w6.C24318a;
import p926w6.C24320c;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: K.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2996b0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9693b;

    public /* synthetic */ C2996b0(BaseContentItem baseContentItem, long j10) {
        this.f9692a = 1;
        this.f9693b = baseContentItem;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 2;
        Object obj2 = this.f9693b;
        switch (this.f9692a) {
            case 0:
                C2990Z c2990z = (C2990Z) obj2;
                if (c2990z.f9700X) {
                    c2990z.f9701Y.invoke();
                }
                return Unit.f64582a;
            case 1:
                Throwable e10 = (Throwable) obj;
                C19981l.m26525g(e10, "e");
                ((BaseContentItem) obj2).getId();
                e10.getMessage();
                return null;
            case 2:
                ((Integer) obj).getClass();
                return (String) obj2;
            case 3:
                return new C7288G((C7290H.a) obj2, 0);
            case 4:
                AbstractC18209t addCallback = (AbstractC18209t) obj;
                int i11 = AbstractC9876b.f36023d;
                C19981l.m26525g(addCallback, "$this$addCallback");
                AbstractC9876b abstractC9876b = (AbstractC9876b) obj2;
                String string = abstractC9876b.getString(R.string.add_child_exit_dialog_title);
                String string2 = abstractC9876b.getString(R.string.add_child_exit_dialog_description);
                String string3 = abstractC9876b.getString(R.string.not_now);
                C19981l.m26524f(string3, "getString(...)");
                C15402V.b bVar = new C15402V.b(string3, (InterfaceC21222a) null, 6);
                String string4 = abstractC9876b.getString(R.string.yes);
                C19981l.m26524f(string4, "getString(...)");
                abstractC9876b.showAlertDialog(new C15402V(string, string2, C10076o.m14390t(bVar, new C15402V.b(string4, new C2147s0(abstractC9876b, i10), 2)), null, 56));
                return Unit.f64582a;
            case 5:
                return NewPlaylistFragment.onActivityCreated$lambda$7((NewPlaylistFragment) obj2, (Pair) obj);
            case 6:
                C24320c c24320c = (C24320c) obj;
                int i12 = LibraryRecyclerContentFragment.f45328d0;
                if ((c24320c != null ? c24320c.f82168a : null) == C24320c.a.REVISION_NUMBER_UPDATE && (c24320c instanceof C24318a)) {
                    C24318a c24318a = (C24318a) c24320c;
                    if (c24318a.f82165c > c24318a.f82164b) {
                        ((LibraryRecyclerContentFragment) obj2).m16583l(false);
                    }
                }
                return Unit.f64582a;
            case 7:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                C19981l.m26525g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((C13583A) obj2).getClass();
                return C13583A.m17161w0(splitIntoCharacters);
            case 8:
                C20052b1 c20052b1 = (C20052b1) obj2;
                C4101g.m6221c(c20052b1.m6437f2(), null, EnumC4056I.UNDISPATCHED, new C20055c1((EnumC9621N0) obj, c20052b1, null), 1);
                return Unit.f64582a;
            case 9:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                InterfaceC7568e.m10037J1(drawWithContent, ((C20149D1) obj2).f65139a, 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f64582a;
            case 10:
                ((InterfaceC6967M) obj).mo9354r(((Number) ((InterfaceC21222a) obj2).invoke()).floatValue());
                return Unit.f64582a;
            case 11:
                int i13 = ((C24230y1) obj).f81813a;
                C24167p1 c24167p1 = (C24167p1) obj2;
                Long lM30417d = c24167p1.m30417d();
                if (lM30417d != null) {
                    c24167p1.m30418e(c24167p1.f81394c.mo30868f(lM30417d.longValue()).f84401e);
                }
                c24167p1.f81399h.setValue(new C24230y1(i13));
                return Unit.f64582a;
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                graphicsLayer.mo9354r(((Number) ((InterfaceC25516D1) obj2).getValue()).floatValue());
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C2996b0(Object obj, int i10) {
        this.f9692a = i10;
        this.f9693b = obj;
    }
}
