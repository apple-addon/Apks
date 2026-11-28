package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements k5.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p218k5.c f31503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Bundle f31505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f31506d;

    public V(p218k5.c r2, androidx.lifecycle.g0 r3) {
            r1 = this;
            java.lang.String r0 = "savedStateRegistry"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModelStoreOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f31503a = r2
            F7.f r2 = new F7.f
            r0 = 3
            r2.<init>(r3, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.f31506d = r2
            return
    }

    @Override // k5.c.b
    public final android.os.Bundle a() {
            r6 = this;
            r0 = 0
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            android.os.Bundle r1 = p352r2.c.a(r1)
            android.os.Bundle r2 = r6.f31505c
            if (r2 == 0) goto L14
            r1.putAll(r2)
        L14:
            ai.t r2 = r6.f31506d
            java.lang.Object r2 = r2.getValue()
            androidx.lifecycle.SavedStateHandlesVM r2 = (androidx.lifecycle.SavedStateHandlesVM) r2
            java.util.Map r2 = r2.getHandles()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L52
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            androidx.lifecycle.SavedStateHandle r3 = (androidx.lifecycle.SavedStateHandle) r3
            r3.b r3 = r3.f31496b
            r3.a r3 = r3.f74677e
            android.os.Bundle r3 = r3.a()
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L28
            p218k5.f.b(r1, r4, r3)
            goto L28
        L52:
            r6.f31504b = r0
            return r1
    }

    public final void b() {
            r3 = this;
            boolean r0 = r3.f31504b
            if (r0 != 0) goto L32
            k5.c r0 = r3.f31503a
            java.lang.String r1 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            android.os.Bundle r0 = r0.a(r1)
            r1 = 0
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            android.os.Bundle r1 = p352r2.c.a(r1)
            android.os.Bundle r2 = r3.f31505c
            if (r2 == 0) goto L20
            r1.putAll(r2)
        L20:
            if (r0 == 0) goto L25
            r1.putAll(r0)
        L25:
            r3.f31505c = r1
            r0 = 1
            r3.f31504b = r0
            ai.t r3 = r3.f31506d
            java.lang.Object r3 = r3.getValue()
            androidx.lifecycle.SavedStateHandlesVM r3 = (androidx.lifecycle.SavedStateHandlesVM) r3
        L32:
            return
    }
}
