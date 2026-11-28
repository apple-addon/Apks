package p912v7;

import p170I.C2084W;
import p214K1.C3076h;
import p656g8.C18688a;

/* JADX INFO: renamed from: v7.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23684I {

    /* JADX INFO: renamed from: a */
    public final C18688a f79210a;

    /* JADX INFO: renamed from: b */
    public final C18688a f79211b;

    /* JADX INFO: renamed from: c */
    public final int f79212c;

    public C23684I(C18688a c18688a, C18688a c18688a2, int i10) {
        this.f79210a = c18688a;
        this.f79211b = c18688a2;
        this.f79212c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23684I)) {
            return false;
        }
        C23684I c23684i = (C23684I) obj;
        return this.f79210a.equals(c23684i.f79210a) && this.f79211b.equals(c23684i.f79211b) && this.f79212c == c23684i.f79212c;
    }

    public final int hashCode() {
        return Integer.hashCode(3) + C2084W.m3470a(this.f79212c, (this.f79211b.hashCode() + (this.f79210a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "CollectionHeaderSubtitleConfig(oneLine=" + this.f79210a + ", wrapped=" + this.f79211b + ", textAlign=" + C3076h.m4895a(this.f79212c) + ", maxLines=3)";
    }
}
