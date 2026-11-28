package p911v6;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1365k;
import p170I.C2084W;

/* JADX INFO: renamed from: v6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23672c {

    /* JADX INFO: renamed from: a */
    public long f79159a;

    /* JADX INFO: renamed from: b */
    public int f79160b;

    /* JADX INFO: renamed from: c */
    public EnumC23673d f79161c;

    /* JADX INFO: renamed from: d */
    public List<Long> f79162d;

    /* JADX INFO: renamed from: e */
    public List<Long> f79163e;

    /* JADX INFO: renamed from: f */
    public long f79164f;

    public C23672c() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23672c)) {
            return false;
        }
        C23672c c23672c = (C23672c) obj;
        return this.f79159a == c23672c.f79159a && this.f79160b == c23672c.f79160b && this.f79161c == c23672c.f79161c && C19981l.m26521c(this.f79162d, c23672c.f79162d) && C19981l.m26521c(this.f79163e, c23672c.f79163e) && this.f79164f == c23672c.f79164f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f79164f) + C1363i.m2293d(C1363i.m2293d((this.f79161c.hashCode() + C2084W.m3470a(this.f79160b, Long.hashCode(this.f79159a) * 31, 31)) * 31, 31, this.f79162d), 31, this.f79163e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryEntityChangedEvent(entityPid=");
        sb2.append(this.f79159a);
        sb2.append(", contentType=");
        sb2.append(this.f79160b);
        sb2.append(", playlistEventType=");
        sb2.append(this.f79161c);
        sb2.append(", added=");
        sb2.append(this.f79162d);
        sb2.append(", removed=");
        sb2.append(this.f79163e);
        sb2.append(", entityNewPid=");
        return C1365k.m2298b(this.f79164f, ")", sb2);
    }
}
