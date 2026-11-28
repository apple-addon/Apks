package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16997J3 {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC17066T3 f54905a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC17093X2 f54906b;

    /* JADX INFO: renamed from: a */
    public final int m20879a() {
        if (this.f54906b != null) {
            return this.f54906b.mo21383r();
        }
        if (this.f54905a != null) {
            return this.f54905a.mo21326c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC17093X2 m20880b() {
        if (this.f54906b != null) {
            return this.f54906b;
        }
        synchronized (this) {
            try {
                if (this.f54906b != null) {
                    return this.f54906b;
                }
                if (this.f54905a == null) {
                    this.f54906b = AbstractC17093X2.f55096b;
                } else {
                    this.f54906b = this.f54905a.mo21245e();
                }
                return this.f54906b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC17066T3 m20881c(InterfaceC17066T3 interfaceC17066T3) {
        if (this.f54905a == null) {
            synchronized (this) {
                try {
                    if (this.f54905a == null) {
                        try {
                            this.f54905a = interfaceC17066T3;
                            this.f54906b = AbstractC17093X2.f55096b;
                        } catch (C16941B3 unused) {
                            this.f54905a = interfaceC17066T3;
                            this.f54906b = AbstractC17093X2.f55096b;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f54905a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16997J3)) {
            return false;
        }
        C16997J3 c16997j3 = (C16997J3) obj;
        InterfaceC17066T3 interfaceC17066T3 = this.f54905a;
        InterfaceC17066T3 interfaceC17066T4 = c16997j3.f54905a;
        if (interfaceC17066T3 == null && interfaceC17066T4 == null) {
            return m20880b().equals(c16997j3.m20880b());
        }
        if (interfaceC17066T3 == null || interfaceC17066T4 == null) {
            return interfaceC17066T3 != null ? interfaceC17066T3.equals(c16997j3.m20881c(interfaceC17066T3.mo21340a())) : m20881c(interfaceC17066T4.mo21340a()).equals(interfaceC17066T4);
        }
        return interfaceC17066T3.equals(interfaceC17066T4);
    }

    public int hashCode() {
        return 1;
    }
}
