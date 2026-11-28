package p361R4;

import com.apple.android.music.applecurator.AppleCuratorViewModel;
import com.apple.android.music.browse.C10649m;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0952L;
import p170I.C2089Y0;
import p803oi.InterfaceC21222a;
import p865s3.C23017c;
import sb.C23150d;
import sb.C23151e;
import sb.C23152f;
import sb.C23153g;

/* JADX INFO: renamed from: R4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5005b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17061a;

    public /* synthetic */ C5005b(int i10) {
        this.f17061a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17061a) {
            case 0:
                C23017c c23017c = new C23017c();
                c23017c.m29349a(C19965G.f64588a.mo26494b(C5006c.a.class), new C2089Y0(2));
                return c23017c.m29350b();
            case 1:
                return Unit.f64582a;
            case 2:
                return AppleCuratorViewModel.epoxyBundle_delegate$lambda$0();
            case 3:
                C10649m c10649m = C10649m.f39549a;
                C10649m.f39550b.setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 4:
                C23150d.b impl = C23150d.f77308a;
                C19981l.m26525g(impl, "impl");
                if (impl == C23150d.b.AndroidAsync) {
                    return new C23151e();
                }
                return impl == C23150d.b.Ktor ? new C23152f() : new C23153g();
            default:
                return C0558f.m1093h(new C0952L(7, 0L, (String) null));
        }
    }
}
