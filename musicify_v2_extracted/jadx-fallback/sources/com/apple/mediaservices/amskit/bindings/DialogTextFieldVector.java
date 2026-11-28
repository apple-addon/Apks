package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Dialog Handling/DialogTextField.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("")
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\n\u001a\u00020\u000bH\u0096 J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0096 J\u0013\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u0003H\u0097 J\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0097 ¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "values", "", "<init>", "(Ljava/util/Collection;)V", "allocate", "", "size", "", "reserve", "i", "pushBack", "dialogAction", "at", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"std::vector<AMSCore::DialogTextField>"})
public final class DialogTextFieldVector extends org.bytedeco.javacpp.Pointer implements com.apple.mediaservices.amskit.bindings.IMutableNativeVector<com.apple.mediaservices.amskit.bindings.DialogTextField> {
    public DialogTextFieldVector(java.util.Collection<? extends com.apple.mediaservices.amskit.bindings.DialogTextField> r3) {
            r2 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.allocate()
            int r0 = r3.size()
            long r0 = (long) r0
            r2.reserve(r0)
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            com.apple.mediaservices.amskit.bindings.DialogTextField r0 = (com.apple.mediaservices.amskit.bindings.DialogTextField) r0
            r2.pushBack2(r0)
            goto L17
        L27:
            return
    }

    private final native void allocate();

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.DialogTextField at(long r1);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public /* bridge */ /* synthetic */ java.lang.Object at(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogTextField r0 = r0.at(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Name({"push_back"})
    /* JADX INFO: renamed from: pushBack, reason: avoid collision after fix types in other method */
    public native void pushBack2(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogTextField r1);

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    public /* bridge */ /* synthetic */ void pushBack(com.apple.mediaservices.amskit.bindings.DialogTextField r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogTextField r1 = (com.apple.mediaservices.amskit.bindings.DialogTextField) r1
            r0.pushBack2(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    public native void reserve(long r1);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public native long size();
}
