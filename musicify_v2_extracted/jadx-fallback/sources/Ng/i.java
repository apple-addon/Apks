package Ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f13447a;

    public i(android.content.Context r3, java.lang.String r4) {
            r2 = this;
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FirebaseHeartBeat"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r0)
            r2.f13447a = r3
            return
    }

    public final synchronized void a() {
            r9 = this;
            monitor-enter(r9)
            android.content.SharedPreferences r0 = r9.f13447a     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "fire-count"
            r2 = 0
            long r0 = r0.getLong(r1, r2)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = ""
            android.content.SharedPreferences r3 = r9.f13447a     // Catch: java.lang.Throwable -> L4f
            java.util.Map r3 = r3.getAll()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r3 = r3.entrySet()     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L4f
            r4 = 0
        L1c:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L59
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L4f
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r6 = r5.getValue()     // Catch: java.lang.Throwable -> L4f
            boolean r6 = r6 instanceof java.util.Set     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L1c
            java.lang.Object r6 = r5.getValue()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r6 = (java.util.Set) r6     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L4f
        L3a:
            boolean r7 = r6.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r7 == 0) goto L1c
            java.lang.Object r7 = r6.next()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L51
            int r8 = r4.compareTo(r7)     // Catch: java.lang.Throwable -> L4f
            if (r8 <= 0) goto L3a
            goto L51
        L4f:
            r0 = move-exception
            goto L84
        L51:
            java.lang.Object r2 = r5.getKey()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L4f
            r4 = r7
            goto L3a
        L59:
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L4f
            android.content.SharedPreferences r5 = r9.f13447a     // Catch: java.lang.Throwable -> L4f
            java.util.HashSet r6 = new java.util.HashSet     // Catch: java.lang.Throwable -> L4f
            r6.<init>()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r5 = r5.getStringSet(r2, r6)     // Catch: java.lang.Throwable -> L4f
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L4f
            r3.remove(r4)     // Catch: java.lang.Throwable -> L4f
            android.content.SharedPreferences r4 = r9.f13447a     // Catch: java.lang.Throwable -> L4f
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch: java.lang.Throwable -> L4f
            android.content.SharedPreferences$Editor r2 = r4.putStringSet(r2, r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = "fire-count"
            r4 = 1
            long r0 = r0 - r4
            android.content.SharedPreferences$Editor r0 = r2.putLong(r3, r0)     // Catch: java.lang.Throwable -> L4f
            r0.commit()     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r9)
            return
        L84:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L4f
            throw r0
    }

    public final synchronized void b() {
            r7 = this;
            monitor-enter(r7)
            android.content.SharedPreferences r0 = r7.f13447a     // Catch: java.lang.Throwable -> L52
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L52
            android.content.SharedPreferences r1 = r7.f13447a     // Catch: java.lang.Throwable -> L52
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L52
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L52
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L52
            r2 = 0
        L16:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L58
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L52
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L52
            java.lang.Object r4 = r3.getValue()     // Catch: java.lang.Throwable -> L52
            boolean r4 = r4 instanceof java.util.Set     // Catch: java.lang.Throwable -> L52
            if (r4 == 0) goto L16
            java.lang.Object r4 = r3.getValue()     // Catch: java.lang.Throwable -> L52
            java.util.Set r4 = (java.util.Set) r4     // Catch: java.lang.Throwable -> L52
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L52
            java.lang.String r5 = r7.d(r5)     // Catch: java.lang.Throwable -> L52
            java.lang.Object r3 = r3.getKey()     // Catch: java.lang.Throwable -> L52
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L52
            boolean r4 = r4.contains(r5)     // Catch: java.lang.Throwable -> L52
            if (r4 == 0) goto L54
            java.util.HashSet r4 = new java.util.HashSet     // Catch: java.lang.Throwable -> L52
            r4.<init>()     // Catch: java.lang.Throwable -> L52
            r4.add(r5)     // Catch: java.lang.Throwable -> L52
            int r2 = r2 + 1
            r0.putStringSet(r3, r4)     // Catch: java.lang.Throwable -> L52
            goto L16
        L52:
            r0 = move-exception
            goto L6b
        L54:
            r0.remove(r3)     // Catch: java.lang.Throwable -> L52
            goto L16
        L58:
            if (r2 != 0) goto L60
            java.lang.String r1 = "fire-count"
            r0.remove(r1)     // Catch: java.lang.Throwable -> L52
            goto L66
        L60:
            java.lang.String r1 = "fire-count"
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L52
            r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L52
        L66:
            r0.commit()     // Catch: java.lang.Throwable -> L52
            monitor-exit(r7)
            return
        L6b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L52
            throw r0
    }

    public final synchronized java.util.ArrayList c() {
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L58
            r0.<init>()     // Catch: java.lang.Throwable -> L58
            android.content.SharedPreferences r1 = r6.f13447a     // Catch: java.lang.Throwable -> L58
            java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L58
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L58
        L14:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L5a
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L58
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L58
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Throwable -> L58
            boolean r3 = r3 instanceof java.util.Set     // Catch: java.lang.Throwable -> L58
            if (r3 == 0) goto L14
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L58
            java.lang.Object r4 = r2.getValue()     // Catch: java.lang.Throwable -> L58
            java.util.Set r4 = (java.util.Set) r4     // Catch: java.lang.Throwable -> L58
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L58
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L58
            java.lang.String r4 = r6.d(r4)     // Catch: java.lang.Throwable -> L58
            r3.remove(r4)     // Catch: java.lang.Throwable -> L58
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L14
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L58
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L58
            Ng.a r3 = new Ng.a     // Catch: java.lang.Throwable -> L58
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L58
            r0.add(r3)     // Catch: java.lang.Throwable -> L58
            goto L14
        L58:
            r0 = move-exception
            goto L74
        L5a:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L58
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L58
            android.content.SharedPreferences r3 = r6.f13447a     // Catch: java.lang.Throwable -> L71
            android.content.SharedPreferences$Editor r3 = r3.edit()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = "fire-global"
            android.content.SharedPreferences$Editor r1 = r3.putLong(r4, r1)     // Catch: java.lang.Throwable -> L71
            r1.commit()     // Catch: java.lang.Throwable -> L71
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L58
            monitor-exit(r6)
            return r0
        L71:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L71
            throw r0     // Catch: java.lang.Throwable -> L58
        L74:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L58
            throw r0
    }

    public final synchronized java.lang.String d(long r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L1c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L1c
            java.time.Instant r2 = r0.toInstant()     // Catch: java.lang.Throwable -> L1c
            java.time.ZoneOffset r3 = java.time.ZoneOffset.UTC     // Catch: java.lang.Throwable -> L1c
            java.time.OffsetDateTime r2 = r2.atOffset(r3)     // Catch: java.lang.Throwable -> L1c
            java.time.LocalDateTime r2 = r2.toLocalDateTime()     // Catch: java.lang.Throwable -> L1c
            java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ISO_LOCAL_DATE     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = r2.format(r3)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            return r2
        L1c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r2
    }

    public final synchronized java.lang.String e(java.lang.String r5) {
            r4 = this;
            monitor-enter(r4)
            android.content.SharedPreferences r0 = r4.f13447a     // Catch: java.lang.Throwable -> L47
            java.util.Map r0 = r0.getAll()     // Catch: java.lang.Throwable -> L47
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L47
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L47
        Lf:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L49
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L47
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L47
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L47
            boolean r2 = r2 instanceof java.util.Set     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto Lf
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L47
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L47
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L47
        L2d:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L47
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L2d
            java.lang.Object r5 = r1.getKey()     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)
            return r5
        L47:
            r5 = move-exception
            goto L4c
        L49:
            monitor-exit(r4)
            r4 = 0
            return r4
        L4c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5
    }

    public final synchronized void f(java.lang.String r5) {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = r4.e(r5)     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L9
            monitor-exit(r4)
            return
        L9:
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L30
            android.content.SharedPreferences r2 = r4.f13447a     // Catch: java.lang.Throwable -> L30
            java.util.HashSet r3 = new java.util.HashSet     // Catch: java.lang.Throwable -> L30
            r3.<init>()     // Catch: java.lang.Throwable -> L30
            java.util.Set r2 = r2.getStringSet(r0, r3)     // Catch: java.lang.Throwable -> L30
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L30
            r1.remove(r5)     // Catch: java.lang.Throwable -> L30
            boolean r5 = r1.isEmpty()     // Catch: java.lang.Throwable -> L30
            if (r5 == 0) goto L32
            android.content.SharedPreferences r5 = r4.f13447a     // Catch: java.lang.Throwable -> L30
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L30
            android.content.SharedPreferences$Editor r5 = r5.remove(r0)     // Catch: java.lang.Throwable -> L30
            r5.commit()     // Catch: java.lang.Throwable -> L30
            goto L3f
        L30:
            r5 = move-exception
            goto L41
        L32:
            android.content.SharedPreferences r5 = r4.f13447a     // Catch: java.lang.Throwable -> L30
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L30
            android.content.SharedPreferences$Editor r5 = r5.putStringSet(r0, r1)     // Catch: java.lang.Throwable -> L30
            r5.commit()     // Catch: java.lang.Throwable -> L30
        L3f:
            monitor-exit(r4)
            return
        L41:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L30
            throw r5
    }

    public final synchronized boolean g(long r6) {
            r5 = this;
            java.lang.String r0 = "fire-global"
            monitor-enter(r5)
            android.content.SharedPreferences r1 = r5.f13447a     // Catch: java.lang.Throwable -> L33
            boolean r1 = r1.contains(r0)     // Catch: java.lang.Throwable -> L33
            r2 = 1
            if (r1 == 0) goto L3b
            android.content.SharedPreferences r1 = r5.f13447a     // Catch: java.lang.Throwable -> L33
            r3 = -1
            long r3 = r1.getLong(r0, r3)     // Catch: java.lang.Throwable -> L33
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = r5.d(r3)     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = r5.d(r6)     // Catch: java.lang.Throwable -> L38
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L33
            if (r1 != 0) goto L35
            android.content.SharedPreferences r1 = r5.f13447a     // Catch: java.lang.Throwable -> L33
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L33
            android.content.SharedPreferences$Editor r6 = r1.putLong(r0, r6)     // Catch: java.lang.Throwable -> L33
            r6.commit()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r5)
            return r2
        L33:
            r6 = move-exception
            goto L4a
        L35:
            monitor-exit(r5)
            r5 = 0
            return r5
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6     // Catch: java.lang.Throwable -> L33
        L3b:
            android.content.SharedPreferences r1 = r5.f13447a     // Catch: java.lang.Throwable -> L33
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L33
            android.content.SharedPreferences$Editor r6 = r1.putLong(r0, r6)     // Catch: java.lang.Throwable -> L33
            r6.commit()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r5)
            return r2
        L4a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L33
            throw r6
    }

    public final synchronized void h(long r12, java.lang.String r14) {
            r11 = this;
            monitor-enter(r11)
            java.lang.String r12 = r11.d(r12)     // Catch: java.lang.Throwable -> L2a
            android.content.SharedPreferences r13 = r11.f13447a     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "last-used-date"
            java.lang.String r1 = ""
            java.lang.String r13 = r13.getString(r0, r1)     // Catch: java.lang.Throwable -> L2a
            boolean r13 = r13.equals(r12)     // Catch: java.lang.Throwable -> L2a
            if (r13 == 0) goto L2c
            java.lang.String r13 = r11.e(r12)     // Catch: java.lang.Throwable -> L2a
            if (r13 != 0) goto L1d
            monitor-exit(r11)
            return
        L1d:
            boolean r13 = r13.equals(r14)     // Catch: java.lang.Throwable -> L2a
            if (r13 == 0) goto L25
            monitor-exit(r11)
            return
        L25:
            r11.i(r14, r12)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r11)
            return
        L2a:
            r12 = move-exception
            goto L7a
        L2c:
            android.content.SharedPreferences r13 = r11.f13447a     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "fire-count"
            r1 = 0
            long r3 = r13.getLong(r0, r1)     // Catch: java.lang.Throwable -> L2a
            r5 = 1
            long r7 = r3 + r5
            r9 = 30
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11.a()     // Catch: java.lang.Throwable -> L2a
            android.content.SharedPreferences r13 = r11.f13447a     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "fire-count"
            long r3 = r13.getLong(r0, r1)     // Catch: java.lang.Throwable -> L2a
        L4b:
            java.util.HashSet r13 = new java.util.HashSet     // Catch: java.lang.Throwable -> L2a
            android.content.SharedPreferences r0 = r11.f13447a     // Catch: java.lang.Throwable -> L2a
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L2a
            r1.<init>()     // Catch: java.lang.Throwable -> L2a
            java.util.Set r0 = r0.getStringSet(r14, r1)     // Catch: java.lang.Throwable -> L2a
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L2a
            r13.add(r12)     // Catch: java.lang.Throwable -> L2a
            long r3 = r3 + r5
            android.content.SharedPreferences r0 = r11.f13447a     // Catch: java.lang.Throwable -> L2a
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L2a
            android.content.SharedPreferences$Editor r13 = r0.putStringSet(r14, r13)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r14 = "fire-count"
            android.content.SharedPreferences$Editor r13 = r13.putLong(r14, r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r14 = "last-used-date"
            android.content.SharedPreferences$Editor r12 = r13.putString(r14, r12)     // Catch: java.lang.Throwable -> L2a
            r12.commit()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r11)
            return
        L7a:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2a
            throw r12
    }

    public final synchronized void i(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            monitor-enter(r3)
            r3.f(r5)     // Catch: java.lang.Throwable -> L26
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L26
            android.content.SharedPreferences r1 = r3.f13447a     // Catch: java.lang.Throwable -> L26
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L26
            r2.<init>()     // Catch: java.lang.Throwable -> L26
            java.util.Set r1 = r1.getStringSet(r4, r2)     // Catch: java.lang.Throwable -> L26
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r0.add(r5)     // Catch: java.lang.Throwable -> L26
            android.content.SharedPreferences r5 = r3.f13447a     // Catch: java.lang.Throwable -> L26
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L26
            android.content.SharedPreferences$Editor r4 = r5.putStringSet(r4, r0)     // Catch: java.lang.Throwable -> L26
            r4.commit()     // Catch: java.lang.Throwable -> L26
            monitor-exit(r3)
            return
        L26:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            throw r4
    }
}
