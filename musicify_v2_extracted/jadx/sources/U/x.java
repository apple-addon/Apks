package U;

import androidx.fragment.app.ActivityC2871t;
import kotlin.Unit;
import p507z1.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21718a;

    public /* synthetic */ x(int i10) {
        this.f21718a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f21718a) {
            case 0:
                return Unit.f62964a;
            case 1:
                kotlin.jvm.internal.l.g((ActivityC2871t) obj, "it");
                Qb.a.f15781a.getClass();
                return Boolean.valueOf(Qb.a.h());
            case 2:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65130g);
            default:
                String str = obj != null ? (String) obj : null;
                kotlin.jvm.internal.l.d(str);
                return new b0(str);
        }
    }
}
