package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\f\r\u000eJ\r\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000H'¢\u0006\u0002\u0010\u0004J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n\u0082\u0001\u0002\u000f\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected;", "T", "", "getOrThrow", "()Ljava/lang/Object;", "getOrNull", "exceptionOrNull", "Lcom/apple/mediaservices/amskit/AMSException;", "isFailure", "", "()Z", "isSuccess", "Failure", "Success", "Companion", "Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;", "Lcom/apple/mediaservices/amskit/bindings/Expected$Success;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Expected<T> {
    public static final com.apple.mediaservices.amskit.bindings.Expected.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJe\u0010\u0016\u001a\u00028\u0001\"\u000e\b\u0001\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0002\u0010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u0012H\u0081\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;", "", "<init>", "()V", "T", "Lcom/apple/mediaservices/amskit/AMSException;", "exception", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "failure", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "value", "success", "(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "ConcreteType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Error;", "error", "Lkotlin/Function0;", "block", "toConcreteTypeCatching$AMSKit_fullRelease", "(Loi/l;Loi/l;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "toConcreteTypeCatching", "runCatching", "(Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected.Companion $$INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = new com.apple.mediaservices.amskit.bindings.Expected$Companion
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.Expected.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final <T> com.apple.mediaservices.amskit.bindings.Expected<T> failure(com.apple.mediaservices.amskit.AMSException r1) {
                r0 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
                r0.<init>(r1)
                return r0
        }

        public final <T> com.apple.mediaservices.amskit.bindings.Expected<T> runCatching(p308oi.a<? extends T> r10) {
                r9 = this;
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.Object r10 = r10.invoke()     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amskit.AMSException -> L12
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amskit.AMSException -> L12
                return r9
            Le:
                r0 = move-exception
                r10 = r0
                r5 = r10
                goto L15
            L12:
                r0 = move-exception
                r10 = r0
                goto L2a
            L15:
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                r7 = 40
                r8 = 0
                java.lang.String r3 = "unknown jni error"
                r4 = 0
                r6 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                goto L2e
            L2a:
                com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r10)
            L2e:
                return r9
        }

        public final <T> com.apple.mediaservices.amskit.bindings.Expected<T> success(T r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = new com.apple.mediaservices.amskit.bindings.Expected$Success
                r0.<init>(r1)
                return r0
        }

        public final <ConcreteType extends com.apple.mediaservices.amskit.bindings.NativeExpected<T>, T> ConcreteType toConcreteTypeCatching$AMSKit_fullRelease(p308oi.l<? super T, ? extends ConcreteType> r1, p308oi.l<? super com.apple.mediaservices.amskit.bindings.Error, ? extends ConcreteType> r2, p308oi.a<? extends com.apple.mediaservices.amskit.bindings.Expected<T>> r3) {
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "error"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.Object r0 = r3.invoke()     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0     // Catch: java.lang.Throwable -> L2c
                boolean r3 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L2c
                if (r3 == 0) goto L2e
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.bindings.Error r0 = r1.exceptionToError(r0)     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r0 = r2.invoke(r0)     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.bindings.NativeExpected r0 = (com.apple.mediaservices.amskit.bindings.NativeExpected) r0     // Catch: java.lang.Throwable -> L2c
                return r0
            L2c:
                r0 = move-exception
                goto L45
            L2e:
                boolean r3 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L2c
                if (r3 == 0) goto L3f
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L2c
                java.lang.Object r0 = r1.invoke(r0)     // Catch: java.lang.Throwable -> L2c
                com.apple.mediaservices.amskit.bindings.NativeExpected r0 = (com.apple.mediaservices.amskit.bindings.NativeExpected) r0     // Catch: java.lang.Throwable -> L2c
                return r0
            L3f:
                ai.n r0 = new ai.n     // Catch: java.lang.Throwable -> L2c
                r0.<init>()     // Catch: java.lang.Throwable -> L2c
                throw r0     // Catch: java.lang.Throwable -> L2c
            L45:
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r0 = r1.exceptionToError(r0)
                java.lang.Object r0 = r2.invoke(r0)
                com.apple.mediaservices.amskit.bindings.NativeExpected r0 = (com.apple.mediaservices.amskit.bindings.NativeExpected) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;", "T", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "exception", "Lcom/apple/mediaservices/amskit/AMSException;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSException;)V", "getException", "()Lcom/apple/mediaservices/amskit/AMSException;", "getOrThrow", "()Ljava/lang/Object;", "getOrNull", "exceptionOrNull", "isFailure", "", "()Z", "isSuccess", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure<T> implements com.apple.mediaservices.amskit.bindings.Expected<T> {
        private final com.apple.mediaservices.amskit.AMSException exception;
        private final boolean isFailure;
        private final boolean isSuccess;

        public Failure(com.apple.mediaservices.amskit.AMSException r2) {
                r1 = this;
                java.lang.String r0 = "exception"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.exception = r2
                r2 = 1
                r1.isFailure = r2
                return
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public com.apple.mediaservices.amskit.AMSException exceptionOrNull() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException r0 = r0.exception
                return r0
        }

        public final com.apple.mediaservices.amskit.AMSException getException() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException r0 = r0.exception
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrNull() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrThrow() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException r0 = r0.exception
                throw r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public boolean isFailure() {
                r0 = this;
                boolean r0 = r0.isFailure
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public boolean isSuccess() {
                r0 = this;
                boolean r0 = r0.isSuccess
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Expected.Failure("
                r1.<init>(r2)
                com.apple.mediaservices.amskit.AMSException r3 = r3.exception
                r1.append(r3)
                r3 = 41
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0007J\r\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Success;", "T", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getOrThrow", "getOrNull", "exceptionOrNull", "Lcom/apple/mediaservices/amskit/AMSException;", "isFailure", "", "()Z", "isSuccess", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success<T> implements com.apple.mediaservices.amskit.bindings.Expected<T> {
        private final boolean isFailure;
        private final boolean isSuccess;
        private final T value;

        public Success(T r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                r1 = 1
                r0.isSuccess = r1
                return
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public com.apple.mediaservices.amskit.AMSException exceptionOrNull() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrNull() {
                r0 = this;
                T r0 = r0.value
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrThrow() {
                r0 = this;
                T r0 = r0.value
                return r0
        }

        public final T getValue() {
                r0 = this;
                T r0 = r0.value
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public boolean isFailure() {
                r0 = this;
                boolean r0 = r0.isFailure
                return r0
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public boolean isSuccess() {
                r0 = this;
                boolean r0 = r0.isSuccess
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Expected.Success("
                r1.<init>(r2)
                T r3 = r3.value
                r1.append(r3)
                r3 = 41
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion.$$INSTANCE
            com.apple.mediaservices.amskit.bindings.Expected.Companion = r0
            return
    }

    com.apple.mediaservices.amskit.AMSException exceptionOrNull();

    T getOrNull();

    T getOrThrow() throws com.apple.mediaservices.amskit.AMSException;

    boolean isFailure();

    boolean isSuccess();
}
