package p435v7;

import I.W;
import K1.h;
import p140g8.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f77452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f77453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77454c;

    public I(a aVar, a aVar2, int i10) {
        this.f77452a = aVar;
        this.f77453b = aVar2;
        this.f77454c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return this.f77452a.equals(i10.f77452a) && this.f77453b.equals(i10.f77453b) && this.f77454c == i10.f77454c;
    }

    public final int hashCode() {
        return Integer.hashCode(3) + W.a(this.f77454c, (this.f77453b.hashCode() + (this.f77452a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "CollectionHeaderSubtitleConfig(oneLine=" + this.f77452a + ", wrapped=" + this.f77453b + ", textAlign=" + h.a(this.f77454c) + ", maxLines=3)";
    }
}
