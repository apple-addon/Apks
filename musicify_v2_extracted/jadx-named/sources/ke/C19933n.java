package ke;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import ke.InterfaceC19930k;
import p750le.C20330D;

/* JADX INFO: renamed from: ke.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19933n<R extends InterfaceC19930k> extends BasePendingResult<R> {

    /* JADX INFO: renamed from: n */
    public final Status f64499n;

    public C19933n(Status status) {
        super((C20330D) null);
        this.f64499n = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: d */
    public final R mo11018d(Status status) {
        return this.f64499n;
    }
}
