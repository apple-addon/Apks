package p114f3;

import G4.C1135c;
import V0.C2558y;
import android.content.Context;
import p254m3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57870b;

    public c(long j10, long j11) {
        this.f57869a = j10;
        this.f57870b = j11;
    }

    @Override // p254m3.a
    public final long a(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32 ? this.f57870b : this.f57869a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return C2558y.c(this.f57869a, cVar.f57869a) && C2558y.c(this.f57870b, cVar.f57870b);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f57870b) + (Long.hashCode(this.f57869a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DayNightColorProvider(day=");
        C1135c.f(this.f57869a, ", night=", sb2);
        sb2.append((Object) C2558y.i(this.f57870b));
        sb2.append(')');
        return sb2.toString();
    }
}
