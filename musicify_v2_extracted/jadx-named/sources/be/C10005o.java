package be;

import java.util.Arrays;
import ne.C20854l;

/* JADX INFO: renamed from: be.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10005o {

    /* JADX INFO: renamed from: a */
    public final long f36612a;

    public /* synthetic */ C10005o(long j10) {
        this.f36612a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10005o) {
            return this.f36612a == ((C10005o) obj).f36612a && C20854l.m27418a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f36612a), 0, Boolean.FALSE, null});
    }
}
