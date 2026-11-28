package p434v6;

import F9.i;
import F9.k;
import I.W;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f77402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f77404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Long> f77405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Long> f77406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f77407f;

    public c() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f77402a == cVar.f77402a && this.f77403b == cVar.f77403b && this.f77404c == cVar.f77404c && l.c(this.f77405d, cVar.f77405d) && l.c(this.f77406e, cVar.f77406e) && this.f77407f == cVar.f77407f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f77407f) + i.d(i.d((this.f77404c.hashCode() + W.a(this.f77403b, Long.hashCode(this.f77402a) * 31, 31)) * 31, 31, this.f77405d), 31, this.f77406e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryEntityChangedEvent(entityPid=");
        sb2.append(this.f77402a);
        sb2.append(", contentType=");
        sb2.append(this.f77403b);
        sb2.append(", playlistEventType=");
        sb2.append(this.f77404c);
        sb2.append(", added=");
        sb2.append(this.f77405d);
        sb2.append(", removed=");
        sb2.append(this.f77406e);
        sb2.append(", entityNewPid=");
        return k.b(this.f77407f, ")", sb2);
    }
}
