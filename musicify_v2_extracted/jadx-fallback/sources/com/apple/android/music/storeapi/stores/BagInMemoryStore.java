package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R4\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "bagKey", "LNj/r;", "Lcom/apple/android/music/storeapi/model/Bag;", "bagForKey", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)LNj/r;", "bag", "", "cacheBag", "(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V", "remove", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V", "clear", "dump", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "bags", "Ljava/util/concurrent/ConcurrentHashMap;", "getBags", "()Ljava/util/concurrent/ConcurrentHashMap;", "setBags", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "Type", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagInMemoryStore {
    private final java.lang.String TAG;
    private java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> bags;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Prod", "Sandbox", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.android.music.storeapi.stores.BagInMemoryStore.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.stores.BagInMemoryStore.Type[] $VALUES = null;
        public static final com.apple.android.music.storeapi.stores.BagInMemoryStore.Type Prod = null;
        public static final com.apple.android.music.storeapi.stores.BagInMemoryStore.Type Sandbox = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.stores.BagInMemoryStore.Type[] $values() {
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Prod
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r1 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Sandbox
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type[] r0 = new com.apple.android.music.storeapi.stores.BagInMemoryStore.Type[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = new com.apple.android.music.storeapi.stores.BagInMemoryStore$Type
                java.lang.String r1 = "Prod"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Prod = r0
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r0 = new com.apple.android.music.storeapi.stores.BagInMemoryStore$Type
                java.lang.String r1 = "Sandbox"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.Sandbox = r0
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type[] r0 = $values()
                com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.$ENTRIES = r0
                return
        }

        private Type(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.stores.BagInMemoryStore.Type> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.stores.BagInMemoryStore.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.stores.BagInMemoryStore$Type> r0 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type r1 = (com.apple.android.music.storeapi.stores.BagInMemoryStore.Type) r1
                return r1
        }

        public static com.apple.android.music.storeapi.stores.BagInMemoryStore.Type[] values() {
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type[] r0 = com.apple.android.music.storeapi.stores.BagInMemoryStore.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.stores.BagInMemoryStore$Type[] r0 = (com.apple.android.music.storeapi.stores.BagInMemoryStore.Type[]) r0
                return r0
        }
    }

    public BagInMemoryStore() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "BagInMemoryStore"
            r1.TAG = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.bags = r0
            return
    }

    public final Nj.r<com.apple.android.music.storeapi.model.Bag> bagForKey(com.apple.android.music.storeapi.modelprivate.BagKey r8) {
            r7 = this;
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            r7.dump()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r1 = r7.bags
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L1c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L5e
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            com.apple.android.music.storeapi.modelprivate.BagKey r5 = (com.apple.android.music.storeapi.modelprivate.BagKey) r5
            java.lang.Object r4 = r4.getValue()
            Nj.r r4 = (Nj.r) r4
            boolean r6 = r4.z()
            if (r6 == 0) goto L54
            boolean r6 = r4.e0()
            if (r6 == 0) goto L44
            r0.add(r5)
            goto L1c
        L44:
            java.lang.Object r5 = r4.c()
            com.apple.android.music.storeapi.model.Bag r5 = (com.apple.android.music.storeapi.model.Bag) r5
            boolean r5 = r5.equals(r8)
            if (r5 == 0) goto L58
            if (r3 == 0) goto L58
            r3 = r2
            goto L58
        L54:
            boolean r5 = kotlin.jvm.internal.l.c(r5, r8)
        L58:
            if (r5 == 0) goto L1c
            if (r3 != 0) goto L1c
            r3 = r4
            goto L1c
        L5e:
            java.util.Iterator r8 = r0.iterator()
        L62:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r8.next()
            com.apple.android.music.storeapi.modelprivate.BagKey r0 = (com.apple.android.music.storeapi.modelprivate.BagKey) r0
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r1 = r7.bags
            r1.remove(r0)
            goto L62
        L74:
            return r3
    }

    public final void cacheBag(Nj.r<com.apple.android.music.storeapi.model.Bag> r2, com.apple.android.music.storeapi.modelprivate.BagKey r3) {
            r1 = this;
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.toString()
            r2.toString()
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r1 = r1.bags
            r1.put(r3, r2)
            return
    }

    public final void clear() {
            r0 = this;
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r0 = r0.bags
            r0.clear()
            return
    }

    public final void dump() {
            r2 = this;
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r0 = r2.bags
            r0.size()
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r2 = r2.bags
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r0)
            goto Lf
        L2a:
            return
    }

    public final java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> getBags() {
            r0 = this;
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r0 = r0.bags
            return r0
    }

    public final void remove(com.apple.android.music.storeapi.modelprivate.BagKey r2) {
            r1 = this;
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r1 = r1.bags
            r1.remove(r2)
            return
    }

    public final void setBags(java.util.concurrent.ConcurrentHashMap<com.apple.android.music.storeapi.modelprivate.BagKey, Nj.r<com.apple.android.music.storeapi.model.Bag>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bags = r2
            return
    }
}
