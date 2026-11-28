package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f34099b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.NetworkRequest f34100a;

    static {
            java.lang.String r0 = "NetworkRequestCompat"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public h() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public h(android.net.NetworkRequest r1) {
            r0 = this;
            r0.<init>()
            r0.f34100a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof androidx.work.impl.utils.h
            if (r0 != 0) goto L8
            goto L14
        L8:
            androidx.work.impl.utils.h r2 = (androidx.work.impl.utils.h) r2
            android.net.NetworkRequest r1 = r1.f34100a
            android.net.NetworkRequest r2 = r2.f34100a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            android.net.NetworkRequest r0 = r0.f34100a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "NetworkRequestCompat(wrapped="
            r0.<init>(r1)
            android.net.NetworkRequest r2 = r2.f34100a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
