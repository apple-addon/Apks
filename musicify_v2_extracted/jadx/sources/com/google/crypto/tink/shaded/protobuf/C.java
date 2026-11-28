package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile P f55378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AbstractC4857h f55379b;

    static {
        C4864o.a();
    }

    public final P a(P p8) {
        if (this.f55378a == null) {
            synchronized (this) {
                if (this.f55378a == null) {
                    try {
                        this.f55378a = p8;
                        this.f55379b = AbstractC4857h.f55442b;
                    } catch (C4874z unused) {
                        this.f55378a = p8;
                        this.f55379b = AbstractC4857h.f55442b;
                    }
                }
            }
        }
        return this.f55378a;
    }

    public final AbstractC4857h b() {
        if (this.f55379b != null) {
            return this.f55379b;
        }
        synchronized (this) {
            try {
                if (this.f55379b != null) {
                    return this.f55379b;
                }
                if (this.f55378a == null) {
                    this.f55379b = AbstractC4857h.f55442b;
                } else {
                    this.f55379b = this.f55378a.toByteString();
                }
                return this.f55379b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        P p8 = this.f55378a;
        P p10 = c10.f55378a;
        if (p8 == null && p10 == null) {
            return b().equals(c10.b());
        }
        if (p8 == null || p10 == null) {
            return p8 != null ? p8.equals(c10.a(p8.a())) : a(p10.a()).equals(p10);
        }
        return p8.equals(p10);
    }

    public int hashCode() {
        return 1;
    }
}
