package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.W6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16673W6 {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC16778i7 f54461a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC16867s6 f54462b;

    /* JADX INFO: renamed from: a */
    public final int m20467a() {
        if (this.f54462b != null) {
            return ((C16858r6) this.f54462b).f54715c.length;
        }
        if (this.f54461a != null) {
            return this.f54461a.mo20417a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC16867s6 m20468b() {
        if (this.f54462b != null) {
            return this.f54462b;
        }
        synchronized (this) {
            try {
                if (this.f54462b != null) {
                    return this.f54462b;
                }
                if (this.f54461a == null) {
                    this.f54462b = AbstractC16867s6.f54726b;
                } else {
                    this.f54462b = this.f54461a.mo20571c();
                }
                return this.f54462b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20469c(InterfaceC16778i7 interfaceC16778i7) {
        if (this.f54461a != null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f54461a != null) {
                    return;
                }
                this.f54461a = interfaceC16778i7;
                this.f54462b = AbstractC16867s6.f54726b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16673W6)) {
            return false;
        }
        C16673W6 c16673w6 = (C16673W6) obj;
        InterfaceC16778i7 interfaceC16778i7 = this.f54461a;
        InterfaceC16778i7 interfaceC16778i8 = c16673w6.f54461a;
        if (interfaceC16778i7 == null && interfaceC16778i8 == null) {
            return m20468b().equals(c16673w6.m20468b());
        }
        if (interfaceC16778i7 != null && interfaceC16778i8 != null) {
            return interfaceC16778i7.equals(interfaceC16778i8);
        }
        if (interfaceC16778i7 != null) {
            c16673w6.m20469c(interfaceC16778i7.mo20425o());
            return interfaceC16778i7.equals(c16673w6.f54461a);
        }
        m20469c(interfaceC16778i8.mo20425o());
        return this.f54461a.equals(interfaceC16778i8);
    }

    public int hashCode() {
        return 1;
    }
}
