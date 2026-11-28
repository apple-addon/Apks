package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class KDInterfacePublic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.foothill.javanative.KDInterfacePublic.Companion f43124a = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {"KDInterfacePublic.h"}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$Companion;", "", "<init>", "()V", "", "androidIDData", "", "androidIDSize", "KDSetAndroidID", "([BI)I", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final native int KDSetAndroidID(@org.bytedeco.javacpp.annotation.Cast({"const unsigned char*"}) byte[] r1, int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$KDDecryptRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"KDDecryptRef"})
    public static final class KDDecryptRef extends org.bytedeco.javacpp.Pointer {
        public KDDecryptRef() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$KDExchangeRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"KDExchangeRef"})
    public static final class KDExchangeRef extends org.bytedeco.javacpp.Pointer {
        public KDExchangeRef() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();
    }

    static {
            com.apple.android.music.foothill.javanative.KDInterfacePublic$Companion r0 = new com.apple.android.music.foothill.javanative.KDInterfacePublic$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.foothill.javanative.KDInterfacePublic.f43124a = r0
            return
    }
}
