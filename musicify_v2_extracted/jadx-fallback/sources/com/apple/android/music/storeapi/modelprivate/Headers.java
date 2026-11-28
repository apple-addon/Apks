package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006B#\b\u0016\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0007¢\u0006\u0004\b\u0005\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u000e2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0016\u001a\u00020\u000e2\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\b¢\u0006\u0004\b\u0016\u0010\u001aJ\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b \u0010!J-\u0010$\u001a\u00020\u000e2\u001e\u0010#\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\bH\u0007¢\u0006\u0004\b(\u0010)J\"\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u00102R4\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010)\"\u0004\b7\u0010\u001a¨\u00068"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Headers;", "", "Lkotlin/Pair;", "", "", "<init>", "()V", "Ljava/util/TreeMap;", "", "treeMap", "(Ljava/util/TreeMap;)V", "", "count", "()I", "", "clear", "key", "remove", "(Ljava/lang/String;)V", "", "", "map", "putAll", "(Ljava/util/Map;)V", "putAllSingle", "list", "(Ljava/util/List;)V", "additionalHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "get", "(Ljava/lang/String;)Ljava/lang/String;", "value", "set", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lkotlin/Function1;", "block", "forEach", "(Loi/l;)V", "headersWithKey", "(Ljava/lang/String;)Ljava/util/List;", "getEntries", "()Ljava/util/List;", "", "iterator", "()Ljava/util/Iterator;", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "headers", "Ljava/util/List;", "getHeaders$StoreApi_musicRelease", "setHeaders$StoreApi_musicRelease", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Headers implements java.lang.Iterable<kotlin.Pair<? extends java.lang.String, ? extends java.lang.Object>>, p328pi.a {
    private java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> headers;

    public Headers() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.headers = r0
            return
    }

    public Headers(java.util.TreeMap<java.lang.String, java.util.List<java.lang.Object>> r6) {
            r5 = this;
            java.lang.String r0 = "treeMap"
            kotlin.jvm.internal.l.g(r6, r0)
            r5.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.headers = r0
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L17:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L33:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L17
            java.lang.Object r2 = r0.next()
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r5.headers
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r2)
            r3.add(r4)
            goto L33
        L48:
            return
    }

    public static /* synthetic */ java.lang.CharSequence d(kotlin.Pair r0) {
            java.lang.CharSequence r0 = toString$lambda$6(r0)
            return r0
    }

    private static final java.lang.CharSequence toString$lambda$6(kotlin.Pair r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }

    public final void clear() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r0.headers
            r0.clear()
            return
    }

    public final int count() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r0.headers
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.modelprivate.Headers
            if (r1 != 0) goto L9
            return r0
        L9:
            com.apple.android.music.storeapi.modelprivate.Headers r4 = (com.apple.android.music.storeapi.modelprivate.Headers) r4
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r1 = r4.headers
            int r1 = r1.size()
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r2 = r3.headers
            int r2 = r2.size()
            if (r1 == r2) goto L1a
            return r0
        L1a:
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r4 = r4.headers
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r3.headers
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r4.containsAll(r3)
            return r3
    }

    public final void forEach(p308oi.l<? super kotlin.Pair<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r3.headers
            int r0 = r0.size()
            r1 = 0
        Lc:
            if (r1 >= r0) goto L1a
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r2 = r3.headers
            java.lang.Object r2 = r2.get(r1)
            r4.invoke(r2)
            int r1 = r1 + 1
            goto Lc
        L1a:
            return
    }

    public final java.lang.String get(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r3.headers
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.next()
            r2 = r0
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = Gj.w.t(r2, r4)
            if (r2 != 0) goto Ld
            goto L29
        L28:
            r0 = r1
        L29:
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L32
            java.lang.Object r3 = r0.getSecond()
            goto L33
        L32:
            r3 = r1
        L33:
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L3a
            java.lang.String r3 = (java.lang.String) r3
            return r3
        L3a:
            return r1
    }

    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> getEntries() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r0.headers
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
    }

    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> getHeaders$StoreApi_musicRelease() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r0.headers
            return r0
    }

    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> headersWithKey(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r3.headers
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L12:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            r2 = r1
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = Gj.w.t(r2, r4)
            if (r2 != 0) goto L12
            r0.add(r1)
            goto L12
        L2f:
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<kotlin.Pair<? extends java.lang.String, ? extends java.lang.Object>> iterator() {
            r1 = this;
            com.apple.android.music.storeapi.modelprivate.HeadersIterator r0 = new com.apple.android.music.storeapi.modelprivate.HeadersIterator
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r1 = r1.headers
            r0.<init>(r1)
            return r0
    }

    public final void putAll(com.apple.android.music.storeapi.modelprivate.Headers r3) {
            r2 = this;
            java.lang.String r0 = "additionalHeaders"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r3.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r1 = r2.headers
            r1.add(r0)
            goto L9
        L1b:
            return
    }

    public final void putAll(java.util.List<? extends kotlin.Pair<java.lang.String, ? extends java.lang.Object>> r3) {
            r2 = this;
            java.lang.String r0 = "list"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r3.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r1 = r2.headers
            r1.add(r0)
            goto L9
        L1b:
            return
    }

    public final void putAll(java.util.Map<java.lang.String, ? extends java.util.Collection<? extends java.lang.Object>> r6) {
            r5 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        Ld:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r0 = r0.iterator()
        L29:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Ld
            java.lang.Object r2 = r0.next()
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r5.headers
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r2)
            r3.add(r4)
            goto L29
        L3e:
            return
    }

    public final void putAllSingle(java.util.Map<java.lang.String, java.lang.String> r5) {
            r4 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Ld:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r2 = r4.headers
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r0)
            r2.add(r3)
            goto Ld
        L30:
            return
    }

    public final void remove(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r3.headers
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            r2 = r1
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = Gj.w.t(r2, r4)
            if (r2 != 0) goto Ld
            goto L28
        L27:
            r1 = 0
        L28:
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L31
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r3 = r3.headers
            r3.remove(r1)
        L31:
            return
    }

    public final void set(java.lang.String r5, java.lang.Object r6) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r4.headers
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L11:
            boolean r2 = r0.hasNext()
            r3 = -1
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = Gj.w.t(r2, r5)
            if (r2 != 0) goto L2b
            goto L2f
        L2b:
            int r1 = r1 + 1
            goto L11
        L2e:
            r1 = r3
        L2f:
            if (r1 != r3) goto L3c
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r4 = r4.headers
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r6)
            r4.add(r0)
            return
        L3c:
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r4 = r4.headers
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r6)
            r4.set(r1, r0)
            return
    }

    public final void setHeaders$StoreApi_musicRelease(java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.headers = r2
            return
    }

    public java.lang.String toString() {
            r7 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r7.headers
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            S.z1 r5 = new S.z1
            r0 = 6
            r5.<init>(r0)
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 31
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r7 = r7.headers
            int r7 = r7.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r7 = " ["
            r1.append(r7)
            r1.append(r0)
            java.lang.String r7 = "]"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            return r7
    }
}
