package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/QueryContextRequestBodySerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContextRequestBody;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QueryContextRequestBodySerializer implements p044bk.c<com.apple.android.music.mediaapi.models.QueryContextRequestBody> {
    public static final com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer r0 = new com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "QueryContextRequestBody"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer.descriptor = r0
            return
    }

    private QueryContextRequestBodySerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final kotlin.Unit serialize$lambda$5$lambda$0(com.apple.android.music.mediaapi.models.QueryContextRequestBody r2, gk.z r3) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map r2 = r2.getConcern()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            E1.M.q(r3, r1, r0)
            goto L11
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit serialize$lambda$5$lambda$2(com.apple.android.music.mediaapi.models.QueryContextRequestBody r2, gk.z r3) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map r0 = r2.getForm()
            java.lang.String r1 = "searchTerm"
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L19
        L17:
            java.lang.String r0 = ""
        L19:
            E1.M.q(r3, r1, r0)
            java.util.Map r2 = r2.getForm()
            java.lang.String r0 = "queryContext"
            java.lang.Object r2 = r2.get(r0)
            boolean r1 = r2 instanceof java.util.Map
            if (r1 != 0) goto L43
            if (r2 == 0) goto L35
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            goto L37
        L35:
            java.lang.String r2 = "null"
        L37:
            bk.i r3 = new bk.i
            java.lang.String r0 = "queryContext must be a Map, but was "
            java.lang.String r2 = r0.concat(r2)
            r3.<init>(r2)
            throw r3
        L43:
            java.util.Map r2 = (java.util.Map) r2
            java.util.Map r2 = (java.util.Map) r2
            gk.z r1 = new gk.z
            r1.<init>()
            java.util.Map r2 = (java.util.Map) r2
            serialize$lambda$5$lambda$2$lambda$1(r2, r1)
            gk.y r2 = r1.a()
            r3.b(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit serialize$lambda$5$lambda$2$lambda$1(java.lang.Object r3, gk.z r4) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r0 = "highlight"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r2 = ""
            if (r1 == 0) goto L17
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L18
        L17:
            r1 = r2
        L18:
            E1.M.q(r4, r0, r1)
            java.lang.String r0 = "text"
            java.lang.Object r1 = r3.get(r0)
            if (r1 == 0) goto L29
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L2a
        L29:
            r1 = r2
        L2a:
            E1.M.q(r4, r0, r1)
            java.lang.String r0 = "citations"
            java.lang.Object r1 = r3.get(r0)
            if (r1 == 0) goto L3b
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L3c
        L3b:
            r1 = r2
        L3c:
            E1.M.q(r4, r0, r1)
            java.lang.String r0 = "disclaimer"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L4f
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L4e
            goto L4f
        L4e:
            r2 = r3
        L4f:
            E1.M.q(r4, r0, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit serialize$lambda$5$lambda$4(com.apple.android.music.mediaapi.models.QueryContextRequestBody r1, gk.e r2) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r0 = r1.getTarget()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2b
            java.util.List r1 = r1.getTarget()
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            java.util.Map r1 = (java.util.Map) r1
            gk.z r0 = new gk.z
            r0.<init>()
            serialize$lambda$5$lambda$4$lambda$3(r1, r0)
            gk.y r1 = r0.a()
            r2.a(r1)
        L2b:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit serialize$lambda$5$lambda$4$lambda$3(java.util.Map r3, gk.z r4) {
            java.lang.String r0 = "$this$addJsonObject"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "dataSetId"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = ""
            if (r1 != 0) goto L12
            r1 = r2
        L12:
            E1.M.q(r4, r0, r1)
            java.lang.String r0 = "kind"
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L20
            goto L21
        L20:
            r2 = r3
        L21:
            E1.M.q(r4, r0, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // p044bk.b
    public com.apple.android.music.mediaapi.models.QueryContextRequestBody deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.o r0 = new ai.o
            java.lang.String r1 = "Not implemented"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.QueryContextRequestBody r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.QueryContextRequestBodySerializer.descriptor
            return r0
    }

    public void serialize(ek.d r3, com.apple.android.music.mediaapi.models.QueryContextRequestBody r4) {
            r2 = this;
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.g(r4, r2)
            gk.p r3 = (gk.p) r3
            gk.z r2 = new gk.z
            r2.<init>()
            gk.z r0 = new gk.z
            r0.<init>()
            serialize$lambda$5$lambda$0(r4, r0)
            gk.y r0 = r0.a()
            java.lang.String r1 = "concern"
            r2.b(r0, r1)
            gk.z r0 = new gk.z
            r0.<init>()
            serialize$lambda$5$lambda$2(r4, r0)
            gk.y r0 = r0.a()
            java.lang.String r1 = "form"
            r2.b(r0, r1)
            gk.e r0 = new gk.e
            r0.<init>()
            serialize$lambda$5$lambda$4(r4, r0)
            gk.d r4 = r0.b()
            java.lang.String r0 = "target"
            r2.b(r4, r0)
            gk.y r2 = r2.a()
            r3.E(r2)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.QueryContextRequestBody r2 = (com.apple.android.music.mediaapi.models.QueryContextRequestBody) r2
            r0.serialize(r1, r2)
            return
    }
}
