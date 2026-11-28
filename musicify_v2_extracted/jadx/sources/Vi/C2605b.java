package Vi;

import com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;
import kotlin.Unit;

/* JADX INFO: renamed from: Vi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2605b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24298c;

    public /* synthetic */ C2605b(Object obj, int i10, Object obj2) {
        this.f24296a = i10;
        this.f24297b = obj;
        this.f24298c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C2611h c2611h;
        switch (this.f24296a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                c0 c0Var = (c0) this.f24297b;
                if (c0Var != null && (c2611h = (C2611h) c0Var.f24301a.get(Integer.valueOf(iIntValue))) != null) {
                    return c2611h;
                }
                if (iIntValue >= 0) {
                    C2611h[] c2611hArr = (C2611h[]) this.f24298c;
                    if (iIntValue < c2611hArr.length) {
                        return c2611hArr[iIntValue];
                    }
                }
                return C2611h.f24315e;
            default:
                ((androidx.lifecycle.H) this.f24297b).removeObserver((AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1) this.f24298c);
                return Unit.f62964a;
        }
    }
}
