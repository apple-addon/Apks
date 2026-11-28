package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F9.q f4134a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList<M6.d> f4135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList<com.apple.android.music.model.CollectionItemView> f4136b;

        public a() {
                r2 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.<init>(r0, r1)
                return
        }

        public a(java.util.ArrayList<M6.d> r1, java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r2) {
                r0 = this;
                r0.<init>()
                r0.f4135a = r1
                r0.f4136b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof F9.q.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                F9.q$a r5 = (F9.q.a) r5
                java.util.ArrayList<M6.d> r1 = r5.f4135a
                java.util.ArrayList<M6.d> r3 = r4.f4135a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r4 = r4.f4136b
                java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r5 = r5.f4136b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.util.ArrayList<M6.d> r0 = r1.f4135a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r1 = r1.f4136b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PinsData(startListOfPinnedItemInfo="
                r0.<init>(r1)
                java.util.ArrayList<M6.d> r1 = r2.f4135a
                r0.append(r1)
                java.lang.String r1 = ", starListOfPinnedCollectionItemViews="
                r0.append(r1)
                java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r2 = r2.f4136b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            F9.q r0 = new F9.q
            r0.<init>()
            F9.q.f4134a = r0
            return
    }

    public static F9.q.a a(int r8, java.util.List r9) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r9 == 0) goto L6c
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r2 = 0
            r3 = r2
        L14:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r9.next()
            int r5 = r3 + 1
            r6 = 0
            if (r3 < 0) goto L68
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r7 = 1
            com.apple.android.music.model.CollectionItemView r4 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r6, r7, r6)
            M6.d r6 = M6.d.a(r4)
            if (r6 == 0) goto L66
            if (r4 == 0) goto L66
            r1.add(r4)
            if (r8 == r7) goto L59
            r7 = 2
            if (r8 == r7) goto L45
            r3 = 3
            if (r8 == r3) goto L3e
            goto L63
        L3e:
            r6.f(r2)
            r6.g(r3)
            goto L63
        L45:
            r6.g(r7)
            int r4 = r4.getPinAction()
            r6.f(r4)
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r4 = r6.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r4 = r4.get()
            r4.setPinNewPosition(r3)
            goto L63
        L59:
            int r3 = r4.getPinAction()
            r6.f(r3)
            r6.g(r7)
        L63:
            r0.add(r6)
        L66:
            r3 = r5
            goto L14
        L68:
            p042bi.o.z()
            throw r6
        L6c:
            F9.q$a r8 = new F9.q$a
            r8.<init>(r0, r1)
            return r8
    }

    public final java.lang.Object b(java.util.ArrayList r11, java.util.List r12, p150gi.c r13) {
            r10 = this;
            boolean r0 = r13 instanceof F9.r
            if (r0 == 0) goto L13
            r0 = r13
            F9.r r0 = (F9.r) r0
            int r1 = r0.f4139c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4139c = r1
            goto L18
        L13:
            F9.r r0 = new F9.r
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r10 = r0.f4137a
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f4139c
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            p020ai.r.b(r10)
            goto L12f
        L28:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L30:
            p020ai.r.b(r10)
            r11.size()
            r12.size()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r1 = r11.iterator()
        L42:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L83
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r5 = r12
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L60
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L60
            goto L7f
        L60:
            java.util.Iterator r5 = r5.iterator()
        L64:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r5.next()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r6 = r6.getId()
            java.lang.String r7 = r4.getId()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L64
            goto L42
        L7f:
            r10.add(r3)
            goto L42
        L83:
            r11.size()
            r12.size()
            java.util.ArrayList r1 = p042bi.v.O0(r11)
            r1.removeAll(r10)
            r3 = r12
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            r4 = 0
            r5 = r4
            r6 = r5
        L9a:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto Lb2
            int r7 = r6 + 1
            java.lang.Object r8 = r3.next()
            int r8 = r1.indexOf(r8)
            r9 = -1
            if (r8 == r9) goto Lb0
            if (r8 == r6) goto Lb0
            r5 = r2
        Lb0:
            r6 = r7
            goto L9a
        Lb2:
            r10.size()
            boolean r1 = r10.isEmpty()
            if (r1 != 0) goto Lbe
            if (r5 != 0) goto Lbe
            r4 = r2
        Lbe:
            boolean r1 = r10.isEmpty()
            r11.size()
            r12.size()
            r1 = 3
            if (r4 == 0) goto Ld0
            F9.q$a r10 = a(r1, r10)
            goto Lf6
        Ld0:
            if (r5 == 0) goto Lf5
            r11.size()
            r12.size()
            F9.q$a r10 = a(r1, r11)
            java.util.ArrayList<M6.d> r11 = r10.f4135a
            r11.size()
            F9.q$a r12 = a(r2, r12)
            java.util.ArrayList<M6.d> r1 = r12.f4135a
            r1.size()
            r11.addAll(r1)
            java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r11 = r10.f4136b
            java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r12 = r12.f4136b
            r11.addAll(r12)
            goto Lf6
        Lf5:
            r10 = 0
        Lf6:
            if (r10 == 0) goto L105
            java.util.ArrayList<M6.d> r11 = r10.f4135a
            if (r11 == 0) goto L105
            int r11 = r11.size()
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
        L105:
            if (r10 == 0) goto L114
            java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r11 = r10.f4136b
            if (r11 == 0) goto L114
            int r11 = r11.size()
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
        L114:
            if (r10 == 0) goto L143
            com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
            if (r11 == 0) goto L140
            java.util.ArrayList<M6.d> r12 = r10.f4135a
            java.util.ArrayList<com.apple.android.music.model.CollectionItemView> r10 = r10.f4136b
            com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
            zh.m r10 = r11.s(r12, r10)
            r0.f4139c = r2
            java.lang.Object r10 = com.apple.android.music.utils.P0.a(r10, r0)
            if (r10 != r13) goto L12f
            return r13
        L12f:
            java.lang.String r11 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            com.apple.android.medialibrary.results.c r10 = (com.apple.android.medialibrary.results.c) r10
            com.apple.android.medialibrary.results.SVMediaError r10 = r10.f37816a
            com.apple.android.medialibrary.results.SVMediaError$a r10 = r10.code()
            java.util.Objects.toString(r10)
            goto L143
        L140:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L143:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
