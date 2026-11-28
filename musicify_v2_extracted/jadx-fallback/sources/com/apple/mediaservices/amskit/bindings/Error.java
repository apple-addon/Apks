package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Android/Java/JNIException.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Error"})
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B#\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0003\u0010\nB+\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0003\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J'\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J'\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J1\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\u0010\u001a\u00020\tH\u0097 J\t\u0010\u0011\u001a\u00020\tH\u0087 J\t\u0010\u0012\u001a\u00020\tH\u0087 J\t\u0010\u0006\u001a\u00020\u0013H\u0087 J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0087 J\t\u0010\u0014\u001a\u00020\tH\u0087 J\t\u0010\u0015\u001a\u00020\fH\u0087 J\b\u0010\u0016\u001a\u00020\u0017H\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Error;", "Lorg/bytedeco/javacpp/Pointer;", "pointer", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "cause", "code", "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;", "message", "", "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V", "allocate", "", "toString", "what", "toErrorChainString", "", "category", "getUserInfo", "toException", "Lcom/apple/mediaservices/amskit/AMSException;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Error extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.Error.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 J\t\u0010\b\u001a\u00020\u0005H\u0087 J\t\u0010\t\u001a\u00020\u0005H\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0005H\u0087 J\t\u0010\u0011\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0005H\u0087 J\t\u0010\u0013\u001a\u00020\u0005H\u0087 J\t\u0010\u0014\u001a\u00020\u0005H\u0087 J\t\u0010\u0015\u001a\u00020\u0005H\u0087 J\t\u0010\u0016\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0017\u001a\u00020\u00182\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u0087 ¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/Error$Companion;", "", "<init>", "()V", "generic", "", "bag", "channelLink", "webContainer", "network", "accounts", "mediaAPI", "jni", "fairplay", "dialog", "compression", "data", "metrics", "apple", "idms", "purchase", "icloud", "ageAssurance", "exceptionToError", "Lcom/apple/mediaservices/amskit/bindings/Error;", "throwable", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::accounts", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String accounts() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.accounts()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::ageAssurance", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String ageAssurance() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.ageAssurance()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::apple", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String apple() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.apple()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::bag", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String bag() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.bag()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::channelLink", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String channelLink() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.channelLink()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::compression", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String compression() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.compression()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::data", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String data() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.data()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::dialog", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String dialog() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.dialog()
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"toError"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::jni")
        public final com.apple.mediaservices.amskit.bindings.Error exceptionToError(@org.bytedeco.javacpp.annotation.Cast({"jthrowable"}) java.lang.Throwable r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.Error r0 = com.apple.mediaservices.amskit.bindings.Error.exceptionToError(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::fairplay", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String fairplay() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.fairplay()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::generic", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String generic() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.generic()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::icloud", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String icloud() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.icloud()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::idms", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String idms() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.idms()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::jni", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String jni() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.jni()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::mediaAPI", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String mediaAPI() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.mediaAPI()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::metrics", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String metrics() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.metrics()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::network", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String network() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.network()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::purchase", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String purchase() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.purchase()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"Error::Category::webContainer", "", ".name()"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final java.lang.String webContainer() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.Error.webContainer()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Error$Companion r0 = new com.apple.mediaservices.amskit.bindings.Error$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Error.Companion = r0
            return
    }

    public Error(com.apple.mediaservices.amskit.bindings.Error r2, com.apple.mediaservices.amskit.bindings.StdErrorCode r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "code"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "userInfo"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            if (r2 != 0) goto L18
            r1.allocate(r3, r4, r5)
            return
        L18:
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public Error(com.apple.mediaservices.amskit.bindings.Error r2, com.apple.mediaservices.amskit.bindings.StdErrorCode r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "code"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            if (r2 != 0) goto L13
            r1.allocate(r3, r4)
            return
        L13:
            r1.allocate(r2, r3, r4)
            return
    }

    public Error(org.bytedeco.javacpp.Pointer r2) {
            r1 = this;
            java.lang.String r0 = "pointer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::accounts", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String accounts();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::ageAssurance", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String ageAssurance();

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Error r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StdErrorCode r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Error r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StdErrorCode r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StdErrorCode r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StdErrorCode r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::apple", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String apple();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::bag", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String bag();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::channelLink", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String channelLink();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::compression", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String compression();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::data", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String data();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::dialog", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String dialog();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"toError"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::jni")
    public static final native com.apple.mediaservices.amskit.bindings.Error exceptionToError(@org.bytedeco.javacpp.annotation.Cast({"jthrowable"}) java.lang.Throwable r0);

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::fairplay", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String fairplay();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::generic", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String generic();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::icloud", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String icloud();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::idms", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String idms();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::jni", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String jni();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::mediaAPI", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String mediaAPI();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::metrics", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String metrics();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::network", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String network();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::purchase", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String purchase();

    @org.bytedeco.javacpp.annotation.Name({"Error::Category::webContainer", "", ".name()"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native java.lang.String webContainer();

    @org.bytedeco.javacpp.annotation.Name({"code().category().name"})
    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String category();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Optional
    public final native com.apple.mediaservices.amskit.bindings.Error cause();

    @org.bytedeco.javacpp.annotation.Cast({"int"})
    @org.bytedeco.javacpp.annotation.Name({"code().value"})
    public final native int code();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getUserInfo();

    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.NoException(true)
    public final native java.lang.String toErrorChainString();

    public com.apple.mediaservices.amskit.AMSException toException() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSException r0 = com.apple.mediaservices.amskit.bindings.ErrorKt.access$makeException(r0)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native java.lang.String toString();

    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.NoException(true)
    public final native java.lang.String what();
}
