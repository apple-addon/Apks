package p472x6;

import com.apple.android.medialibrary.results.SVMediaError;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SVMediaError f83000a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f83002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f83003d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83005f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83001b = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f83004e = b.UKNOWN;

    public a(SVMediaError sVMediaError) {
        this.f83000a = sVMediaError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && l.c(this.f83000a, ((a) obj).f83000a);
    }

    public final int hashCode() {
        return this.f83000a.hashCode();
    }

    public final String toString() {
        return "CollaborationEvent(error=" + this.f83000a + ")";
    }
}
