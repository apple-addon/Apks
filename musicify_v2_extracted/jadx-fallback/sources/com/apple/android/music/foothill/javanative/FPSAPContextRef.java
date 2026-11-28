package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayStructuresPublic.h", "FairPlayInterfacePublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@org.bytedeco.javacpp.annotation.Name({"FPSAPContextRef"})
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPSAPContextRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPSAPContextRef extends org.bytedeco.javacpp.Pointer {
    public FPSAPContextRef() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();
}
