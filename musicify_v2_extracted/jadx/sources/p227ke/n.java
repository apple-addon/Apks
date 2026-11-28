package p227ke;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p227ke.k;
import p245le.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<R extends k> extends BasePendingResult<R> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Status f62883n;

    public n(Status status) {
        super((D) null);
        this.f62883n = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R d(Status status) {
        return this.f62883n;
    }
}
