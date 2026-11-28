package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f34099b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NetworkRequest f34100a;

    static {
        kotlin.jvm.internal.l.f(M5.r.b("NetworkRequestCompat"), "tagWithPrefix(...)");
    }

    public h() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.l.c(this.f34100a, ((h) obj).f34100a);
    }

    public final int hashCode() {
        NetworkRequest networkRequest = this.f34100a;
        if (networkRequest == null) {
            return 0;
        }
        return networkRequest.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f34100a + ')';
    }

    public h(NetworkRequest networkRequest) {
        this.f34100a = networkRequest;
    }
}
