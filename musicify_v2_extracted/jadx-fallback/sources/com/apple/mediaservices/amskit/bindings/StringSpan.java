package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::span<const std::string_view>"})
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\t\u0010\n\u001a\u00020\fH\u0096 J\u0013\u0010\r\u001a\u00020\u00032\b\b\u0001\u0010\u000e\u001a\u00020\fH\u0097 ¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "Lcom/apple/mediaservices/amskit/bindings/StringView;", "vec", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/StringView;)V", "allocate", "", "item", "size", "", "", "at", "i", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public final class StringSpan extends org.bytedeco.javacpp.Pointer implements com.apple.mediaservices.amskit.bindings.INativeVector<com.apple.mediaservices.amskit.bindings.StringView> {
    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    public StringSpan(com.apple.mediaservices.amskit.bindings.StringView r2) {
            r1 = this;
            java.lang.String r0 = "vec"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r0 = 1
            r1.allocate(r2, r0)
            return
    }

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.StringView r1, @org.bytedeco.javacpp.annotation.ByVal int r2);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator[]"})
    public native com.apple.mediaservices.amskit.bindings.StringView at(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.StringView at(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.StringView r0 = r0.at(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public native long size();
}
