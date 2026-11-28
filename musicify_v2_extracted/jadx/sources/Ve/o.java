package Ve;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<T> implements g, InterfaceC2603f, InterfaceC2601d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24190a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f24192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Exception f24196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24197h;

    public o(int i10, F f10) {
        this.f24191b = i10;
        this.f24192c = f10;
    }

    public final void a() {
        int i10 = this.f24193d + this.f24194e + this.f24195f;
        int i11 = this.f24191b;
        if (i10 == i11) {
            Exception exc = this.f24196g;
            F f10 = this.f24192c;
            if (exc == null) {
                if (this.f24197h) {
                    f10.u();
                    return;
                } else {
                    f10.r(null);
                    return;
                }
            }
            int i12 = this.f24194e;
            int length = String.valueOf(i12).length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + length + 8 + 24);
            sb2.append(i12);
            sb2.append(" out of ");
            sb2.append(i11);
            sb2.append(" underlying tasks failed");
            f10.t(new ExecutionException(sb2.toString(), this.f24196g));
        }
    }

    @Override // Ve.InterfaceC2601d
    public final void onCanceled() {
        synchronized (this.f24190a) {
            this.f24195f++;
            this.f24197h = true;
            a();
        }
    }

    @Override // Ve.InterfaceC2603f
    public final void onFailure(Exception exc) {
        synchronized (this.f24190a) {
            this.f24194e++;
            this.f24196g = exc;
            a();
        }
    }

    @Override // Ve.g
    public final void onSuccess(T t9) {
        synchronized (this.f24190a) {
            this.f24193d++;
            a();
        }
    }
}
