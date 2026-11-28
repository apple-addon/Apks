package Oc;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends p103ed.i<q.a<Object>, Object> {
    @Override // p103ed.i
    public final void c(q.a<Object> aVar, Object obj) {
        q.a<Object> aVar2 = aVar;
        aVar2.getClass();
        ArrayDeque arrayDeque = q.a.f14969d;
        synchronized (arrayDeque) {
            arrayDeque.offer(aVar2);
        }
    }
}
