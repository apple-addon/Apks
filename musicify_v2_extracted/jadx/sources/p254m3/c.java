package p254m3;

import V0.C2558y;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65082a;

    public c(long j10) {
        this.f65082a = j10;
    }

    @Override // p254m3.a
    public final long a(Context context) {
        return this.f65082a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C2558y.c(this.f65082a, ((c) obj).f65082a);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f65082a);
    }

    public final String toString() {
        return "FixedColorProvider(color=" + ((Object) C2558y.i(this.f65082a)) + ')';
    }
}
