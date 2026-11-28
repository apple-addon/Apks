package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class v<T, VH extends androidx.recyclerview.widget.RecyclerView.D> extends androidx.recyclerview.widget.RecyclerView.f<VH> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.recyclerview.widget.C2961e<T> f33600d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.recyclerview.widget.C2961e.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.v f33601a;

        public a(androidx.recyclerview.widget.v r1) {
                r0 = this;
                r0.<init>()
                r0.f33601a = r1
                return
        }

        @Override // androidx.recyclerview.widget.C2961e.a
        public final void a() {
                r0 = this;
                androidx.recyclerview.widget.v r0 = r0.f33601a
                r0.getClass()
                return
        }
    }

    public v(androidx.recyclerview.widget.m.e<T> r7) {
            r6 = this;
            r6.<init>()
            androidx.recyclerview.widget.v$a r0 = new androidx.recyclerview.widget.v$a
            r0.<init>(r6)
            androidx.recyclerview.widget.e r1 = new androidx.recyclerview.widget.e
            androidx.recyclerview.widget.b r2 = new androidx.recyclerview.widget.b
            r2.<init>(r6)
            java.lang.Object r3 = androidx.recyclerview.widget.C2959c.a.f33386a
            monitor-enter(r3)
            java.util.concurrent.ExecutorService r4 = androidx.recyclerview.widget.C2959c.a.f33387b     // Catch: java.lang.Throwable -> L1e
            if (r4 != 0) goto L20
            r4 = 2
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newFixedThreadPool(r4)     // Catch: java.lang.Throwable -> L1e
            androidx.recyclerview.widget.C2959c.a.f33387b = r4     // Catch: java.lang.Throwable -> L1e
            goto L20
        L1e:
            r6 = move-exception
            goto L34
        L20:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            java.util.concurrent.ExecutorService r3 = androidx.recyclerview.widget.C2959c.a.f33387b
            androidx.recyclerview.widget.c r4 = new androidx.recyclerview.widget.c
            r5 = 0
            r4.<init>(r5, r3, r7)
            r1.<init>(r2, r4)
            r6.f33600d = r1
            java.util.concurrent.CopyOnWriteArrayList r6 = r1.f33399d
            r6.add(r0)
            return
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            androidx.recyclerview.widget.e<T> r0 = r0.f33600d
            java.util.List<T> r0 = r0.f33401f
            int r0 = r0.size()
            return r0
    }

    public final T w(int r1) {
            r0 = this;
            androidx.recyclerview.widget.e<T> r0 = r0.f33600d
            java.util.List<T> r0 = r0.f33401f
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    public void x(java.util.List<T> r6) {
            r5 = this;
            androidx.recyclerview.widget.e<T> r5 = r5.f33600d
            int r0 = r5.f33402g
            int r0 = r0 + 1
            r5.f33402g = r0
            java.util.List<T> r1 = r5.f33400e
            if (r6 != r1) goto Ld
            return
        Ld:
            java.util.List<T> r2 = r5.f33401f
            r3 = 0
            androidx.recyclerview.widget.b r4 = r5.f33396a
            if (r6 != 0) goto L26
            int r6 = r1.size()
            r0 = 0
            r5.f33400e = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r5.f33401f = r0
            r4.b(r3, r6)
            r5.a(r2)
            return
        L26:
            if (r1 != 0) goto L3b
            r5.f33400e = r6
            java.util.List r0 = java.util.Collections.unmodifiableList(r6)
            r5.f33401f = r0
            int r6 = r6.size()
            r4.a(r3, r6)
            r5.a(r2)
            return
        L3b:
            androidx.recyclerview.widget.c<T> r2 = r5.f33397b
            java.util.concurrent.Executor r2 = r2.f33384b
            androidx.recyclerview.widget.d r3 = new androidx.recyclerview.widget.d
            r3.<init>(r5, r1, r6, r0)
            r2.execute(r3)
            return
    }
}
