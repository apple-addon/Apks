package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ContentMetadataMutations {
    private final java.util.Map<java.lang.String, java.lang.Object> editedValues;
    private final java.util.List<java.lang.String> removedValues;

    public ContentMetadataMutations() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.editedValues = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.removedValues = r0
            return
    }

    private com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations checkAndSet(java.lang.String r3, java.lang.Object r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.editedValues
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            r0.put(r1, r4)
            java.util.List<java.lang.String> r4 = r2.removedValues
            r4.remove(r3)
            return r2
    }

    public static com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations setContentLength(com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1, long r2) {
            java.lang.String r0 = "exo_len"
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1 = r1.set(r0, r2)
            return r1
    }

    public static com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations setRedirectedUri(com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1, android.net.Uri r2) {
            java.lang.String r0 = "exo_redir"
            if (r2 != 0) goto L9
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1 = r1.remove(r0)
            return r1
        L9:
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1 = r1.set(r0, r2)
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.Object> getEditedValues() {
            r4 = this;
            java.util.HashMap r0 = new java.util.HashMap
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.editedValues
            r0.<init>(r4)
            java.util.Set r4 = r0.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            boolean r3 = r2 instanceof byte[]
            if (r3 == 0) goto Lf
            byte[] r2 = (byte[]) r2
            int r3 = r2.length
            byte[] r2 = java.util.Arrays.copyOf(r2, r3)
            r1.setValue(r2)
            goto Lf
        L2e:
            java.util.Map r4 = java.util.Collections.unmodifiableMap(r0)
            return r4
    }

    public java.util.List<java.lang.String> getRemovedValues() {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<java.lang.String> r1 = r1.removedValues
            r0.<init>(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r0)
            return r1
    }

    public com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations remove(java.lang.String r2) {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.removedValues
            r0.add(r2)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.editedValues
            r0.remove(r2)
            return r1
    }

    public com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations set(java.lang.String r1, long r2) {
            r0 = this;
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r0 = r0.checkAndSet(r1, r2)
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations set(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r0 = r0.checkAndSet(r1, r2)
            return r0
    }

    public com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations set(java.lang.String r2, byte[] r3) {
            r1 = this;
            int r0 = r3.length
            byte[] r3 = java.util.Arrays.copyOf(r3, r0)
            com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r1 = r1.checkAndSet(r2, r3)
            return r1
    }
}
