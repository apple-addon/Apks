package Fi;

import Ei.D;
import com.apple.android.music.common.activity.BaseActivity;
import kotlin.Unit;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4442b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f4441a = i10;
        this.f4442b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f4441a) {
            case 0:
                D module = (D) obj;
                kotlin.jvm.internal.l.g(module, "module");
                return module.j().i(p0.INVARIANT, ((Bi.m) this.f4442b).v());
            default:
                P9.a aVar = (P9.a) obj;
                if (aVar == null) {
                    return Unit.f62964a;
                }
                if (aVar.f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE && A.b.g()) {
                    ((BaseActivity) this.f4442b).W0(false);
                }
                return Unit.f62964a;
        }
    }
}
