package p195j3;

import androidx.work.b;
import kotlin.Pair;
import p252m1.InterfaceC5472u;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60086a;

    public /* synthetic */ l(int i10) {
        this.f60086a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60086a) {
            case 0:
                ((r) obj).getClass();
                Pair[] pairArr = {new Pair("KEY", ((AbstractC5090j) obj2).f60082a)};
                b.a aVar = new b.a();
                Pair pair = pairArr[0];
                aVar.a(pair.getSecond(), (String) pair.getFirst());
                b bVar = new b(aVar.f34064a);
                b.C0407b.c(bVar);
                return bVar;
            default:
                return Integer.valueOf(((InterfaceC5472u) obj).x(((Integer) obj2).intValue()));
        }
    }
}
