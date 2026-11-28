package p567b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b9.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9899t implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36108a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f36109b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36110c;

    public /* synthetic */ C9899t(int i10, AbstractC20556y0 abstractC20556y0) {
        this.f36109b = i10;
        this.f36110c = abstractC20556y0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = this.f36109b;
        Object obj2 = this.f36110c;
        switch (this.f36108a) {
            case 0:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i11 = ChildAccountCreationQuestionsFragment.f44565f;
                ((ChildAccountCreationQuestionsFragment) obj2).m16374z1().setAnswer(i10, it);
                break;
            default:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) obj2;
                AbstractC20556y0.a.m27088k(layout, abstractC20556y0, (int) ((i10 - abstractC20556y0.f66670a) * 0.5f), (int) ((i10 - abstractC20556y0.f66671b) * 0.5f));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9899t(ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment, int i10) {
        this.f36110c = childAccountCreationQuestionsFragment;
        this.f36109b = i10;
    }
}
