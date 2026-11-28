package com.apple.mediaservices.amskit.bindings;

import ai.C8537n;
import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\f\r\u000eJ\r\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000H'¢\u0006\u0002\u0010\u0004J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n\u0082\u0001\u0002\u000f\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected;", "T", "", "getOrThrow", "()Ljava/lang/Object;", "getOrNull", "exceptionOrNull", "Lcom/apple/mediaservices/amskit/AMSException;", "isFailure", "", "()Z", "isSuccess", "Failure", "Success", "Companion", "Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;", "Lcom/apple/mediaservices/amskit/bindings/Expected$Success;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface Expected<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJe\u0010\u0016\u001a\u00028\u0001\"\u000e\b\u0001\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00020\r\"\u0004\b\u0002\u0010\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u0012H\u0081\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;", "", "<init>", "()V", "T", "Lcom/apple/mediaservices/amskit/AMSException;", "exception", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "failure", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "value", BaseResponse.SUCCESS, "(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "ConcreteType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Error;", "error", "Lkotlin/Function0;", "block", "toConcreteTypeCatching$AMSKit_fullRelease", "(Loi/l;Loi/l;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "toConcreteTypeCatching", "runCatching", "(Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final <T> Expected<T> failure(AMSException exception) {
            C19981l.m26525g(exception, "exception");
            return new Failure(exception);
        }

        public final <T> Expected<T> runCatching(InterfaceC21222a<? extends T> block) {
            C19981l.m26525g(block, "block");
            try {
                return success(block.invoke());
            } catch (AMSException e10) {
                return failure(e10);
            } catch (Throwable th2) {
                return failure(new AMSException(AMSException.ErrorCode.jniError, AMSException.Category.Jni, "unknown jni error", (String) null, th2, (AMSAnyMap) null, 40, (C19976g) null));
            }
        }

        public final <T> Expected<T> success(T value) {
            return new Success(value);
        }

        public final <ConcreteType extends NativeExpected<T>, T> ConcreteType toConcreteTypeCatching$AMSKit_fullRelease(InterfaceC21233l<? super T, ? extends ConcreteType> value, InterfaceC21233l<? super Error, ? extends ConcreteType> error, InterfaceC21222a<? extends Expected<T>> block) {
            C19981l.m26525g(value, "value");
            C19981l.m26525g(error, "error");
            C19981l.m26525g(block, "block");
            try {
                Expected<T> expectedInvoke = block.invoke();
                if (expectedInvoke instanceof Failure) {
                    return error.invoke(Error.INSTANCE.exceptionToError(((Failure) expectedInvoke).getException()));
                }
                if (expectedInvoke instanceof Success) {
                    return value.invoke((Object) ((Success) expectedInvoke).getValue());
                }
                throw new C8537n();
            } catch (Throwable th2) {
                return error.invoke(Error.INSTANCE.exceptionToError(th2));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;", "T", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "exception", "Lcom/apple/mediaservices/amskit/AMSException;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSException;)V", "getException", "()Lcom/apple/mediaservices/amskit/AMSException;", "getOrThrow", "()Ljava/lang/Object;", "getOrNull", "exceptionOrNull", "isFailure", "", "()Z", "isSuccess", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Failure<T> implements Expected<T> {
        private final AMSException exception;
        private final boolean isFailure;
        private final boolean isSuccess;

        public Failure(AMSException exception) {
            C19981l.m26525g(exception, "exception");
            this.exception = exception;
            this.isFailure = true;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: exceptionOrNull, reason: from getter */
        public AMSException getException() {
            return this.exception;
        }

        public final AMSException getException() {
            return this.exception;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrNull() {
            return null;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrThrow() {
            throw this.exception;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: isFailure, reason: from getter */
        public boolean getIsFailure() {
            return this.isFailure;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: isSuccess, reason: from getter */
        public boolean getIsSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected.Failure(" + this.exception + ')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0007J\r\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Expected$Success;", "T", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getOrThrow", "getOrNull", "exceptionOrNull", "Lcom/apple/mediaservices/amskit/AMSException;", "isFailure", "", "()Z", "isSuccess", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Success<T> implements Expected<T> {
        private final boolean isFailure;
        private final boolean isSuccess = true;
        private final T value;

        public Success(T t9) {
            this.value = t9;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: exceptionOrNull */
        public AMSException getException() {
            return null;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrNull() {
            return this.value;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        public T getOrThrow() {
            return this.value;
        }

        public final T getValue() {
            return this.value;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: isFailure, reason: from getter */
        public boolean getIsFailure() {
            return this.isFailure;
        }

        @Override // com.apple.mediaservices.amskit.bindings.Expected
        /* JADX INFO: renamed from: isSuccess, reason: from getter */
        public boolean getIsSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected.Success(" + this.value + ')');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: exceptionOrNull */
    AMSException getException();

    T getOrNull();

    T getOrThrow() throws AMSException;

    /* JADX INFO: renamed from: isFailure */
    boolean getIsFailure();

    /* JADX INFO: renamed from: isSuccess */
    boolean getIsSuccess();
}
