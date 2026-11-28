package p245le;

import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p016ae.l;
import p227ke.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f64419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f64420b;

    public f0(r rVar, l lVar) {
        this.f64419a = lVar;
        Objects.requireNonNull(rVar);
        this.f64420b = rVar;
    }

    @Override // ke.h.a
    public final void a(Status status) {
        this.f64420b.f64451a.remove(this.f64419a);
    }
}
