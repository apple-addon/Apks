package com.apple.mediaservices.amskit.bindings;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/URL Handling/URL.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\t\u0010\t\u001a\u00020\nH\u0086 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getStringRepresentation", "", "toURL", "Ljava/net/URL;", "toURL$AMSKit_fullRelease", "deswizzle", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"URL"})
public final class AMSURL extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AMSURL$Companion;", "", "<init>", "()V", "parse", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;", "urlString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @ByVal
        public final ExpectedAMSURL parse(@StdString String urlString) {
            return AMSURL.parse(urlString);
        }

        private Companion() {
        }
    }

    @ByVal
    public static final native ExpectedAMSURL parse(@StdString String str);

    public final native void deswizzle();

    @StdString
    public final native String getStringRepresentation();

    public final URL toURL$AMSKit_fullRelease() {
        return new URL(getStringRepresentation());
    }
}
