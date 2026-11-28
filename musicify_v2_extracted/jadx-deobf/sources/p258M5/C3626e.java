package p258M5;

import android.annotation.SuppressLint;
import android.net.NetworkRequest;
import android.net.Uri;
import androidx.work.impl.utils.C9564h;
import bi.C10087z;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: M5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3626e {

    /* JADX INFO: renamed from: j */
    public static final C3626e f12406j = new C3626e();

    /* JADX INFO: renamed from: a */
    public final EnumC3640s f12407a;

    /* JADX INFO: renamed from: b */
    public final C9564h f12408b;

    /* JADX INFO: renamed from: c */
    public final boolean f12409c;

    /* JADX INFO: renamed from: d */
    public final boolean f12410d;

    /* JADX INFO: renamed from: e */
    public final boolean f12411e;

    /* JADX INFO: renamed from: f */
    public final boolean f12412f;

    /* JADX INFO: renamed from: g */
    public final long f12413g;

    /* JADX INFO: renamed from: h */
    public final long f12414h;

    /* JADX INFO: renamed from: i */
    public final Set<a> f12415i;

    /* JADX INFO: renamed from: M5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Uri f12416a;

        /* JADX INFO: renamed from: b */
        public final boolean f12417b;

        public a(Uri uri, boolean z10) {
            this.f12416a = uri;
            this.f12417b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!a.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            a aVar = (a) obj;
            return C19981l.m26521c(this.f12416a, aVar.f12416a) && this.f12417b == aVar.f12417b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f12417b) + (this.f12416a.hashCode() * 31);
        }
    }

    public C3626e() {
        EnumC3640s requiredNetworkType = EnumC3640s.NOT_REQUIRED;
        C19981l.m26525g(requiredNetworkType, "requiredNetworkType");
        C10087z c10087z = C10087z.f36821a;
        this.f12408b = new C9564h(null);
        this.f12407a = requiredNetworkType;
        this.f12409c = false;
        this.f12410d = false;
        this.f12411e = false;
        this.f12412f = false;
        this.f12413g = -1L;
        this.f12414h = -1L;
        this.f12415i = c10087z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5639a() {
        return !this.f12415i.isEmpty();
    }

    @SuppressLint({"NewApi"})
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C3626e.class.equals(obj.getClass())) {
            return false;
        }
        C3626e c3626e = (C3626e) obj;
        if (this.f12409c == c3626e.f12409c && this.f12410d == c3626e.f12410d && this.f12411e == c3626e.f12411e && this.f12412f == c3626e.f12412f && this.f12413g == c3626e.f12413g && this.f12414h == c3626e.f12414h && C19981l.m26521c(this.f12408b.f34621a, c3626e.f12408b.f34621a) && this.f12407a == c3626e.f12407a) {
            return C19981l.m26521c(this.f12415i, c3626e.f12415i);
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    public final int hashCode() {
        int iHashCode = ((((((((this.f12407a.hashCode() * 31) + (this.f12409c ? 1 : 0)) * 31) + (this.f12410d ? 1 : 0)) * 31) + (this.f12411e ? 1 : 0)) * 31) + (this.f12412f ? 1 : 0)) * 31;
        long j10 = this.f12413g;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f12414h;
        int iHashCode2 = (this.f12415i.hashCode() + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.f12408b.f34621a;
        return iHashCode2 + (networkRequest != null ? networkRequest.hashCode() : 0);
    }

    @SuppressLint({"NewApi"})
    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f12407a + ", requiresCharging=" + this.f12409c + ", requiresDeviceIdle=" + this.f12410d + ", requiresBatteryNotLow=" + this.f12411e + ", requiresStorageNotLow=" + this.f12412f + ", contentTriggerUpdateDelayMillis=" + this.f12413g + ", contentTriggerMaxDelayMillis=" + this.f12414h + ", contentUriTriggers=" + this.f12415i + ", }";
    }

    public C3626e(C9564h c9564h, EnumC3640s requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set<a> set) {
        C19981l.m26525g(requiredNetworkType, "requiredNetworkType");
        this.f12408b = c9564h;
        this.f12407a = requiredNetworkType;
        this.f12409c = z10;
        this.f12410d = z11;
        this.f12411e = z12;
        this.f12412f = z13;
        this.f12413g = j10;
        this.f12414h = j11;
        this.f12415i = set;
    }

    @SuppressLint({"NewApi"})
    public C3626e(C3626e other) {
        C19981l.m26525g(other, "other");
        this.f12409c = other.f12409c;
        this.f12410d = other.f12410d;
        this.f12408b = other.f12408b;
        this.f12407a = other.f12407a;
        this.f12411e = other.f12411e;
        this.f12412f = other.f12412f;
        this.f12415i = other.f12415i;
        this.f12413g = other.f12413g;
        this.f12414h = other.f12414h;
    }
}
