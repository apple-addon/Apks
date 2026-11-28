package p082de;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
import java.util.Objects;
import p146ge.p;
import p146ge.r;
import p227ke.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class D extends BasePendingResult {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B f56747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f56748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C4929h f56749p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C4929h c4929h, boolean z10) {
        super((p245le.D) null);
        Objects.requireNonNull(c4929h);
        this.f56749p = c4929h;
        this.f56748o = z10;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ k d(Status status) {
        return new C(this, status);
    }

    public abstract void l() throws p;

    public final r m() {
        if (this.f56747n == null) {
            this.f56747n = new B(this);
        }
        return this.f56747n;
    }

    public final void n() {
        if (!this.f56748o) {
            C4929h c4929h = this.f56749p;
            Iterator it = c4929h.f56839h.iterator();
            while (it.hasNext()) {
                ((C4929h.b) it.next()).d();
            }
            Iterator it2 = c4929h.f56840j.iterator();
            while (it2.hasNext()) {
                ((C4929h.a) it2.next()).onSendingRemoteMediaRequest();
            }
        }
        try {
            synchronized (this.f56749p.f56832a) {
                l();
            }
        } catch (p unused) {
            a(new C(this, new Status(2100, null, null, null)));
        }
    }
}
