package p875t2;

import java.util.ArrayList;
import p108F.C1202b0;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: t2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23257j implements InterfaceC24286a<C23258k.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77586a;

    public C23257j(String str) {
        this.f77586a = str;
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(C23258k.a aVar) {
        C23258k.a aVar2 = aVar;
        synchronized (C23258k.f77589c) {
            try {
                C1202b0<String, ArrayList<InterfaceC24286a<C23258k.a>>> c1202b0 = C23258k.f77590d;
                ArrayList<InterfaceC24286a<C23258k.a>> arrayList = c1202b0.get(this.f77586a);
                if (arrayList == null) {
                    return;
                }
                c1202b0.remove(this.f77586a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
