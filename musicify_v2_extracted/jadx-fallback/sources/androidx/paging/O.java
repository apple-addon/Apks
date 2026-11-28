package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public abstract class O<Key, Value> extends androidx.paging.AbstractC2935h<Key, Value> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key, Value> {
        public abstract void a(java.util.List r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        public abstract void a(java.util.List r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<Key> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Key f32595a;

        public d(java.lang.Object r2) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f32595a = r2
                return
        }
    }

    @Override // androidx.paging.AbstractC2935h
    public final Key b(Value r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot get key by item in pageKeyedDataSource"
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.paging.AbstractC2935h
    public final java.lang.Object e(androidx.paging.AbstractC2935h.e r10, p150gi.c r11) {
            r9 = this;
            T4.D r0 = r10.f32753a
            T4.D r1 = T4.D.REFRESH
            r2 = 1
            if (r0 != r1) goto L27
            androidx.paging.O$c r10 = new androidx.paging.O$c
            r10.<init>()
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r0.<init>(r2, r11)
            r0.s()
            androidx.paging.Q r11 = new androidx.paging.Q
            r11.<init>(r0)
            r9.i(r10, r11)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
        L27:
            K r1 = r10.f32754b
            if (r1 != 0) goto L37
            androidx.paging.h$a r3 = new androidx.paging.h$a
            bi.x r4 = p042bi.x.f36258a
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L37:
            T4.D r3 = T4.D.PREPEND
            if (r0 != r3) goto L5c
            androidx.paging.O$d r10 = new androidx.paging.O$d
            r10.<init>(r1)
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r0.<init>(r2, r11)
            r0.s()
            androidx.paging.P r11 = new androidx.paging.P
            r1 = 0
            r11.<init>(r0, r1)
            r9.h(r10, r11)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
        L5c:
            T4.D r3 = T4.D.APPEND
            if (r0 != r3) goto L80
            androidx.paging.O$d r10 = new androidx.paging.O$d
            r10.<init>(r1)
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r0.<init>(r2, r11)
            r0.s()
            androidx.paging.P r11 = new androidx.paging.P
            r11.<init>(r0, r2)
            r9.g(r10, r11)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
        L80:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported type "
            r11.<init>(r0)
            T4.D r10 = r10.f32753a
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
    }

    public abstract void g(androidx.paging.O.d<Key> r1, androidx.paging.O.a<Key, Value> r2);

    public abstract void h(androidx.paging.O.d<Key> r1, androidx.paging.O.a<Key, Value> r2);

    public abstract void i(androidx.paging.O.c<Key> r1, androidx.paging.O.b<Key, Value> r2);
}
