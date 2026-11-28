package p052c6;

import Z5.f;
import Z5.p;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f36599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f36601c;

    public m(p pVar, String str, f fVar) {
        this.f36599a = pVar;
        this.f36600b = str;
        this.f36601c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return l.c(this.f36599a, mVar.f36599a) && l.c(this.f36600b, mVar.f36600b) && this.f36601c == mVar.f36601c;
    }

    public final int hashCode() {
        int iHashCode = this.f36599a.hashCode() * 31;
        String str = this.f36600b;
        return this.f36601c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
