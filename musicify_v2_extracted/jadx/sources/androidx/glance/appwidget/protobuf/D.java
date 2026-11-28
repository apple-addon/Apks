package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile S f31225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AbstractC2886i f31226b;

    public final S a(S s10) {
        if (this.f31225a == null) {
            synchronized (this) {
                if (this.f31225a == null) {
                    try {
                        this.f31225a = s10;
                        this.f31226b = AbstractC2886i.f31288b;
                    } catch (A unused) {
                        this.f31225a = s10;
                        this.f31226b = AbstractC2886i.f31288b;
                    }
                }
            }
        }
        return this.f31225a;
    }

    public final AbstractC2886i b() {
        if (this.f31226b != null) {
            return this.f31226b;
        }
        synchronized (this) {
            try {
                if (this.f31226b != null) {
                    return this.f31226b;
                }
                if (this.f31225a == null) {
                    this.f31226b = AbstractC2886i.f31288b;
                } else {
                    this.f31226b = this.f31225a.toByteString();
                }
                return this.f31226b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        S s10 = this.f31225a;
        S s11 = d10.f31225a;
        if (s10 == null && s11 == null) {
            return b().equals(d10.b());
        }
        if (s10 == null || s11 == null) {
            return s10 != null ? s10.equals(d10.a(s10.a())) : a(s11.a()).equals(s11);
        }
        return s10.equals(s11);
    }

    public int hashCode() {
        return 1;
    }
}
