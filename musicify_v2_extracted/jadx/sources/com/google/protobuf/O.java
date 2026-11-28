package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC4890h f55797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4919x f55798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile InterfaceC4889g0 f55799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile AbstractC4890h f55800d;

    static {
        C4919x.a();
    }

    public final InterfaceC4889g0 a(InterfaceC4889g0 interfaceC4889g0) {
        if (this.f55799c == null) {
            synchronized (this) {
                if (this.f55799c == null) {
                    try {
                        if (this.f55797a != null) {
                            this.f55799c = interfaceC4889g0.getParserForType().parseFrom(this.f55797a, this.f55798b);
                            this.f55800d = this.f55797a;
                        } else {
                            this.f55799c = interfaceC4889g0;
                            this.f55800d = AbstractC4890h.f55854b;
                        }
                    } catch (L unused) {
                        this.f55799c = interfaceC4889g0;
                        this.f55800d = AbstractC4890h.f55854b;
                    }
                }
            }
        }
        return this.f55799c;
    }

    public final AbstractC4890h b() {
        if (this.f55800d != null) {
            return this.f55800d;
        }
        AbstractC4890h abstractC4890h = this.f55797a;
        if (abstractC4890h != null) {
            return abstractC4890h;
        }
        synchronized (this) {
            try {
                if (this.f55800d != null) {
                    return this.f55800d;
                }
                if (this.f55799c == null) {
                    this.f55800d = AbstractC4890h.f55854b;
                } else {
                    this.f55800d = this.f55799c.toByteString();
                }
                return this.f55800d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o10 = (O) obj;
        InterfaceC4889g0 interfaceC4889g0 = this.f55799c;
        InterfaceC4889g0 interfaceC4889g1 = o10.f55799c;
        if (interfaceC4889g0 == null && interfaceC4889g1 == null) {
            return b().equals(o10.b());
        }
        if (interfaceC4889g0 == null || interfaceC4889g1 == null) {
            return interfaceC4889g0 != null ? interfaceC4889g0.equals(o10.a(interfaceC4889g0.getDefaultInstanceForType())) : a(interfaceC4889g1.getDefaultInstanceForType()).equals(interfaceC4889g1);
        }
        return interfaceC4889g0.equals(interfaceC4889g1);
    }

    public int hashCode() {
        return 1;
    }
}
