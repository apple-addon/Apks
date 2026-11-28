package p082de;

import G.b;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import java.util.Objects;
import p146ge.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f56745a;

    public B(D d10) {
        Objects.requireNonNull(d10);
        this.f56745a = d10;
    }

    @Override // p146ge.r
    public final void a(String str, long j10, int i10, b bVar, long j11, long j12) {
        int i11;
        D d10 = this.f56745a;
        try {
            i11 = i10;
            try {
                d10.a(new E(new Status(i11, null, null, null)));
            } catch (IllegalStateException unused) {
                C4929h.f56831x.c("Result already set when calling onRequestCompleted", new Object[0]);
            }
        } catch (IllegalStateException unused2) {
            i11 = i10;
        }
        Iterator it = d10.f56749p.f56840j.iterator();
        while (it.hasNext()) {
            ((C4929h.a) it.next()).zza(str, j10, i11, j11, j12);
            i11 = i10;
        }
    }

    @Override // p146ge.r
    public final void b(String str, long j10, long j11, long j12) {
        D d10 = this.f56745a;
        try {
            d10.a(new C(d10, new Status(2103, null, null, null)));
        } catch (IllegalStateException unused) {
            C4929h.f56831x.c("Result already set when calling onRequestReplaced", new Object[0]);
        }
        Iterator it = d10.f56749p.f56840j.iterator();
        while (it.hasNext()) {
            ((C4929h.a) it.next()).zza(str, j10, 2103, j11, j12);
        }
    }
}
