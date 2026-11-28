package p822q0;

import kotlin.jvm.internal.C19981l;
import p539a0.C8364g;
import p539a0.C8365h;

/* JADX INFO: renamed from: q0.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21734C0 {

    /* JADX INFO: renamed from: a */
    public final C8364g f70631a;

    /* JADX INFO: renamed from: b */
    public final C8364g f70632b;

    /* JADX INFO: renamed from: c */
    public final C8364g f70633c;

    public C21734C0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21734C0)) {
            return false;
        }
        C21734C0 c21734c0 = (C21734C0) obj;
        return C19981l.m26521c(this.f70631a, c21734c0.f70631a) && C19981l.m26521c(this.f70632b, c21734c0.f70632b) && C19981l.m26521c(this.f70633c, c21734c0.f70633c);
    }

    public final int hashCode() {
        return this.f70633c.hashCode() + ((this.f70632b.hashCode() + (this.f70631a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.f70631a + ", medium=" + this.f70632b + ", large=" + this.f70633c + ')';
    }

    public C21734C0(int i10) {
        C8364g c8364gM10884a = C8365h.m10884a(4);
        C8364g c8364gM10884a2 = C8365h.m10884a(4);
        C8364g c8364gM10884a3 = C8365h.m10884a(0);
        this.f70631a = c8364gM10884a;
        this.f70632b = c8364gM10884a2;
        this.f70633c = c8364gM10884a3;
    }
}
