package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17709C {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC17722P f56851a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC17746h f56852b;

    static {
        C17760o.m22927a();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17722P m22599a(InterfaceC17722P interfaceC17722P) {
        if (this.f56851a == null) {
            synchronized (this) {
                if (this.f56851a == null) {
                    try {
                        this.f56851a = interfaceC17722P;
                        this.f56852b = AbstractC17746h.f56916b;
                    } catch (C17777z unused) {
                        this.f56851a = interfaceC17722P;
                        this.f56852b = AbstractC17746h.f56916b;
                    }
                }
            }
        }
        return this.f56851a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC17746h m22600b() {
        if (this.f56852b != null) {
            return this.f56852b;
        }
        synchronized (this) {
            try {
                if (this.f56852b != null) {
                    return this.f56852b;
                }
                if (this.f56851a == null) {
                    this.f56852b = AbstractC17746h.f56916b;
                } else {
                    this.f56852b = this.f56851a.toByteString();
                }
                return this.f56852b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17709C)) {
            return false;
        }
        C17709C c17709c = (C17709C) obj;
        InterfaceC17722P interfaceC17722P = this.f56851a;
        InterfaceC17722P interfaceC17722P2 = c17709c.f56851a;
        if (interfaceC17722P == null && interfaceC17722P2 == null) {
            return m22600b().equals(c17709c.m22600b());
        }
        if (interfaceC17722P == null || interfaceC17722P2 == null) {
            return interfaceC17722P != null ? interfaceC17722P.equals(c17709c.m22599a(interfaceC17722P.mo22630a())) : m22599a(interfaceC17722P2.mo22630a()).equals(interfaceC17722P2);
        }
        return interfaceC17722P.equals(interfaceC17722P2);
    }

    public int hashCode() {
        return 1;
    }
}
