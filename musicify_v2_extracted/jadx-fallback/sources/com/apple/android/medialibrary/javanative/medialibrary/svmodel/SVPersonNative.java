package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVPerson.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVPersonNative {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVPerson"})
    public static class SVPersonNativeInstance extends com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance {
        public SVPersonNativeInstance() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVPerson>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative.SVPersonSRef create(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVPerson>"})
    public static class SVPersonSRef extends org.bytedeco.javacpp.Pointer {
        public SVPersonSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative.SVPersonNativeInstance get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<SVPerson>>"})
    public static class SVPersonVector extends org.bytedeco.javacpp.Pointer {
        public SVPersonVector() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.Name({"clear"})
        public native void clear();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative.SVPersonSRef get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        @org.bytedeco.javacpp.annotation.Name({"push_back"})
        public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative.SVPersonSRef r1);

        public native long size();
    }

    public SVPersonNative() {
            r0 = this;
            r0.<init>()
            return
    }
}
