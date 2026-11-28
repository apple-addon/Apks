package Eh;

import Oh.l;
import Rh.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Ah.b, Ah.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f3395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3396b;

    @Override // Ah.c
    public final boolean a(Ah.b bVar) {
        if (!b(bVar)) {
            return false;
        }
        ((l) bVar).dispose();
        return true;
    }

    @Override // Ah.c
    public final boolean b(Ah.b bVar) {
        if (this.f3396b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f3396b) {
                    return false;
                }
                LinkedList linkedList = this.f3395a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ah.c
    public final boolean c(Ah.b bVar) {
        if (!this.f3396b) {
            synchronized (this) {
                try {
                    if (!this.f3396b) {
                        LinkedList linkedList = this.f3395a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f3395a = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // Ah.b
    public final void dispose() {
        if (this.f3396b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f3396b) {
                    return;
                }
                this.f3396b = true;
                LinkedList linkedList = this.f3395a;
                ArrayList arrayList = null;
                this.f3395a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((Ah.b) it.next()).dispose();
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new Bh.a(arrayList);
                    }
                    throw f.c((Throwable) arrayList.get(0));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f3396b;
    }
}
