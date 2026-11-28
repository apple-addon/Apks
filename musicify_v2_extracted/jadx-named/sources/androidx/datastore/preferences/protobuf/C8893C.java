package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8893C {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC8907Q f31059a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC8930h f31060b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8907Q m11722a(InterfaceC8907Q interfaceC8907Q) {
        if (this.f31059a == null) {
            synchronized (this) {
                if (this.f31059a == null) {
                    try {
                        this.f31059a = interfaceC8907Q;
                        this.f31060b = AbstractC8930h.f31122b;
                    } catch (C8960z unused) {
                        this.f31059a = interfaceC8907Q;
                        this.f31060b = AbstractC8930h.f31122b;
                    }
                }
            }
        }
        return this.f31059a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8930h m11723b() {
        if (this.f31060b != null) {
            return this.f31060b;
        }
        synchronized (this) {
            try {
                if (this.f31060b != null) {
                    return this.f31060b;
                }
                if (this.f31059a == null) {
                    this.f31060b = AbstractC8930h.f31122b;
                } else {
                    this.f31060b = this.f31059a.toByteString();
                }
                return this.f31060b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8893C)) {
            return false;
        }
        C8893C c8893c = (C8893C) obj;
        InterfaceC8907Q interfaceC8907Q = this.f31059a;
        InterfaceC8907Q interfaceC8907Q2 = c8893c.f31059a;
        if (interfaceC8907Q == null && interfaceC8907Q2 == null) {
            return m11723b().equals(c8893c.m11723b());
        }
        if (interfaceC8907Q == null || interfaceC8907Q2 == null) {
            return interfaceC8907Q != null ? interfaceC8907Q.equals(c8893c.m11722a(interfaceC8907Q.mo11753a())) : m11722a(interfaceC8907Q2.mo11753a()).equals(interfaceC8907Q2);
        }
        return interfaceC8907Q.equals(interfaceC8907Q2);
    }

    public int hashCode() {
        return 1;
    }
}
