package p705j3;

import androidx.work.C9553b;
import kotlin.Pair;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C19285l implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f61656a;

    public /* synthetic */ C19285l(int i10) {
        this.f61656a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f61656a) {
            case 0:
                ((C19291r) obj).getClass();
                Pair[] pairArr = {new Pair("KEY", ((AbstractC19283j) obj2).f61652a)};
                C9553b.a aVar = new C9553b.a();
                Pair pair = pairArr[0];
                aVar.m13928a(pair.getSecond(), (String) pair.getFirst());
                C9553b c9553b = new C9553b(aVar.f34585a);
                C9553b.b.m13932c(c9553b);
                return c9553b;
            default:
                return Integer.valueOf(((InterfaceC20547u) obj).mo27069x(((Integer) obj2).intValue()));
        }
    }
}
