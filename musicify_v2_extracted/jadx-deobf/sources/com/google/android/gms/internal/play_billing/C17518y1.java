package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17518y1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17345L1 f55623a;

    /* JADX INFO: renamed from: b */
    public final C17414c1 f55624b;

    /* JADX INFO: renamed from: c */
    public volatile AbstractC17379U0 f55625c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC17345L1 f55626d;

    public C17518y1(InterfaceC17345L1 interfaceC17345L1) {
        if (interfaceC17345L1 == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f55626d = interfaceC17345L1;
        this.f55623a = interfaceC17345L1.mo21866k();
        C17414c1 c17414c1 = C17414c1.f55531b;
        int i10 = C17348M0.f55421a;
        this.f55624b = C17414c1.f55531b;
        this.f55625c = null;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17345L1 m22179a() {
        try {
            return this.f55626d;
        } catch (C17305B1 unused) {
            C17414c1 c17414c1 = C17414c1.f55531b;
            return this.f55623a;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17518y1)) {
            return m22179a().equals(obj);
        }
        C17518y1 c17518y1 = (C17518y1) obj;
        if (this.f55625c == null || c17518y1.f55625c == null || this.f55624b != c17518y1.f55624b || !this.f55625c.equals(c17518y1.f55625c)) {
            return m22179a().equals(c17518y1.m22179a());
        }
        return true;
    }

    public final int hashCode() {
        return m22179a().hashCode();
    }

    public final String toString() {
        return m22179a().toString();
    }
}
