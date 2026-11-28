package p038be;

import java.util.Arrays;
import p283ne.C5537l;

/* JADX INFO: renamed from: be.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3126o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36053a;

    public /* synthetic */ C3126o(long j10) {
        this.f36053a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3126o) {
            return this.f36053a == ((C3126o) obj).f36053a && C5537l.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f36053a), 0, Boolean.FALSE, null});
    }
}
