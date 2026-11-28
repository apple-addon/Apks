package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B%\b\u0016\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\fB\u001d\b\u0017\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0007\"\u00020\r¢\u0006\u0004\b\u0002\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0016\u001a\u00020\u000f2\n\u0010\u0015\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0019J%\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u001a*\u00060\bj\u0002`\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/lifecycle/b0;", "", "<init>", "()V", "LNj/G;", "viewModelScope", "(LNj/G;)V", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(LNj/G;[Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", "([Ljava/io/Closeable;)V", "", "onCleared", "clear$lifecycle_viewmodel", "clear", "", "key", "closeable", "addCloseable", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "(Ljava/lang/AutoCloseable;)V", "(Ljava/io/Closeable;)V", "T", "getCloseable", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Lu3/c;", "impl", "Lu3/c;", "lifecycle-viewmodel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b0 {
    private final p413u3.c impl;

    public b0() {
            r1 = this;
            r1.<init>()
            u3.c r0 = new u3.c
            r0.<init>()
            r1.impl = r0
            return
    }

    public b0(Nj.G r2) {
            r1 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            u3.c r0 = new u3.c
            r0.<init>(r2)
            r1.impl = r0
            return
    }

    public b0(Nj.G r3, java.lang.AutoCloseable... r4) {
            r2 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            u3.c r0 = new u3.c
            int r1 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.AutoCloseable[] r4 = (java.lang.AutoCloseable[]) r4
            r0.<init>(r3, r4)
            r2.impl = r0
            return
    }

    @p020ai.InterfaceC2824d
    public /* synthetic */ b0(java.io.Closeable... r3) {
            r2 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            u3.c r0 = new u3.c
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.AutoCloseable[] r3 = (java.lang.AutoCloseable[]) r3
            r0.<init>(r3)
            r2.impl = r0
            return
    }

    public b0(java.lang.AutoCloseable... r3) {
            r2 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            u3.c r0 = new u3.c
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.AutoCloseable[] r3 = (java.lang.AutoCloseable[]) r3
            r0.<init>(r3)
            r2.impl = r0
            return
    }

    @p020ai.InterfaceC2824d
    public /* synthetic */ void addCloseable(java.io.Closeable r2) {
            r1 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.l.g(r2, r0)
            u3.c r1 = r1.impl
            if (r1 == 0) goto Lc
            r1.a(r2)
        Lc:
            return
    }

    public void addCloseable(java.lang.AutoCloseable r2) {
            r1 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.l.g(r2, r0)
            u3.c r1 = r1.impl
            if (r1 == 0) goto Lc
            r1.a(r2)
        Lc:
            return
    }

    public final void addCloseable(java.lang.String r2, java.lang.AutoCloseable r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.l.g(r3, r0)
            u3.c r1 = r1.impl
            if (r1 == 0) goto L11
            r1.b(r2, r3)
        L11:
            return
    }

    public final void clear$lifecycle_viewmodel() {
            r4 = this;
            u3.c r0 = r4.impl
            if (r0 == 0) goto L4c
            boolean r1 = r0.f76412d
            if (r1 == 0) goto L9
            goto L4c
        L9:
            r1 = 1
            r0.f76412d = r1
            O2.j r1 = r0.f76409a
            monitor-enter(r1)
            java.util.LinkedHashMap r2 = r0.f76410b     // Catch: java.lang.Throwable -> L29
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L29
        L19:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L29
            p413u3.c.c(r3)     // Catch: java.lang.Throwable -> L29
            goto L19
        L29:
            r4 = move-exception
            goto L4a
        L2b:
            java.util.LinkedHashSet r2 = r0.f76411c     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L29
        L31:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L41
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L29
            p413u3.c.c(r3)     // Catch: java.lang.Throwable -> L29
            goto L31
        L41:
            java.util.LinkedHashSet r0 = r0.f76411c     // Catch: java.lang.Throwable -> L29
            r0.clear()     // Catch: java.lang.Throwable -> L29
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L29
            monitor-exit(r1)
            goto L4c
        L4a:
            monitor-exit(r1)
            throw r4
        L4c:
            r4.onCleared()
            return
    }

    public final <T extends java.lang.AutoCloseable> T getCloseable(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            u3.c r1 = r1.impl
            if (r1 == 0) goto L19
            O2.j r0 = r1.f76409a
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r1.f76410b     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L16
            java.lang.AutoCloseable r1 = (java.lang.AutoCloseable) r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L19:
            r1 = 0
            return r1
    }

    public void onCleared() {
            r0 = this;
            return
    }
}
