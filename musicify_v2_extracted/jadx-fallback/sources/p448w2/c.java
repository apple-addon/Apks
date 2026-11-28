package p448w2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f80196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80197b;

    public c(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 <= 0) goto La
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.f80196a = r1
            return
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The max pool size must be > 0"
            r0.<init>(r1)
            throw r0
    }

    public T a() {
            r5 = this;
            int r0 = r5.f80197b
            r1 = 0
            if (r0 <= 0) goto L19
            int r0 = r0 + (-1)
            java.lang.Object[] r2 = r5.f80196a
            r3 = r2[r0]
            java.lang.String r4 = "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool"
            kotlin.jvm.internal.l.e(r3, r4)
            r2[r0] = r1
            int r0 = r5.f80197b
            int r0 = r0 + (-1)
            r5.f80197b = r0
            return r3
        L19:
            return r1
    }

    public boolean b(T r7) {
            r6 = this;
            java.lang.String r0 = "instance"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r6.f80197b
            r1 = 0
            r2 = r1
        L9:
            java.lang.Object[] r3 = r6.f80196a
            r4 = 1
            if (r2 >= r0) goto L17
            r5 = r3[r2]
            if (r5 != r7) goto L14
            r0 = r4
            goto L18
        L14:
            int r2 = r2 + 1
            goto L9
        L17:
            r0 = r1
        L18:
            if (r0 != 0) goto L26
            int r0 = r6.f80197b
            int r2 = r3.length
            if (r0 >= r2) goto L25
            r3[r0] = r7
            int r0 = r0 + r4
            r6.f80197b = r0
            return r4
        L25:
            return r1
        L26:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Already in the pool!"
            r6.<init>(r7)
            throw r6
    }
}
