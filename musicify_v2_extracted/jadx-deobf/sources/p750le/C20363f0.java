package p750le;

import ae.AbstractC8502l;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import ke.AbstractC19927h;

/* JADX INFO: renamed from: le.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20363f0 implements AbstractC19927h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC8502l f66063a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20378r f66064b;

    public C20363f0(C20378r c20378r, AbstractC8502l abstractC8502l) {
        this.f66063a = abstractC8502l;
        Objects.requireNonNull(c20378r);
        this.f66064b = c20378r;
    }

    @Override // ke.AbstractC19927h.a
    /* JADX INFO: renamed from: a */
    public final void mo26405a(Status status) {
        this.f66064b.f66095a.remove(this.f66063a);
    }
}
