package S1;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19029b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(Object obj, int i10) {
        super(1);
        this.f19028a = i10;
        this.f19029b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19028a) {
            case 0:
                p308oi.a aVar = (p308oi.a) obj;
                L l = (L) this.f19029b;
                Handler handler = l.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.invoke();
                } else {
                    Handler handler2 = l.getHandler();
                    if (handler2 != null) {
                        handler2.post(new N(aVar, 0));
                    }
                }
                break;
            default:
                U1.H.a((p447w1.L) obj, (U1.F) this.f19029b);
                break;
        }
        return Unit.f62964a;
    }
}
