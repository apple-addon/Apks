package M5;

import android.annotation.SuppressLint;
import android.net.NetworkRequest;
import android.net.Uri;
import java.util.Set;

/* JADX INFO: renamed from: M5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1645e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1645e f12254j = new C1645e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f12255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.impl.utils.h f12256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set<a> f12263i;

    /* JADX INFO: renamed from: M5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f12264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12265b;

        public a(Uri uri, boolean z10) {
            this.f12264a = uri;
            this.f12265b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!a.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f12264a, aVar.f12264a) && this.f12265b == aVar.f12265b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f12265b) + (this.f12264a.hashCode() * 31);
        }
    }

    public C1645e() {
        s requiredNetworkType = s.NOT_REQUIRED;
        kotlin.jvm.internal.l.g(requiredNetworkType, "requiredNetworkType");
        p042bi.z zVar = p042bi.z.f36260a;
        this.f12256b = new androidx.work.impl.utils.h(null);
        this.f12255a = requiredNetworkType;
        this.f12257c = false;
        this.f12258d = false;
        this.f12259e = false;
        this.f12260f = false;
        this.f12261g = -1L;
        this.f12262h = -1L;
        this.f12263i = zVar;
    }

    public final boolean a() {
        return !this.f12263i.isEmpty();
    }

    @SuppressLint({"NewApi"})
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1645e.class.equals(obj.getClass())) {
            return false;
        }
        C1645e c1645e = (C1645e) obj;
        if (this.f12257c == c1645e.f12257c && this.f12258d == c1645e.f12258d && this.f12259e == c1645e.f12259e && this.f12260f == c1645e.f12260f && this.f12261g == c1645e.f12261g && this.f12262h == c1645e.f12262h && kotlin.jvm.internal.l.c(this.f12256b.f34100a, c1645e.f12256b.f34100a) && this.f12255a == c1645e.f12255a) {
            return kotlin.jvm.internal.l.c(this.f12263i, c1645e.f12263i);
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    public final int hashCode() {
        int iHashCode = ((((((((this.f12255a.hashCode() * 31) + (this.f12257c ? 1 : 0)) * 31) + (this.f12258d ? 1 : 0)) * 31) + (this.f12259e ? 1 : 0)) * 31) + (this.f12260f ? 1 : 0)) * 31;
        long j10 = this.f12261g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f12262h;
        int iHashCode2 = (this.f12263i.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.f12256b.f34100a;
        return iHashCode2 + (networkRequest != null ? networkRequest.hashCode() : 0);
    }

    @SuppressLint({"NewApi"})
    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f12255a + ", requiresCharging=" + this.f12257c + ", requiresDeviceIdle=" + this.f12258d + ", requiresBatteryNotLow=" + this.f12259e + ", requiresStorageNotLow=" + this.f12260f + ", contentTriggerUpdateDelayMillis=" + this.f12261g + ", contentTriggerMaxDelayMillis=" + this.f12262h + ", contentUriTriggers=" + this.f12263i + ", }";
    }

    public C1645e(androidx.work.impl.utils.h hVar, s requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set<a> set) {
        kotlin.jvm.internal.l.g(requiredNetworkType, "requiredNetworkType");
        this.f12256b = hVar;
        this.f12255a = requiredNetworkType;
        this.f12257c = z10;
        this.f12258d = z11;
        this.f12259e = z12;
        this.f12260f = z13;
        this.f12261g = j10;
        this.f12262h = j11;
        this.f12263i = set;
    }

    @SuppressLint({"NewApi"})
    public C1645e(C1645e other) {
        kotlin.jvm.internal.l.g(other, "other");
        this.f12257c = other.f12257c;
        this.f12258d = other.f12258d;
        this.f12256b = other.f12256b;
        this.f12255a = other.f12255a;
        this.f12259e = other.f12259e;
        this.f12260f = other.f12260f;
        this.f12263i = other.f12263i;
        this.f12261g = other.f12261g;
        this.f12262h = other.f12262h;
    }
}
