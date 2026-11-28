package com.apple.android.music.foothill.javanative;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class KDInterfacePublic {

    /* JADX INFO: renamed from: a */
    public static final Companion f44338a = new Companion(0);

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"KDInterfacePublic.h"}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$Companion;", "", "<init>", "()V", "", "androidIDData", "", "androidIDSize", "KDSetAndroidID", "([BI)I", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i10) {
            this();
        }

        public final native int KDSetAndroidID(@Cast({"const unsigned char*"}) byte[] androidIDData, int androidIDSize);

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$KDDecryptRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"KDDecryptRef"})
    public static final class KDDecryptRef extends Pointer {
        public KDDecryptRef() {
            allocate();
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/KDInterfacePublic$KDExchangeRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"KDExchangeRef"})
    public static final class KDExchangeRef extends Pointer {
        public KDExchangeRef() {
            allocate();
        }

        private final native void allocate();
    }
}
