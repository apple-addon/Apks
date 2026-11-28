package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVPerson.h"}, link = {"androidappmusic"})
@Namespace("")
public class SVPersonNative {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVPerson"})
    public static class SVPersonNativeInstance extends SVEntityNative.SVEntityNativeInstance {
        @ByVal
        @Name({"std::make_shared<SVPerson>"})
        @Namespace("")
        public static native SVPersonSRef create(@Const @StdString String str, @Const @StdString String str2, @Const @StdString String str3, @Const @StdString String str4, @Const @StdString String str5);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVPerson>"})
    public static class SVPersonSRef extends Pointer {
        public native SVPersonNativeInstance get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::shared_ptr<SVPerson>>"})
    public static class SVPersonVector extends Pointer {
        public SVPersonVector() {
            allocate();
        }

        private native void allocate();

        @Name({"clear"})
        public native void clear();

        @ByRef
        @Name({"operator[]"})
        public native SVPersonSRef get(@Cast({"size_t"}) long j10);

        @Name({"empty"})
        public native boolean isEmpty();

        @Name({"push_back"})
        public native void pushBack(@ByRef @Const SVPersonSRef sVPersonSRef);

        public native long size();
    }
}
