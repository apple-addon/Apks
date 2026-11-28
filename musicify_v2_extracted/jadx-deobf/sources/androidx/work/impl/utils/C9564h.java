package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: androidx.work.impl.utils.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9564h {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f34620b = 0;

    /* JADX INFO: renamed from: a */
    public final NetworkRequest f34621a;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("NetworkRequestCompat"), "tagWithPrefix(...)");
    }

    public C9564h() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9564h) && C19981l.m26521c(this.f34621a, ((C9564h) obj).f34621a);
    }

    public final int hashCode() {
        NetworkRequest networkRequest = this.f34621a;
        if (networkRequest == null) {
            return 0;
        }
        return networkRequest.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f34621a + ')';
    }

    public C9564h(NetworkRequest networkRequest) {
        this.f34621a = networkRequest;
    }
}
