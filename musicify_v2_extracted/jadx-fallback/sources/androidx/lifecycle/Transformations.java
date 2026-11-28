package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Transformations {
    public static final androidx.lifecycle.MediatorLiveData a(androidx.lifecycle.H r3, p308oi.l r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3.isInitialized()
            if (r0 == 0) goto L19
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            java.lang.Object r1 = r3.getValue()
            java.lang.Object r1 = r4.invoke(r1)
            r0.<init>(r1)
            goto L1e
        L19:
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
        L1e:
            I.G0 r1 = new I.G0
            r2 = 1
            r1.<init>(r0, r2, r4)
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r4 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r0.addSource(r3, r4)
            return r0
    }

    public static final androidx.lifecycle.MediatorLiveData b(androidx.lifecycle.H r3, p308oi.l r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            boolean r1 = r3.isInitialized()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r3.getValue()
            java.lang.Object r1 = r4.invoke(r1)
            androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
            if (r1 == 0) goto L2c
            boolean r2 = r1.isInitialized()
            if (r2 == 0) goto L2c
            androidx.lifecycle.MediatorLiveData r2 = new androidx.lifecycle.MediatorLiveData
            java.lang.Object r1 = r1.getValue()
            r2.<init>(r1)
            goto L37
        L2c:
            androidx.lifecycle.MediatorLiveData r2 = new androidx.lifecycle.MediatorLiveData
            r2.<init>()
            goto L37
        L32:
            androidx.lifecycle.MediatorLiveData r2 = new androidx.lifecycle.MediatorLiveData
            r2.<init>()
        L37:
            androidx.lifecycle.a0 r1 = new androidx.lifecycle.a0
            r1.<init>(r4, r0, r2)
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r4 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r2.addSource(r3, r4)
            return r2
    }
}
