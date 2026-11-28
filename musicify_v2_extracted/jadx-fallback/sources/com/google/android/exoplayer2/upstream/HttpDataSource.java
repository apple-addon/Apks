package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface HttpDataSource extends com.google.android.exoplayer2.upstream.DataSource {
    public static final com.google.android.exoplayer2.util.Predicate<java.lang.String> REJECT_PAYWALL_TYPES = null;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class BaseFactory implements com.google.android.exoplayer2.upstream.HttpDataSource.Factory {
        private final com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties defaultRequestProperties;

        public BaseFactory() {
                r1 = this;
                r1.<init>()
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = new com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties
                r0.<init>()
                r1.defaultRequestProperties = r0
                return
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        @java.lang.Deprecated
        public final void clearAllDefaultRequestProperties() {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.defaultRequestProperties
                r0.clear()
                return
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        @java.lang.Deprecated
        public final void clearDefaultRequestProperty(java.lang.String r1) {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.defaultRequestProperties
                r0.remove(r1)
                return
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory, com.google.android.exoplayer2.upstream.DataSource.Factory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.DataSource createDataSource() {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource r0 = r0.createDataSource()
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory, com.google.android.exoplayer2.upstream.DataSource.Factory
        public final com.google.android.exoplayer2.upstream.HttpDataSource createDataSource() {
                r1 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r1.defaultRequestProperties
                com.google.android.exoplayer2.upstream.HttpDataSource r1 = r1.createDataSourceInternal(r0)
                return r1
        }

        public abstract com.google.android.exoplayer2.upstream.HttpDataSource createDataSourceInternal(com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties r1);

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        public final com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties getDefaultRequestProperties() {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.defaultRequestProperties
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.Factory
        @java.lang.Deprecated
        public final void setDefaultRequestProperty(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource$RequestProperties r0 = r0.defaultRequestProperties
                r0.set(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Factory extends com.google.android.exoplayer2.upstream.DataSource.Factory {
        @java.lang.Deprecated
        void clearAllDefaultRequestProperties();

        @java.lang.Deprecated
        void clearDefaultRequestProperty(java.lang.String r1);

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* bridge */ /* synthetic */ default com.google.android.exoplayer2.upstream.DataSource createDataSource() {
                r0 = this;
                com.google.android.exoplayer2.upstream.HttpDataSource r0 = r0.createDataSource()
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        com.google.android.exoplayer2.upstream.HttpDataSource createDataSource();

        com.google.android.exoplayer2.upstream.HttpDataSource.RequestProperties getDefaultRequestProperties();

        @java.lang.Deprecated
        void setDefaultRequestProperty(java.lang.String r1, java.lang.String r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class HttpDataSourceException extends java.io.IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final com.google.android.exoplayer2.upstream.DataSpec dataSpec;
        public final int type;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public HttpDataSourceException(com.google.android.exoplayer2.upstream.DataSpec r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.dataSpec = r1
                r0.type = r2
                return
        }

        public HttpDataSourceException(java.io.IOException r1, com.google.android.exoplayer2.upstream.DataSpec r2, int r3) {
                r0 = this;
                r0.<init>(r1)
                r0.dataSpec = r2
                r0.type = r3
                return
        }

        public HttpDataSourceException(java.lang.String r1, com.google.android.exoplayer2.upstream.DataSpec r2, int r3) {
                r0 = this;
                r0.<init>(r1)
                r0.dataSpec = r2
                r0.type = r3
                return
        }

        public HttpDataSourceException(java.lang.String r1, java.io.IOException r2, com.google.android.exoplayer2.upstream.DataSpec r3, int r4) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.dataSpec = r3
                r0.type = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InvalidContentTypeException extends com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException {
        public final java.lang.String contentType;

        public InvalidContentTypeException(java.lang.String r3, com.google.android.exoplayer2.upstream.DataSpec r4) {
                r2 = this;
                java.lang.String r0 = "Invalid content type: "
                java.lang.String r0 = A.b.e(r0, r3)
                r1 = 1
                r2.<init>(r0, r4, r1)
                r2.contentType = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InvalidResponseCodeException extends com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException {
        public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> headerFields;
        public final int responseCode;
        public final java.lang.String responseMessage;

        public InvalidResponseCodeException(int r3, java.lang.String r4, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5, com.google.android.exoplayer2.upstream.DataSpec r6) {
                r2 = this;
                java.lang.String r0 = "Response code: "
                java.lang.String r0 = F9.c.a(r3, r0)
                r1 = 1
                r2.<init>(r0, r6, r1)
                r2.responseCode = r3
                r2.responseMessage = r4
                r2.headerFields = r5
                return
        }

        @java.lang.Deprecated
        public InvalidResponseCodeException(int r2, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3, com.google.android.exoplayer2.upstream.DataSpec r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0, r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class RequestProperties {
        private final java.util.Map<java.lang.String, java.lang.String> requestProperties;
        private java.util.Map<java.lang.String, java.lang.String> requestPropertiesSnapshot;

        public RequestProperties() {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.requestProperties = r0
                return
        }

        public synchronized void clear() {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> Lb
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> Lb
                r0.clear()     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r1)
                return
            Lb:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r0
        }

        public synchronized void clearAndSet(java.util.Map<java.lang.String, java.lang.String> r2) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> L10
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> L10
                r0.clear()     // Catch: java.lang.Throwable -> L10
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> L10
                r0.putAll(r2)     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)
                return
            L10:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r2
        }

        public synchronized java.util.Map<java.lang.String, java.lang.String> getSnapshot() {
                r2 = this;
                monitor-enter(r2)
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.requestPropertiesSnapshot     // Catch: java.lang.Throwable -> L13
                if (r0 != 0) goto L15
                java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L13
                java.util.Map<java.lang.String, java.lang.String> r1 = r2.requestProperties     // Catch: java.lang.Throwable -> L13
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L13
                java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)     // Catch: java.lang.Throwable -> L13
                r2.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> L13
                goto L15
            L13:
                r0 = move-exception
                goto L19
            L15:
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.requestPropertiesSnapshot     // Catch: java.lang.Throwable -> L13
                monitor-exit(r2)
                return r0
            L19:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
                throw r0
        }

        public synchronized void remove(java.lang.String r2) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> Lb
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> Lb
                r0.remove(r2)     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r1)
                return
            Lb:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r2
        }

        public synchronized void set(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> Lb
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> Lb
                r0.put(r2, r3)     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r1)
                return
            Lb:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r2
        }

        public synchronized void set(java.util.Map<java.lang.String, java.lang.String> r2) {
                r1 = this;
                monitor-enter(r1)
                r0 = 0
                r1.requestPropertiesSnapshot = r0     // Catch: java.lang.Throwable -> Lb
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.requestProperties     // Catch: java.lang.Throwable -> Lb
                r0.putAll(r2)     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r1)
                return
            Lb:
                r2 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r2
        }
    }

    static {
            J3.A r0 = new J3.A
            r1 = 5
            r0.<init>(r1)
            com.google.android.exoplayer2.upstream.HttpDataSource.REJECT_PAYWALL_TYPES = r0
            return
    }

    static /* synthetic */ boolean a(java.lang.String r0) {
            boolean r0 = lambda$static$0(r0)
            return r0
    }

    private static /* synthetic */ boolean lambda$static$0(java.lang.String r1) {
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L2c
            java.lang.String r0 = "text"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L1a
            java.lang.String r0 = "text/vtt"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L2c
        L1a:
            java.lang.String r0 = "html"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L2c
            java.lang.String r0 = "xml"
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L2c
            r1 = 1
            return r1
        L2c:
            r1 = 0
            return r1
    }

    void clearAllRequestProperties();

    void clearRequestProperty(java.lang.String r1);

    @Override // com.google.android.exoplayer2.upstream.DataSource
    void close() throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException;

    int getResponseCode();

    @Override // com.google.android.exoplayer2.upstream.DataSource
    java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders();

    @Override // com.google.android.exoplayer2.upstream.DataSource
    long open(com.google.android.exoplayer2.upstream.DataSpec r1) throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    int read(byte[] r1, int r2, int r3) throws com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException;

    void setRequestProperty(java.lang.String r1, java.lang.String r2);
}
