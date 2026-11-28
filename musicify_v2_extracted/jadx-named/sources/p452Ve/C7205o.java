package p452Ve;

import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: Ve.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7205o<T> implements InterfaceC7197g, InterfaceC7196f, InterfaceC7194d {

    /* JADX INFO: renamed from: a */
    public final Object f24509a = new Object();

    /* JADX INFO: renamed from: b */
    public final int f24510b;

    /* JADX INFO: renamed from: c */
    public final C7190F f24511c;

    /* JADX INFO: renamed from: d */
    public int f24512d;

    /* JADX INFO: renamed from: e */
    public int f24513e;

    /* JADX INFO: renamed from: f */
    public int f24514f;

    /* JADX INFO: renamed from: g */
    public Exception f24515g;

    /* JADX INFO: renamed from: h */
    public boolean f24516h;

    public C7205o(int i10, C7190F c7190f) {
        this.f24510b = i10;
        this.f24511c = c7190f;
    }

    /* JADX INFO: renamed from: a */
    public final void m9696a() {
        int i10 = this.f24512d + this.f24513e + this.f24514f;
        int i11 = this.f24510b;
        if (i10 == i11) {
            Exception exc = this.f24515g;
            C7190F c7190f = this.f24511c;
            if (exc == null) {
                if (this.f24516h) {
                    c7190f.m9681u();
                    return;
                } else {
                    c7190f.m9678r(null);
                    return;
                }
            }
            int i12 = this.f24513e;
            int length = String.valueOf(i12).length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + length + 8 + 24);
            sb2.append(i12);
            sb2.append(" out of ");
            sb2.append(i11);
            sb2.append(" underlying tasks failed");
            c7190f.m9680t(new ExecutionException(sb2.toString(), this.f24515g));
        }
    }

    @Override // p452Ve.InterfaceC7194d
    public final void onCanceled() {
        synchronized (this.f24509a) {
            this.f24514f++;
            this.f24516h = true;
            m9696a();
        }
    }

    @Override // p452Ve.InterfaceC7196f
    public final void onFailure(Exception exc) {
        synchronized (this.f24509a) {
            this.f24513e++;
            this.f24515g = exc;
            m9696a();
        }
    }

    @Override // p452Ve.InterfaceC7197g
    public final void onSuccess(T t9) {
        synchronized (this.f24509a) {
            this.f24512d++;
            m9696a();
        }
    }
}
