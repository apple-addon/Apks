package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/URL Handling/HTTPHeaderMap.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("std")
@org.bytedeco.javacpp.annotation.NoOffset
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 ¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IteratorPair;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "first", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;", "second", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"pair<AMSCore::IHTTPHeaderMap::iterator, AMSCore::IHTTPHeaderMap::iterator>"})
final class IteratorPair extends org.bytedeco.javacpp.Pointer {
    public IteratorPair() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator first();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Iterator second();
}
