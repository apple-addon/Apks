package p227ke;

import p227ke.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<R extends p227ke.k> extends com.google.android.gms.common.api.internal.BasePendingResult<R> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.gms.common.api.Status f62883n;

    public n(com.google.android.gms.common.api.Status r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f62883n = r2
            return
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R d(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            com.google.android.gms.common.api.Status r0 = r0.f62883n
            return r0
    }
}
