package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\t\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType;", "", "annotation", "", "getAnnotation", "()Ljava/lang/String;", "isPointer", "", "()Z", "SharedPointer", "UniquePointer", "Value", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StorageType {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "isPointer", "", "()Z", "annotation", "getAnnotation", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SharedPointer implements com.apple.mediaservices.amskit.bindings.StorageType {
        private final java.lang.String annotation;
        private final boolean isPointer;
        private final java.lang.String name;

        public SharedPointer(java.lang.String r3) {
                r2 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                r2.name = r3
                r0 = 1
                r2.isPointer = r0
                java.lang.String r0 = "@SharedPtr(\""
                java.lang.String r1 = "\")"
                java.lang.String r3 = F9.j.c(r0, r3, r1)
                r2.annotation = r3
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer copy$default(com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.name
            L6:
                com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r0 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r4 = (com.apple.mediaservices.amskit.bindings.StorageType.SharedPointer) r4
                java.lang.String r3 = r3.name
                java.lang.String r4 = r4.name
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public java.lang.String getAnnotation() {
                r0 = this;
                java.lang.String r0 = r0.annotation
                return r0
        }

        public final java.lang.String getName() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.name
                int r0 = r0.hashCode()
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public boolean isPointer() {
                r0 = this;
                boolean r0 = r0.isPointer
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SharedPointer(name="
                r0.<init>(r1)
                java.lang.String r2 = r2.name
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "isPointer", "", "()Z", "annotation", "getAnnotation", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UniquePointer implements com.apple.mediaservices.amskit.bindings.StorageType {
        private final boolean isPointer;
        private final java.lang.String name;

        public UniquePointer(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.name = r2
                r2 = 1
                r1.isPointer = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.StorageType.UniquePointer copy$default(com.apple.mediaservices.amskit.bindings.StorageType.UniquePointer r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.name
            L6:
                com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.StorageType.UniquePointer copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer r0 = new com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.StorageType.UniquePointer
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer r4 = (com.apple.mediaservices.amskit.bindings.StorageType.UniquePointer) r4
                java.lang.String r3 = r3.name
                java.lang.String r4 = r4.name
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public java.lang.String getAnnotation() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "@UniquePtr(\""
                r0.<init>(r1)
                java.lang.String r2 = r2.name
                java.lang.String r1 = "\")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }

        public final java.lang.String getName() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.name
                int r0 = r0.hashCode()
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public boolean isPointer() {
                r0 = this;
                boolean r0 = r0.isPointer
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "UniquePointer(name="
                r0.<init>(r1)
                java.lang.String r2 = r2.name
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StorageType$Value;", "Lcom/apple/mediaservices/amskit/bindings/StorageType;", "<init>", "()V", "isPointer", "", "()Z", "annotation", "", "getAnnotation", "()Ljava/lang/String;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Value implements com.apple.mediaservices.amskit.bindings.StorageType {
        public static final com.apple.mediaservices.amskit.bindings.StorageType.Value INSTANCE = null;
        private static final boolean isPointer = false;

        static {
                com.apple.mediaservices.amskit.bindings.StorageType$Value r0 = new com.apple.mediaservices.amskit.bindings.StorageType$Value
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.StorageType.Value.INSTANCE = r0
                return
        }

        private Value() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public java.lang.String getAnnotation() {
                r0 = this;
                java.lang.String r0 = ""
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.StorageType
        public boolean isPointer() {
                r0 = this;
                boolean r0 = com.apple.mediaservices.amskit.bindings.StorageType.Value.isPointer
                return r0
        }
    }

    java.lang.String getAnnotation();

    boolean isPointer();
}
