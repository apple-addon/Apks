package Y;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LY/b;", "Lo1/Y;", "LY/f;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b extends Y<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26500a;

    public b(a aVar) {
        this.f26500a = aVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new f(this.f26500a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((f) cVar).r2(this.f26500a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return l.c(this.f26500a, ((b) obj).f26500a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26500a.hashCode();
    }
}
