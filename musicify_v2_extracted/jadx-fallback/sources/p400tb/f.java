package p400tb;

import com.apple.android.music.storeapi.modelprivate.Response;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f<B extends com.apple.android.music.storeapi.modelprivate.Response> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.storeapi.modelprivate.Request f76210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f76211b;

    public f(com.apple.android.music.storeapi.modelprivate.Request r2, B r3) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f76210a = r2
            r1.f76211b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p400tb.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            tb.f r5 = (p400tb.f) r5
            com.apple.android.music.storeapi.modelprivate.Request r1 = r5.f76210a
            com.apple.android.music.storeapi.modelprivate.Request r3 = r4.f76210a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r4.f76211b
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r5.f76211b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            com.apple.android.music.storeapi.modelprivate.Request r0 = r1.f76210a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r1.f76211b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Result(request="
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.Request r1 = r2.f76210a
            r0.append(r1)
            java.lang.String r1 = ", response="
            r0.append(r1)
            B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
