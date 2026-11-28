package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@Name({"AMSCore::Error"})
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B#\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0003\u0010\nB+\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0003\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J'\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J'\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J1\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\u0010\u001a\u00020\tH\u0097 J\t\u0010\u0011\u001a\u00020\tH\u0087 J\t\u0010\u0012\u001a\u00020\tH\u0087 J\t\u0010\u0006\u001a\u00020\u0013H\u0087 J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0087 J\t\u0010\u0014\u001a\u00020\tH\u0087 J\t\u0010\u0015\u001a\u00020\fH\u0087 J\b\u0010\u0016\u001a\u00020\u0017H\u0016¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Error;", "Lorg/bytedeco/javacpp/Pointer;", "pointer", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "cause", "code", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "message", "", "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V", "allocate", "", "toString", "what", "toErrorChainString", "", "category", "getUserInfo", "toException", "Lcom/apple/mediaservices/amskit/AMSException;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class Error extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 J\t\u0010\b\u001a\u00020\u0005H\u0087 J\t\u0010\t\u001a\u00020\u0005H\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0005H\u0087 J\t\u0010\u0011\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0005H\u0087 J\t\u0010\u0013\u001a\u00020\u0005H\u0087 J\t\u0010\u0014\u001a\u00020\u0005H\u0087 J\t\u0010\u0015\u001a\u00020\u0005H\u0087 J\t\u0010\u0016\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0087 ¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Error$Companion;", "", "<init>", "()V", "generic", "", "bag", "channelLink", "webContainer", "network", "accounts", "mediaAPI", "jni", "fairplay", "dialog", "compression", "data", "metrics", "apple", "idms", "purchase", "icloud", "ageAssurance", "exceptionToError", "Lcom/apple/mediaservices/amskit/bindings/Error;", "throwable", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @Name({"Error::Category::accounts", "", ".name()"})
        @Namespace("::AMSCore")
        public final String accounts() {
            return Error.accounts();
        }

        @Name({"Error::Category::ageAssurance", "", ".name()"})
        @Namespace("::AMSCore")
        public final String ageAssurance() {
            return Error.ageAssurance();
        }

        @Name({"Error::Category::apple", "", ".name()"})
        @Namespace("::AMSCore")
        public final String apple() {
            return Error.apple();
        }

        @Name({"Error::Category::bag", "", ".name()"})
        @Namespace("::AMSCore")
        public final String bag() {
            return Error.bag();
        }

        @Name({"Error::Category::channelLink", "", ".name()"})
        @Namespace("::AMSCore")
        public final String channelLink() {
            return Error.channelLink();
        }

        @Name({"Error::Category::compression", "", ".name()"})
        @Namespace("::AMSCore")
        public final String compression() {
            return Error.compression();
        }

        @Name({"Error::Category::data", "", ".name()"})
        @Namespace("::AMSCore")
        public final String data() {
            return Error.data();
        }

        @Name({"Error::Category::dialog", "", ".name()"})
        @Namespace("::AMSCore")
        public final String dialog() {
            return Error.dialog();
        }

        @ByVal
        @Name({"toError"})
        @Namespace("::AMSCore::jni")
        public final Error exceptionToError(@Cast({"jthrowable"}) Throwable throwable) {
            return Error.exceptionToError(throwable);
        }

        @Name({"Error::Category::fairplay", "", ".name()"})
        @Namespace("::AMSCore")
        public final String fairplay() {
            return Error.fairplay();
        }

        @Name({"Error::Category::generic", "", ".name()"})
        @Namespace("::AMSCore")
        public final String generic() {
            return Error.generic();
        }

        @Name({"Error::Category::icloud", "", ".name()"})
        @Namespace("::AMSCore")
        public final String icloud() {
            return Error.icloud();
        }

        @Name({"Error::Category::idms", "", ".name()"})
        @Namespace("::AMSCore")
        public final String idms() {
            return Error.idms();
        }

        @Name({"Error::Category::jni", "", ".name()"})
        @Namespace("::AMSCore")
        public final String jni() {
            return Error.jni();
        }

        @Name({"Error::Category::mediaAPI", "", ".name()"})
        @Namespace("::AMSCore")
        public final String mediaAPI() {
            return Error.mediaAPI();
        }

        @Name({"Error::Category::metrics", "", ".name()"})
        @Namespace("::AMSCore")
        public final String metrics() {
            return Error.metrics();
        }

        @Name({"Error::Category::network", "", ".name()"})
        @Namespace("::AMSCore")
        public final String network() {
            return Error.network();
        }

        @Name({"Error::Category::purchase", "", ".name()"})
        @Namespace("::AMSCore")
        public final String purchase() {
            return Error.purchase();
        }

        @Name({"Error::Category::webContainer", "", ".name()"})
        @Namespace("::AMSCore")
        public final String webContainer() {
            return Error.webContainer();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Error(Pointer pointer) {
        super(pointer);
        C19981l.m26525g(pointer, "pointer");
    }

    @Name({"Error::Category::accounts", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String accounts();

    @Name({"Error::Category::ageAssurance", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String ageAssurance();

    private final native void allocate(@ByVal Error cause, @ByVal StdErrorCode code, @ByVal AMSAnyMapImpl userInfo, @ByVal @StdString String message);

    private final native void allocate(@ByVal Error cause, @ByVal StdErrorCode code, @ByVal @StdString String message);

    private final native void allocate(@ByVal StdErrorCode code, @ByVal AMSAnyMapImpl userInfo, @ByVal @StdString String message);

    private final native void allocate(@ByVal StdErrorCode code, @ByVal @StdString String message);

    @Name({"Error::Category::apple", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String apple();

    @Name({"Error::Category::bag", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String bag();

    @Name({"Error::Category::channelLink", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String channelLink();

    @Name({"Error::Category::compression", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String compression();

    @Name({"Error::Category::data", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String data();

    @Name({"Error::Category::dialog", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String dialog();

    @ByVal
    @Name({"toError"})
    @Namespace("::AMSCore::jni")
    public static final native Error exceptionToError(@Cast({"jthrowable"}) Throwable th2);

    @Name({"Error::Category::fairplay", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String fairplay();

    @Name({"Error::Category::generic", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String generic();

    @Name({"Error::Category::icloud", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String icloud();

    @Name({"Error::Category::idms", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String idms();

    @Name({"Error::Category::jni", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String jni();

    @Name({"Error::Category::mediaAPI", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String mediaAPI();

    @Name({"Error::Category::metrics", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String metrics();

    @Name({"Error::Category::network", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String network();

    @Name({"Error::Category::purchase", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String purchase();

    @Name({"Error::Category::webContainer", "", ".name()"})
    @Namespace("::AMSCore")
    public static final native String webContainer();

    @Name({"code().category().name"})
    @StdString
    public final native String category();

    @ByVal
    @Optional
    public final native Error cause();

    @Cast({"int"})
    @Name({"code().value"})
    public final native int code();

    @ByVal
    public final native AMSAnyMapImpl getUserInfo();

    @StdString
    @NoException(true)
    public final native String toErrorChainString();

    public AMSException toException() {
        return ErrorKt.makeException(this);
    }

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    @StdString
    @NoException(true)
    public native String toString();

    @StdString
    @NoException(true)
    public final native String what();

    public Error(Error error, StdErrorCode code, String message) {
        C19981l.m26525g(code, "code");
        C19981l.m26525g(message, "message");
        if (error == null) {
            allocate(code, message);
        } else {
            allocate(error, code, message);
        }
    }

    public Error(Error error, StdErrorCode code, AMSAnyMapImpl userInfo, String message) {
        C19981l.m26525g(code, "code");
        C19981l.m26525g(userInfo, "userInfo");
        C19981l.m26525g(message, "message");
        if (error == null) {
            allocate(code, userInfo, message);
        } else {
            allocate(error, code, userInfo, message);
        }
    }
}
