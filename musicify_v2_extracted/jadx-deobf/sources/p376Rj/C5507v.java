package p376Rj;

import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5507v implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18776a;

    public /* synthetic */ C5507v(int i10) {
        this.f18776a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18776a) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            default:
                String str = (String) obj;
                InterfaceC7616s.b bVar = (InterfaceC7616s.b) obj2;
                if (str.length() == 0) {
                    return bVar.toString();
                }
                return str + ", " + bVar;
        }
    }
}
