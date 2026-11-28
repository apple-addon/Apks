package p033b9;

import com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment;
import kotlin.Unit;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: renamed from: b9.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3105t implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35561a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35563c;

    public /* synthetic */ C3105t(int i10, y0 y0Var) {
        this.f35562b = i10;
        this.f35563c = y0Var;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = this.f35562b;
        Object obj2 = this.f35563c;
        switch (this.f35561a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i11 = ChildAccountCreationQuestionsFragment.f43347f;
                ((ChildAccountCreationQuestionsFragment) obj2).z1().setAnswer(i10, it);
                break;
            default:
                y0.a layout = (y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                y0 y0Var = (y0) obj2;
                y0.a.k(layout, y0Var, (int) ((i10 - y0Var.f65019a) * 0.5f), (int) ((i10 - y0Var.f65020b) * 0.5f));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3105t(ChildAccountCreationQuestionsFragment childAccountCreationQuestionsFragment, int i10) {
        this.f35563c = childAccountCreationQuestionsFragment;
        this.f35562b = i10;
    }
}
