package com.apple.android.music.commerce.model.mappers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/DataListMapper;", "I", "O", "Lcom/apple/android/music/commerce/model/mappers/ListMapper;", "mapper", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "<init>", "(Lcom/apple/android/music/commerce/model/mappers/DataMapper;)V", "map", "", "input", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataListMapper<I, O> implements com.apple.android.music.commerce.model.mappers.ListMapper<I, O> {
    private final com.apple.android.music.commerce.model.mappers.DataMapper<I, O> mapper;

    public DataListMapper(com.apple.android.music.commerce.model.mappers.DataMapper<I, O> r2) {
            r1 = this;
            java.lang.String r0 = "mapper"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.mapper = r2
            return
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public /* bridge */ /* synthetic */ java.lang.Object map(java.lang.Object r1) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            java.util.List r0 = r0.map(r1)
            return r0
    }

    public java.util.List<O> map(java.util.List<? extends I> r4) {
            r3 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r4.next()
            com.apple.android.music.commerce.model.mappers.DataMapper<I, O> r2 = r3.mapper
            java.lang.Object r1 = r2.map(r1)
            r0.add(r1)
            goto L16
        L2a:
            return r0
    }
}
