package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f31556a;

    public f0() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f31556a = r0
            return
    }

    public final void a() {
            r2 = this;
            java.util.LinkedHashMap r2 = r2.f31556a
            java.util.Collection r0 = r2.values()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1
            r1.clear$lifecycle_viewmodel()
            goto La
        L1a:
            r2.clear()
            return
    }
}
