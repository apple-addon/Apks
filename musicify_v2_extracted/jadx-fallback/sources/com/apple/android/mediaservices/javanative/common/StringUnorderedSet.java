package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"c++_shared"})
public class StringUnorderedSet {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::unordered_set<std::string>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class StringUnorderedSetNative extends org.bytedeco.javacpp.Pointer {
        public StringUnorderedSetNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public StringUnorderedSetNative(java.util.Set<java.lang.String> r2) {
                r1 = this;
                r1.<init>()
                r1.allocate()
                java.util.Iterator r2 = r2.iterator()
            La:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r2.next()
                java.lang.String r0 = (java.lang.String) r0
                r1.insert(r0)
                goto La
            L1a:
                return
        }

        public StringUnorderedSetNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public StringUnorderedSetNative(java.lang.String... r1) {
                r0 = this;
                r0.<init>()
                r0.allocate()
                r0.insert(r1)
                return
        }

        private native void allocate();

        public com.apple.android.mediaservices.javanative.common.StringUnorderedSet.StringUnorderedSetNative insert(java.lang.String... r3) {
                r2 = this;
                r0 = 0
            L1:
                int r1 = r3.length
                if (r0 >= r1) goto Lc
                r1 = r3[r0]
                r2.insert(r1)
                int r0 = r0 + 1
                goto L1
            Lc:
                return r2
        }

        public native void insert(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native long size();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public StringUnorderedSet() {
            r0 = this;
            r0.<init>()
            return
    }
}
