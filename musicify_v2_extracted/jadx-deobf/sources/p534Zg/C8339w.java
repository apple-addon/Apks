package p534Zg;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Zg.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8339w {

    /* JADX INFO: renamed from: a */
    public final EnumC8327k f28979a;

    /* JADX INFO: renamed from: b */
    public final C8308D f28980b;

    /* JADX INFO: renamed from: c */
    public final C8318b f28981c;

    public C8339w(EnumC8327k eventType, C8308D c8308d, C8318b c8318b) {
        C19981l.m26525g(eventType, "eventType");
        this.f28979a = eventType;
        this.f28980b = c8308d;
        this.f28981c = c8318b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8339w)) {
            return false;
        }
        C8339w c8339w = (C8339w) obj;
        return this.f28979a == c8339w.f28979a && C19981l.m26521c(this.f28980b, c8339w.f28980b) && C19981l.m26521c(this.f28981c, c8339w.f28981c);
    }

    public final int hashCode() {
        return this.f28981c.hashCode() + ((this.f28980b.hashCode() + (this.f28979a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + this.f28979a + ", sessionData=" + this.f28980b + ", applicationInfo=" + this.f28981c + ')';
    }
}
