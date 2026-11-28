package com.apple.android.mediaservices.javanative.common;

import java.util.Iterator;
import java.util.Set;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"c++_shared"})
public class StringUnorderedSet {
    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::unordered_set<std::string>"})
    @Namespace("")
    public static class StringUnorderedSetNative extends Pointer {
        public StringUnorderedSetNative(String... strArr) {
            allocate();
            insert(strArr);
        }

        private native void allocate();

        public StringUnorderedSetNative insert(String... strArr) {
            for (String str : strArr) {
                insert(str);
            }
            return this;
        }

        public native void insert(@StdString String str);

        public native long size();

        public StringUnorderedSetNative(Set<String> set) {
            allocate();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                insert(it.next());
            }
        }

        public StringUnorderedSetNative() {
            allocate();
        }

        public StringUnorderedSetNative(Pointer pointer) {
            super(pointer);
        }
    }
}
