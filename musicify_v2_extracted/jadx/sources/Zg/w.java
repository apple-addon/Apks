package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2819k f28572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f28573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2810b f28574c;

    public w(EnumC2819k eventType, D d10, C2810b c2810b) {
        kotlin.jvm.internal.l.g(eventType, "eventType");
        this.f28572a = eventType;
        this.f28573b = d10;
        this.f28574c = c2810b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f28572a == wVar.f28572a && kotlin.jvm.internal.l.c(this.f28573b, wVar.f28573b) && kotlin.jvm.internal.l.c(this.f28574c, wVar.f28574c);
    }

    public final int hashCode() {
        return this.f28574c.hashCode() + ((this.f28573b.hashCode() + (this.f28572a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + this.f28572a + ", sessionData=" + this.f28573b + ", applicationInfo=" + this.f28574c + ')';
    }
}
