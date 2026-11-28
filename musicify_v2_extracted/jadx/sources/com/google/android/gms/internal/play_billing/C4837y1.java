package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4837y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1 f54178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4750c1 f54179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile U0 f54180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile L1 f54181d;

    public C4837y1(L1 l10) {
        if (l10 == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f54181d = l10;
        this.f54178a = l10.k();
        C4750c1 c4750c1 = C4750c1.f54086b;
        int i10 = M0.f53976a;
        this.f54179b = C4750c1.f54086b;
        this.f54180c = null;
    }

    public final L1 a() {
        try {
            return this.f54181d;
        } catch (B1 unused) {
            C4750c1 c4750c1 = C4750c1.f54086b;
            return this.f54178a;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4837y1)) {
            return a().equals(obj);
        }
        C4837y1 c4837y1 = (C4837y1) obj;
        if (this.f54180c == null || c4837y1.f54180c == null || this.f54179b != c4837y1.f54179b || !this.f54180c.equals(c4837y1.f54180c)) {
            return a().equals(c4837y1.a());
        }
        return true;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
