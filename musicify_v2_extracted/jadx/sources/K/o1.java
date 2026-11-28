package K;

import kotlin.Unit;
import p252m1.InterfaceC5472u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9753a;

    public /* synthetic */ o1(int i10) {
        this.f9753a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9753a) {
            case 0:
                return Integer.valueOf(((p1) obj2).f9759a.p());
            case 1:
                ((p236l3.a) obj).f25534c = ((Integer) obj2).intValue();
                return Unit.f62964a;
            default:
                return Integer.valueOf(((InterfaceC5472u) obj).o(((Integer) obj2).intValue()));
        }
    }
}
