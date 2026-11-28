package U9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f22232d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f22233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f22234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U9.a f22235c;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<U9.d.a> {
        private static final /* synthetic */ U9.d.a[] $VALUES = null;
        public static final U9.d.a SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW = null;
        public static final U9.d.a SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON = null;
        public static final U9.d.a SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES = null;
        private final int delay;

        static {
                U9.d$a r0 = new U9.d$a
                r1 = 1800(0x708, float:2.522E-42)
                java.lang.String r2 = "SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES"
                r3 = 0
                r0.<init>(r2, r3, r1)
                U9.d.a.SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES = r0
                U9.d$a r1 = new U9.d$a
                java.lang.String r2 = "SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON"
                r3 = 1
                r4 = 20
                r1.<init>(r2, r3, r4)
                U9.d.a.SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON = r1
                U9.d$a r2 = new U9.d$a
                java.lang.String r4 = "SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW"
                r5 = 2
                r2.<init>(r4, r5, r3)
                U9.d.a.SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW = r2
                U9.d$a[] r0 = new U9.d.a[]{r0, r1, r2}
                U9.d.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.delay = r3
                return
        }

        public static /* bridge */ /* synthetic */ int a(U9.d.a r0) {
                int r0 = r0.delay
                return r0
        }

        public static U9.d.a valueOf(java.lang.String r1) {
                java.lang.Class<U9.d$a> r0 = U9.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                U9.d$a r1 = (U9.d.a) r1
                return r1
        }

        public static U9.d.a[] values() {
                U9.d$a[] r0 = U9.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                U9.d$a[] r0 = (U9.d.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U9.a f22236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U9.d f22237b;

        public b(U9.d r1, U9.a r2, U9.c r3) {
                r0 = this;
                r0.<init>()
                r0.f22237b = r1
                r0.f22236a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r24 = this;
                r0 = r24
                P8.a r1 = p242la.C5335f0.z()
                com.apple.android.music.foothill.impl.d r1 = r1.a()
                java.lang.String r1 = r1.a()
                U9.a r2 = r0.f22236a
                android.database.sqlite.SQLiteDatabase r3 = r2.getReadableDatabase()
                java.lang.String r4 = r2.f22225b
                r5 = 0
                android.database.Cursor r3 = r3.rawQuery(r4, r5)
                F.a r3 = U9.a.a(r3)
                U9.d r6 = r0.f22237b
                U9.a r0 = r6.f22235c
                long r7 = r0.b()
                java.util.Collection r0 = r3.values()
                F.a$e r0 = (F.C1093a.e) r0
                java.util.ArrayList r9 = new java.util.ArrayList
                F.a r10 = r0.f3581a
                int r10 = r10.f3590c
                r9.<init>(r10)
                java.util.Iterator r0 = r0.iterator()
            L3a:
                boolean r10 = r0.hasNext()
                java.lang.String r12 = "value"
                java.lang.String r13 = "key"
                java.lang.String r14 = "tstm"
                java.lang.String r15 = "plct"
                java.lang.String r5 = "hbpl"
                java.lang.String r11 = "bktm"
                r16 = r0
                java.lang.String r0 = "ordinal"
                r17 = r3
                if (r10 == 0) goto Le4
                java.lang.Object r10 = r16.next()
                U9.b r10 = (U9.b) r10
                java.lang.String r3 = r10.f22227a
                boolean r18 = android.text.TextUtils.isEmpty(r3)
                if (r18 == 0) goto L7f
                java.lang.String r0 = new java.lang.String
                java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
                byte[] r5 = r1.getBytes(r3)
                r10 = 0
                byte[] r5 = android.util.Base64.encode(r5, r10)
                r0.<init>(r5, r3)
                java.lang.String r3 = "BookKeeper reporting found a payload with adamId null or empty the guid is "
                java.lang.String r0 = r3.concat(r0)
                p080dc.c.b(r0)
                r0 = r16
                r3 = r17
            L7d:
                r5 = 0
                goto L3a
            L7f:
                r18 = r7
                long r7 = r10.f22231e
                r20 = r1
                java.util.HashMap r1 = new java.util.HashMap
                r21 = r7
                r7 = 4
                r1.<init>(r7)
                long r7 = r10.f22228b
                java.lang.Long r7 = java.lang.Long.valueOf(r7)
                r1.put(r11, r7)
                boolean r7 = r10.f22229c
                java.lang.String r7 = java.lang.String.valueOf(r7)
                r1.put(r5, r7)
                long r7 = r10.f22230d
                java.lang.String r5 = java.lang.String.valueOf(r7)
                r1.put(r15, r5)
                java.lang.String r5 = java.lang.String.valueOf(r21)
                r1.put(r14, r5)
                java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                r7 = 4
                r5.<init>(r7)
                r5.put(r13, r3)
                java.lang.String r3 = "op"
                java.lang.String r7 = "put"
                r5.put(r3, r7)
                java.lang.String r3 = java.lang.String.valueOf(r21)
                r5.put(r0, r3)
                java.util.logging.Logger r0 = com.apple.android.music.storeapi.bplist.c.f50563a
                com.apple.android.music.storeapi.bplist.a r0 = new com.apple.android.music.storeapi.bplist.a
                r10 = 0
                r0.<init>(r10)
                r0.a(r1)
                byte[] r0 = com.apple.android.music.storeapi.bplist.c.h(r0)
                r5.put(r12, r0)
                r9.add(r5)
                r0 = r16
                r3 = r17
                r7 = r18
                r1 = r20
                goto L7d
            Le4:
                r18 = r7
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r7 = 4
                r1.<init>(r7)
                boolean r3 = r9.isEmpty()
                if (r3 != 0) goto Lf7
                java.lang.String r3 = "ops"
                r1.put(r3, r9)
            Lf7:
                java.lang.String r3 = java.lang.String.valueOf(r18)
                java.lang.String r7 = "version"
                r1.put(r7, r3)
                java.lang.String r3 = "domain"
                java.lang.String r8 = "com.apple.upp"
                r1.put(r3, r8)
                java.lang.String r3 = "conflict-detection"
                r1.put(r3, r0)
                D1.v.e()
                java.util.logging.Logger r0 = com.apple.android.music.storeapi.bplist.c.f50563a
                com.apple.android.music.storeapi.bplist.a r0 = new com.apple.android.music.storeapi.bplist.a
                r10 = 0
                r0.<init>(r10)
                r0.a(r1)
                byte[] r0 = com.apple.android.music.storeapi.bplist.c.h(r0)
                tb.c$a r1 = new tb.c$a
                r1.<init>()
                com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
                r1.e(r3)
                java.lang.String r3 = "kvs-sync.com.apple.upp"
                r1.f76189a = r3
                java.lang.String r3 = "Content-Type"
                java.lang.String r8 = "application/x-plist"
                r1.c(r3, r8)
                P8.a r3 = p242la.C5335f0.z()
                com.apple.android.music.foothill.impl.d r3 = r3.a()
                java.lang.String r3 = r3.a()
                java.lang.String r8 = "guid"
                r1.g(r8, r3)
                kotlin.jvm.internal.l.d(r0)
                r1.b(r0)
                com.apple.android.music.storeapi.modelprivate.Request$Builder r0 = r1.f76198j
                r0.streamMode()
                tb.b r0 = r1.a()
                Nj.T0 r1 = Nj.Y.f13597b
                tb.f r0 = r0.b(r1)
                H1.n.i(r0)
                B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r0.f76211b
                java.io.InputStream r0 = r0.bodyAsInputStream()
                java.util.Map r0 = Pb.e.c(r0)
                boolean r1 = r0.containsKey(r7)
                r8 = -1
                if (r1 == 0) goto L17c
                java.lang.Object r1 = r0.get(r7)
                boolean r3 = r1 instanceof java.lang.Long
                if (r3 == 0) goto L17c
                java.lang.Long r1 = (java.lang.Long) r1
                long r8 = r1.longValue()
            L17c:
                java.lang.String r1 = "status"
                boolean r3 = r0.containsKey(r1)
                if (r3 == 0) goto L191
                java.lang.Object r1 = r0.get(r1)
                boolean r3 = r1 instanceof java.lang.Long
                if (r3 == 0) goto L191
                java.lang.Long r1 = (java.lang.Long) r1
                r1.getClass()
            L191:
                java.lang.String r1 = "peer-ops"
                java.lang.Object r0 = r0.get(r1)
                java.util.Map r0 = (java.util.Map) r0
                r20 = r8
                r8 = 0
                if (r0 == 0) goto L281
                java.lang.String r1 = "puts"
                boolean r3 = r0.containsKey(r1)
                if (r3 == 0) goto L281
                java.lang.Object r0 = r0.get(r1)
                java.util.List r0 = (java.util.List) r0
                if (r0 == 0) goto L281
                java.util.Iterator r1 = r0.iterator()
            L1b3:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L281
                java.lang.Object r0 = r1.next()
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L26d
                boolean r3 = r0.containsKey(r12)     // Catch: java.io.IOException -> L268
                if (r3 == 0) goto L26d
                boolean r3 = r0.containsKey(r13)     // Catch: java.io.IOException -> L268
                if (r3 == 0) goto L26d
                java.lang.Object r3 = r0.get(r13)     // Catch: java.io.IOException -> L268
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.io.IOException -> L268
                U9.b r10 = new U9.b     // Catch: java.io.IOException -> L268
                r10.<init>()     // Catch: java.io.IOException -> L262
                r10.f22227a = r3     // Catch: java.io.IOException -> L262
                r10.f22228b = r8     // Catch: java.io.IOException -> L262
                r3 = 0
                r10.f22229c = r3     // Catch: java.io.IOException -> L25e
                r10.f22230d = r8     // Catch: java.io.IOException -> L262
                r22 = r8
                long r8 = r10.a()     // Catch: java.io.IOException -> L25c
                r10.f22231e = r8     // Catch: java.io.IOException -> L25c
                java.lang.Object r0 = r0.get(r12)     // Catch: java.io.IOException -> L259
                byte[] r0 = (byte[]) r0     // Catch: java.io.IOException -> L259
                com.apple.android.music.storeapi.bplist.a r0 = com.apple.android.music.storeapi.bplist.b.b(r0)     // Catch: java.io.IOException -> L259
                java.util.ArrayList r0 = r0.f50556a     // Catch: java.io.IOException -> L259
                int r3 = r0.size()     // Catch: java.io.IOException -> L259
                if (r3 <= 0) goto L20b
                r3 = 0
                java.lang.Object r8 = r0.get(r3)     // Catch: java.io.IOException -> L220
                boolean r8 = r8 instanceof java.util.Map     // Catch: java.io.IOException -> L220
                if (r8 == 0) goto L20c
                java.lang.Object r0 = r0.get(r3)     // Catch: java.io.IOException -> L220
                java.util.Map r0 = (java.util.Map) r0     // Catch: java.io.IOException -> L220
                goto L20d
            L20b:
                r3 = 0
            L20c:
                r0 = 0
            L20d:
                boolean r8 = r0.containsKey(r11)     // Catch: java.io.IOException -> L220
                if (r8 == 0) goto L222
                java.lang.Object r8 = r0.get(r11)     // Catch: java.io.IOException -> L220
                java.lang.Double r8 = (java.lang.Double) r8     // Catch: java.io.IOException -> L220
                long r8 = r8.longValue()     // Catch: java.io.IOException -> L220
                r10.f22228b = r8     // Catch: java.io.IOException -> L220
                goto L222
            L220:
                r0 = move-exception
                goto L271
            L222:
                boolean r8 = r0.containsKey(r5)     // Catch: java.io.IOException -> L220
                if (r8 == 0) goto L234
                java.lang.Object r8 = r0.get(r5)     // Catch: java.io.IOException -> L220
                java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.io.IOException -> L220
                boolean r8 = r8.booleanValue()     // Catch: java.io.IOException -> L220
                r10.f22229c = r8     // Catch: java.io.IOException -> L220
            L234:
                boolean r8 = r0.containsKey(r15)     // Catch: java.io.IOException -> L220
                if (r8 == 0) goto L246
                java.lang.Object r8 = r0.get(r15)     // Catch: java.io.IOException -> L220
                java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.io.IOException -> L220
                long r8 = r8.longValue()     // Catch: java.io.IOException -> L220
                r10.f22230d = r8     // Catch: java.io.IOException -> L220
            L246:
                boolean r8 = r0.containsKey(r14)     // Catch: java.io.IOException -> L220
                if (r8 == 0) goto L276
                java.lang.Object r0 = r0.get(r14)     // Catch: java.io.IOException -> L220
                java.lang.Double r0 = (java.lang.Double) r0     // Catch: java.io.IOException -> L220
                long r8 = r0.longValue()     // Catch: java.io.IOException -> L220
                r10.f22231e = r8     // Catch: java.io.IOException -> L220
                goto L276
            L259:
                r0 = move-exception
                r3 = 0
                goto L271
            L25c:
                r0 = move-exception
                goto L26b
            L25e:
                r0 = move-exception
                r22 = r8
                goto L266
            L262:
                r0 = move-exception
                r22 = r8
                goto L26b
            L266:
                r10 = 0
                goto L271
            L268:
                r0 = move-exception
                r22 = r8
            L26b:
                r3 = 0
                goto L266
            L26d:
                r22 = r8
                r3 = 0
                goto L275
            L271:
                p080dc.c.c(r0)
                goto L276
            L275:
                r10 = 0
            L276:
                if (r10 == 0) goto L27d
                U9.a r0 = r6.f22235c
                r0.c(r10)
            L27d:
                r8 = r22
                goto L1b3
            L281:
                r22 = r8
                U9.a r0 = r6.f22235c
                int r1 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
                if (r1 <= 0) goto L2b9
                long r5 = r0.b()
                int r1 = (r20 > r5 ? 1 : (r20 == r5 ? 0 : -1))
                if (r1 <= 0) goto L2bc
                java.lang.String r1 = java.lang.String.valueOf(r20)
                android.database.sqlite.SQLiteDatabase r3 = r0.getWritableDatabase()
                r3.beginTransaction()
                android.content.ContentValues r0 = new android.content.ContentValues     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
                r0.<init>()     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
                r0.put(r13, r7)     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
                r0.put(r12, r1)     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
                java.lang.String r1 = "bookkeeperskeyvalue"
                r5 = 0
                r3.replace(r1, r5, r0)     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
                r3.setTransactionSuccessful()     // Catch: java.lang.Exception -> L2b0 java.lang.Throwable -> L2b4
            L2b0:
                r3.endTransaction()
                goto L2bc
            L2b4:
                r0 = move-exception
                r3.endTransaction()
                throw r0
            L2b9:
                r0.getClass()
            L2bc:
                boolean r0 = r17.isEmpty()
                if (r0 != 0) goto L2c6
                int r0 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
                if (r0 <= 0) goto L30a
            L2c6:
                java.util.Set r0 = r17.entrySet()
                F.a$a r0 = (F.C1093a.C0045a) r0
                java.util.Iterator r0 = r0.iterator()
            L2d0:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L30a
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                android.database.sqlite.SQLiteDatabase r3 = r2.getReadableDatabase()
                r5 = 0
                android.database.Cursor r3 = r3.rawQuery(r4, r5)
                F.a r3 = U9.a.a(r3)
                java.lang.Object r6 = r1.getKey()
                java.lang.Object r3 = r3.get(r6)
                if (r3 == 0) goto L303
                java.lang.Object r3 = r1.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r1 = r1.getValue()
                U9.b r1 = (U9.b) r1
                r2.c(r1)
                goto L2d0
            L303:
                java.lang.Object r1 = r1.getKey()
                java.lang.String r1 = (java.lang.String) r1
                goto L2d0
            L30a:
                return
        }
    }

    public d(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r1.f22234b = r0
            r1.f22233a = r2
            U9.a r0 = new U9.a
            r0.<init>(r2)
            r1.f22235c = r0
            return
    }

    public static void b() {
            Qb.a r0 = Qb.a.f15781a     // Catch: java.lang.Exception -> La8
            r0.getClass()     // Catch: java.lang.Exception -> La8
            boolean r0 = Qb.a.h()     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto Lac
            N5.Z r0 = N5.Z.e()     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto La0
            androidx.work.impl.utils.h r1 = new androidx.work.impl.utils.h     // Catch: java.lang.Exception -> La8
            M5.s r1 = M5.s.NOT_REQUIRED     // Catch: java.lang.Exception -> La8
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet     // Catch: java.lang.Exception -> La8
            r1.<init>()     // Catch: java.lang.Exception -> La8
            M5.s r4 = M5.s.CONNECTED     // Catch: java.lang.Exception -> La8
            java.lang.String r2 = "networkType"
            kotlin.jvm.internal.l.g(r4, r2)     // Catch: java.lang.Exception -> La8
            androidx.work.impl.utils.h r3 = new androidx.work.impl.utils.h     // Catch: java.lang.Exception -> La8
            r2 = 0
            r3.<init>(r2)     // Catch: java.lang.Exception -> La8
            java.util.Set r13 = p042bi.v.R0(r1)     // Catch: java.lang.Exception -> La8
            M5.e r2 = new M5.e     // Catch: java.lang.Exception -> La8
            r7 = 0
            r8 = 0
            r6 = 0
            r5 = 0
            r9 = -1
            r11 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13)     // Catch: java.lang.Exception -> La8
            U9.d$a r1 = U9.d.a.SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW     // Catch: java.lang.Exception -> La8
            U9.d$a r3 = U9.d.a.SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES     // Catch: java.lang.Exception -> La8
            java.lang.Class<com.apple.android.music.player.bookkeeper.BookKeeperSyncWorker> r4 = com.apple.android.music.player.bookkeeper.BookKeeperSyncWorker.class
            if (r1 != r3) goto L59
            M5.B$a r2 = new M5.B$a     // Catch: java.lang.Exception -> La8
            int r1 = U9.d.a.a(r1)     // Catch: java.lang.Exception -> La8
            long r5 = (long) r1     // Catch: java.lang.Exception -> La8
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Exception -> La8
            r2.<init>(r4, r5, r1)     // Catch: java.lang.Exception -> La8
            java.lang.String r1 = "BOOKKEEPER_SYNC_PERIODIC_WORK_NAME"
            M5.i r3 = M5.EnumC1649i.REPLACE     // Catch: java.lang.Exception -> La8
            M5.E r2 = r2.a()     // Catch: java.lang.Exception -> La8
            M5.B r2 = (M5.B) r2     // Catch: java.lang.Exception -> La8
            r0.d(r1, r3, r2)     // Catch: java.lang.Exception -> La8
            return
        L59:
            M5.u$a r3 = new M5.u$a     // Catch: java.lang.Exception -> La8
            r3.<init>(r4)     // Catch: java.lang.Exception -> La8
            U5.z r4 = r3.f12244b     // Catch: java.lang.Exception -> La8
            r4.f22178j = r2     // Catch: java.lang.Exception -> La8
            int r1 = U9.d.a.a(r1)     // Catch: java.lang.Exception -> La8
            long r1 = (long) r1     // Catch: java.lang.Exception -> La8
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Exception -> La8
            M5.E$a r1 = r3.d(r1, r4)     // Catch: java.lang.Exception -> La8
            M5.u$a r1 = (M5.u.a) r1     // Catch: java.lang.Exception -> La8
            java.lang.String r2 = "OUTPUT"
            java.util.Set<java.lang.String> r3 = r1.f12245c     // Catch: java.lang.Exception -> La8
            r3.add(r2)     // Catch: java.lang.Exception -> La8
            M5.j r2 = M5.j.REPLACE     // Catch: java.lang.Exception -> La8
            M5.E r1 = r1.a()     // Catch: java.lang.Exception -> La8
            M5.u r1 = (M5.u) r1     // Catch: java.lang.Exception -> La8
            java.lang.String r3 = "existingWorkPolicy"
            kotlin.jvm.internal.l.g(r2, r3)     // Catch: java.lang.Exception -> La8
            java.util.List r1 = Bd.c.l(r1)     // Catch: java.lang.Exception -> La8
            boolean r3 = r1.isEmpty()     // Catch: java.lang.Exception -> La8
            if (r3 != 0) goto L98
            N5.C r3 = new N5.C     // Catch: java.lang.Exception -> La8
            java.lang.String r4 = "BOOKKEEPER_SYNC_UNIQUE_WORK_NAME"
            r3.<init>(r0, r4, r2, r1)     // Catch: java.lang.Exception -> La8
            r3.h1()     // Catch: java.lang.Exception -> La8
            return
        L98:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> La8
            java.lang.String r1 = "beginUniqueWork needs at least one OneTimeWorkRequest."
            r0.<init>(r1)     // Catch: java.lang.Exception -> La8
            throw r0     // Catch: java.lang.Exception -> La8
        La0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> La8
            java.lang.String r1 = "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."
            r0.<init>(r1)     // Catch: java.lang.Exception -> La8
            throw r0     // Catch: java.lang.Exception -> La8
        La8:
            r0 = move-exception
            p080dc.c.c(r0)
        Lac:
            return
    }

    public final F.C1093a a(java.util.ArrayList r3) {
            r2 = this;
            U9.a r2 = r2.f22235c
            android.database.sqlite.SQLiteDatabase r0 = r2.getReadableDatabase()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r2.f22226c
            r1.append(r2)
            java.lang.String r2 = " ("
            r1.append(r2)
            java.lang.String r2 = ","
            java.lang.String r2 = android.text.TextUtils.join(r2, r3)
            r1.append(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r3 = 0
            android.database.Cursor r2 = r0.rawQuery(r2, r3)
            F.a r2 = U9.a.a(r2)
            return r2
    }
}
