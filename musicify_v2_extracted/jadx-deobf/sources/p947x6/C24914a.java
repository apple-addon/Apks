package p947x6;

import com.apple.android.medialibrary.results.SVMediaError;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: x6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24914a {

    /* JADX INFO: renamed from: a */
    public final SVMediaError f84854a;

    /* JADX INFO: renamed from: c */
    public long f84856c;

    /* JADX INFO: renamed from: d */
    public long f84857d;

    /* JADX INFO: renamed from: f */
    public int f84859f;

    /* JADX INFO: renamed from: b */
    public String f84855b = "";

    /* JADX INFO: renamed from: e */
    public final EnumC24915b f84858e = EnumC24915b.UKNOWN;

    public C24914a(SVMediaError sVMediaError) {
        this.f84854a = sVMediaError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C24914a) && C19981l.m26521c(this.f84854a, ((C24914a) obj).f84854a);
    }

    public final int hashCode() {
        return this.f84854a.hashCode();
    }

    public final String toString() {
        return "CollaborationEvent(error=" + this.f84854a + ")";
    }
}
