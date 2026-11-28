package p452Ve;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: Ve.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7187C {

    /* JADX INFO: renamed from: a */
    public final Object f24494a = new Object();

    /* JADX INFO: renamed from: b */
    public ArrayDeque f24495b;

    /* JADX INFO: renamed from: c */
    public boolean f24496c;

    /* JADX INFO: renamed from: a */
    public final void m9659a(InterfaceC7186B interfaceC7186B) {
        synchronized (this.f24494a) {
            try {
                if (this.f24495b == null) {
                    this.f24495b = new ArrayDeque();
                }
                this.f24495b.add(interfaceC7186B);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9660b(AbstractC7201k abstractC7201k) {
        InterfaceC7186B interfaceC7186B;
        synchronized (this.f24494a) {
            if (this.f24495b != null && !this.f24496c) {
                this.f24496c = true;
                while (true) {
                    synchronized (this.f24494a) {
                        try {
                            interfaceC7186B = (InterfaceC7186B) this.f24495b.poll();
                            if (interfaceC7186B == null) {
                                this.f24496c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    interfaceC7186B.mo9658a(abstractC7201k);
                }
            }
        }
    }
}
