package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"Data.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class Data {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Data"})
    public static class DataNative extends Pointer {
        @Name({"appendBytes"})
        public native void appendBytes(@Cast({"const void*"}) byte[] bArr, int i10);

        @Const
        @Name({"bytes"})
        public native Pointer getBytes();

        @Name({"length"})
        public native long getLength();

        public byte[] toBytes() {
            if (getLength() <= 0) {
                return null;
            }
            int length = (int) getLength();
            byte[] bArr = new byte[length];
            getBytes().position(0L).limit(length).asByteBuffer().get(bArr);
            return bArr;
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public String toString() {
            if (getLength() <= 0) {
                return null;
            }
            int length = (int) getLength();
            byte[] bArr = new byte[length];
            getBytes().position(0L).limit(length).asByteBuffer().get(bArr);
            return new String(bArr);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::Data>"})
    @Namespace("")
    public static class DataPtr extends Pointer {
        @ByVal
        @Name({"mediaplatform::Data::create"})
        @Namespace("")
        public static native DataPtr create();

        @ByVal
        @Name({"mediaplatform::Data::create"})
        @Namespace("")
        public static native DataPtr create(int i10);

        @ByVal
        @Name({"mediaplatform::Data::create"})
        @Namespace("")
        public static native DataPtr create(@Cast({"const void*"}) byte[] bArr, int i10, boolean z10);

        public native DataNative get();
    }

    static {
        Loader.load();
    }
}
