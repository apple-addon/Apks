package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<java.lang.String> f9172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<java.lang.Long> f9173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<java.lang.Long> f9174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.model.CollectionItemView> f9175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J6.r f9176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9177f;

    public b(java.util.List<java.lang.String> r2, java.util.List<java.lang.Long> r3, java.util.List<java.lang.Long> r4, java.util.List<com.apple.android.music.model.CollectionItemView> r5, J6.r r6) {
            r1 = this;
            java.lang.String r0 = "storeIDsList"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "persistentIDs"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "playlistItemsPersistentIds"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "collectionItemViews"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "smartItemsDataResult"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f9172a = r2
            r1.f9173b = r3
            r1.f9174c = r4
            r1.f9175d = r5
            r1.f9176e = r6
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r2 = r4.iterator()
        L2c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r2.next()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            long r5 = r1.f9177f
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 <= 0) goto L2c
            r1.f9177f = r3
            goto L2c
        L45:
            long r2 = r1.f9177f
            r4 = 1
            long r2 = r2 + r4
            r1.f9177f = r2
            return
    }
}
