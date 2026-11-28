package p392t2;

import F.b0;
import java.util.ArrayList;
import p448w2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements a<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75849a;

    public j(String str) {
        this.f75849a = str;
    }

    @Override // p448w2.a
    public final void accept(k.a aVar) {
        k.a aVar2 = aVar;
        synchronized (k.f75852c) {
            try {
                b0<String, ArrayList<a<k.a>>> b0Var = k.f75853d;
                ArrayList<a<k.a>> arrayList = b0Var.get(this.f75849a);
                if (arrayList == null) {
                    return;
                }
                b0Var.remove(this.f75849a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
