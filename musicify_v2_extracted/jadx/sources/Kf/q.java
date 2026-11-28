package Kf;

import android.app.Activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f11002a;

    public /* synthetic */ q(Activity activity) {
        this.f11002a = activity;
    }

    @Override // Kf.a
    public final Activity a() {
        return this.f11002a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return this.f11002a.equals(((a) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f11002a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return F9.j.c("AgeSignalsAccessRequest{activity=", this.f11002a.toString(), "}");
    }
}
