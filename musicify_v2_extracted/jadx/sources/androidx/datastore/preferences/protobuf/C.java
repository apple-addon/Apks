package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Q f30605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AbstractC2835h f30606b;

    public final Q a(Q q2) {
        if (this.f30605a == null) {
            synchronized (this) {
                if (this.f30605a == null) {
                    try {
                        this.f30605a = q2;
                        this.f30606b = AbstractC2835h.f30667b;
                    } catch (C2852z unused) {
                        this.f30605a = q2;
                        this.f30606b = AbstractC2835h.f30667b;
                    }
                }
            }
        }
        return this.f30605a;
    }

    public final AbstractC2835h b() {
        if (this.f30606b != null) {
            return this.f30606b;
        }
        synchronized (this) {
            try {
                if (this.f30606b != null) {
                    return this.f30606b;
                }
                if (this.f30605a == null) {
                    this.f30606b = AbstractC2835h.f30667b;
                } else {
                    this.f30606b = this.f30605a.toByteString();
                }
                return this.f30606b;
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
        Q q2 = this.f30605a;
        Q q10 = c10.f30605a;
        if (q2 == null && q10 == null) {
            return b().equals(c10.b());
        }
        if (q2 == null || q10 == null) {
            return q2 != null ? q2.equals(c10.a(q2.a())) : a(q10.a()).equals(q10);
        }
        return q2.equals(q10);
    }

    public int hashCode() {
        return 1;
    }
}
