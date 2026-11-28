package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9056D {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9070S f31688a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC9094i f31689b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9070S m12383a(InterfaceC9070S interfaceC9070S) {
        if (this.f31688a == null) {
            synchronized (this) {
                if (this.f31688a == null) {
                    try {
                        this.f31688a = interfaceC9070S;
                        this.f31689b = AbstractC9094i.f31752b;
                    } catch (C9053A unused) {
                        this.f31688a = interfaceC9070S;
                        this.f31689b = AbstractC9094i.f31752b;
                    }
                }
            }
        }
        return this.f31688a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC9094i m12384b() {
        if (this.f31689b != null) {
            return this.f31689b;
        }
        synchronized (this) {
            try {
                if (this.f31689b != null) {
                    return this.f31689b;
                }
                if (this.f31688a == null) {
                    this.f31689b = AbstractC9094i.f31752b;
                } else {
                    this.f31689b = this.f31688a.toByteString();
                }
                return this.f31689b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9056D)) {
            return false;
        }
        C9056D c9056d = (C9056D) obj;
        InterfaceC9070S interfaceC9070S = this.f31688a;
        InterfaceC9070S interfaceC9070S2 = c9056d.f31688a;
        if (interfaceC9070S == null && interfaceC9070S2 == null) {
            return m12384b().equals(c9056d.m12384b());
        }
        if (interfaceC9070S == null || interfaceC9070S2 == null) {
            return interfaceC9070S != null ? interfaceC9070S.equals(c9056d.m12383a(interfaceC9070S.mo12411a())) : m12383a(interfaceC9070S2.mo12411a()).equals(interfaceC9070S2);
        }
        return interfaceC9070S.equals(interfaceC9070S2);
    }

    public int hashCode() {
        return 1;
    }
}
