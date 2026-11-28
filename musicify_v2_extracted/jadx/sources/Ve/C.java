package Ve;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24175a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f24176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24177c;

    public final void a(B b10) {
        synchronized (this.f24175a) {
            try {
                if (this.f24176b == null) {
                    this.f24176b = new ArrayDeque();
                }
                this.f24176b.add(b10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(k kVar) {
        B b10;
        synchronized (this.f24175a) {
            if (this.f24176b != null && !this.f24177c) {
                this.f24177c = true;
                while (true) {
                    synchronized (this.f24175a) {
                        try {
                            b10 = (B) this.f24176b.poll();
                            if (b10 == null) {
                                this.f24177c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    b10.a(kVar);
                }
            }
        }
    }
}
