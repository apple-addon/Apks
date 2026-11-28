package Wb;

import H.C1151a;
import V0.C2558y;
import com.apple.android.music.player.C3939j;

/* JADX INFO: renamed from: Wb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2667a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H0.h f24860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3939j f24861c;

    public C2667a() {
        throw null;
    }

    public C2667a(long j10, H0.h hVar, C3939j c3939j) {
        this.f24859a = j10;
        this.f24860b = hVar;
        this.f24861c = c3939j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2667a)) {
            return false;
        }
        C2667a c2667a = (C2667a) obj;
        return C2558y.c(this.f24859a, c2667a.f24859a) && kotlin.jvm.internal.l.c(this.f24860b, c2667a.f24860b) && kotlin.jvm.internal.l.c(this.f24861c, c2667a.f24861c);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return this.f24861c.hashCode() + ((this.f24860b.hashCode() + (Long.hashCode(this.f24859a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = C1151a.h("SwipeAction(background=", C2558y.i(this.f24859a), ", icon=");
        sbH.append(this.f24860b);
        sbH.append(", onClick=");
        sbH.append(this.f24861c);
        sbH.append(")");
        return sbH.toString();
    }
}
