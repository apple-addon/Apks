package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/URL.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\t\u0010\t\u001a\u00020\nH\u0086 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getStringRepresentation", "", "toURL", "Ljava/net/URL;", "toURL$AMSKit_fullRelease", "deswizzle", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"URL"})
public final class AMSURL extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.AMSURL.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;", "", "<init>", "()V", "parse", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;", "urlString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.ByVal
        public final com.apple.mediaservices.amskit.bindings.ExpectedAMSURL parse(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r0 = com.apple.mediaservices.amskit.bindings.AMSURL.parse(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.AMSURL$Companion r0 = new com.apple.mediaservices.amskit.bindings.AMSURL$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.AMSURL.Companion = r0
            return
    }

    public AMSURL() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedAMSURL parse(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    public final native void deswizzle();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getStringRepresentation();

    public final java.net.URL toURL$AMSKit_fullRelease() {
            r1 = this;
            java.net.URL r0 = new java.net.URL
            java.lang.String r1 = r1.getStringRepresentation()
            r0.<init>(r1)
            return r0
    }
}
