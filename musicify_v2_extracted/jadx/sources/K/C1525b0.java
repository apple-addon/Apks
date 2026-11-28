package K;

import I.C1263s0;
import Nj.C1699g;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.model.BaseContentItem;
import kotlin.Pair;
import kotlin.Unit;
import p033b9.AbstractC3088b;
import p242la.D1;
import p446w0.C6472p1;
import p446w0.C6534y1;

/* JADX INFO: renamed from: K.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1525b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9581b;

    public /* synthetic */ C1525b0(BaseContentItem baseContentItem, long j10) {
        this.f9580a = 1;
        this.f9581b = baseContentItem;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 2;
        Object obj2 = this.f9581b;
        switch (this.f9580a) {
            case 0:
                Z z10 = (Z) obj2;
                if (z10.f9588X) {
                    z10.f9589Y.invoke();
                }
                return Unit.f62964a;
            case 1:
                Throwable e10 = (Throwable) obj;
                kotlin.jvm.internal.l.g(e10, "e");
                ((BaseContentItem) obj2).getId();
                e10.getMessage();
                return null;
            case 2:
                ((Integer) obj).getClass();
                return (String) obj2;
            case 3:
                return new W.G((W.H.a) obj2, 0);
            case 4:
                p089e.t addCallback = (p089e.t) obj;
                int i11 = AbstractC3088b.f35476d;
                kotlin.jvm.internal.l.g(addCallback, "$this$addCallback");
                AbstractC3088b abstractC3088b = (AbstractC3088b) obj2;
                String string = abstractC3088b.getString(R.string.add_child_exit_dialog_title);
                String string2 = abstractC3088b.getString(R.string.add_child_exit_dialog_description);
                String string3 = abstractC3088b.getString(R.string.not_now);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                com.apple.android.music.ui.modal.V.b bVar = new com.apple.android.music.ui.modal.V.b(string3, (p308oi.a) null, 6);
                String string4 = abstractC3088b.getString(R.string.yes);
                kotlin.jvm.internal.l.f(string4, "getString(...)");
                abstractC3088b.showAlertDialog(new com.apple.android.music.ui.modal.V(string, string2, p042bi.o.t(bVar, new com.apple.android.music.ui.modal.V.b(string4, new C1263s0(abstractC3088b, i10), 2)), null, 56));
                return Unit.f62964a;
            case 5:
                return NewPlaylistFragment.onActivityCreated$lambda$7((NewPlaylistFragment) obj2, (Pair) obj);
            case 6:
                p452w6.c cVar = (p452w6.c) obj;
                int i12 = LibraryRecyclerContentFragment.f44101d0;
                if ((cVar != null ? cVar.f80338a : null) == w6.c.a.REVISION_NUMBER_UPDATE && (cVar instanceof p452w6.a)) {
                    p452w6.a aVar = (p452w6.a) cVar;
                    if (aVar.f80335c > aVar.f80334b) {
                        ((LibraryRecyclerContentFragment) obj2).l(false);
                    }
                }
                return Unit.f62964a;
            case 7:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                kotlin.jvm.internal.l.g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((com.apple.android.music.player.A) obj2).getClass();
                return com.apple.android.music.player.A.w0(splitIntoCharacters);
            case 8:
                p233l0.b1 b1Var = (p233l0.b1) obj2;
                C1699g.c(b1Var.f2(), null, Nj.I.UNDISPATCHED, new p233l0.c1((p024b0.N0) obj, b1Var, null), 1);
                return Unit.f62964a;
            case 9:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                X0.e.J1(drawWithContent, ((D1) obj2).f63513a, 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f62964a;
            case 10:
                ((V0.M) obj).r(((Number) ((p308oi.a) obj2).invoke()).floatValue());
                return Unit.f62964a;
            case 11:
                int i13 = ((C6534y1) obj).f79991a;
                C6472p1 c6472p1 = (C6472p1) obj2;
                Long lD = c6472p1.d();
                if (lD != null) {
                    c6472p1.e(c6472p1.f79583c.f(lD.longValue()).f82556e);
                }
                c6472p1.f79588h.setValue(new C6534y1(i13));
                return Unit.f62964a;
            default:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.P(1);
                graphicsLayer.r(((Number) ((p506z0.D1) obj2).getValue()).floatValue());
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C1525b0(Object obj, int i10) {
        this.f9580a = i10;
        this.f9581b = obj;
    }
}
