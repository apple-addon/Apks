package S9;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f19202c;

    public e() {
        this(null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.c(this.f19200a, eVar.f19200a) && l.c(this.f19201b, eVar.f19201b) && l.c(this.f19202c, eVar.f19202c);
    }

    public final int hashCode() {
        String str = this.f19200a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f19201b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f19202c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SDKAppAuthorizationsData(id=" + this.f19200a + ", name=" + this.f19201b + ", created=" + this.f19202c + ")";
    }

    public e(String str, String str2, Long l) {
        this.f19200a = str;
        this.f19201b = str2;
        this.f19202c = l;
    }
}
