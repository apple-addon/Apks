package p306Oc;

import java.util.ArrayDeque;
import p622ed.C18276i;

/* JADX INFO: renamed from: Oc.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4459p extends C18276i<C4460q.a<Object>, Object> {
    @Override // p622ed.C18276i
    /* JADX INFO: renamed from: c */
    public final void mo5722c(C4460q.a<Object> aVar, Object obj) {
        C4460q.a<Object> aVar2 = aVar;
        aVar2.getClass();
        ArrayDeque arrayDeque = C4460q.a.f15158d;
        synchronized (arrayDeque) {
            arrayDeque.offer(aVar2);
        }
    }
}
