package Y5;

import F.B;
import kotlin.Unit;
import p447w1.H;
import p447w1.L;
import p447w1.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26782b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(Object obj, int i10) {
        super(1);
        this.f26781a = i10;
        this.f26782b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f26781a) {
            case 0:
                L l = (L) obj;
                H.h((String) this.f26782b, l);
                H.n(l, 5);
                return Unit.f62964a;
            default:
                return Boolean.valueOf(((B) this.f26782b).a(((y) obj).f80192g));
        }
    }
}
