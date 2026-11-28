package p105Eh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import p017Ah.InterfaceC0136b;
import p017Ah.InterfaceC0137c;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p311Oh.RunnableC4515l;
import p374Rh.C5434f;

/* JADX INFO: renamed from: Eh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1103d implements InterfaceC0136b, InterfaceC0137c {

    /* JADX INFO: renamed from: a */
    public LinkedList f3403a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f3404b;

    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: a */
    public final boolean mo314a(InterfaceC0136b interfaceC0136b) {
        if (!mo315b(interfaceC0136b)) {
            return false;
        }
        ((RunnableC4515l) interfaceC0136b).dispose();
        return true;
    }

    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: b */
    public final boolean mo315b(InterfaceC0136b interfaceC0136b) {
        if (this.f3404b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f3404b) {
                    return false;
                }
                LinkedList linkedList = this.f3403a;
                if (linkedList != null && linkedList.remove(interfaceC0136b)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p017Ah.InterfaceC0137c
    /* JADX INFO: renamed from: c */
    public final boolean mo316c(InterfaceC0136b interfaceC0136b) {
        if (!this.f3404b) {
            synchronized (this) {
                try {
                    if (!this.f3404b) {
                        LinkedList linkedList = this.f3403a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f3403a = linkedList;
                        }
                        linkedList.add(interfaceC0136b);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        interfaceC0136b.dispose();
        return false;
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        if (this.f3404b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f3404b) {
                    return;
                }
                this.f3404b = true;
                LinkedList linkedList = this.f3403a;
                ArrayList arrayList = null;
                this.f3403a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC0136b) it.next()).dispose();
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new C0403a(arrayList);
                    }
                    throw C5434f.m8062c((Throwable) arrayList.get(0));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f3404b;
    }
}
