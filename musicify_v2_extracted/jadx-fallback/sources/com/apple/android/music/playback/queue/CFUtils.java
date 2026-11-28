package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CFUtils {

    /* JADX INFO: compiled from: MusicApp */
    public static class AutoreleasePool<T extends org.bytedeco.javacpp.Pointer> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        java.util.ArrayList<T> toDeallocate;

        public AutoreleasePool() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.toDeallocate = r0
                return
        }

        public <RealT extends org.bytedeco.javacpp.Pointer> RealT autoRelease(T r1) {
                r0 = this;
                if (r1 == 0) goto L7
                java.util.ArrayList<T extends org.bytedeco.javacpp.Pointer> r0 = r0.toDeallocate
                r0.add(r1)
            L7:
                return r1
        }

        public void releaseAll() {
                r3 = this;
                java.util.ArrayList<T extends org.bytedeco.javacpp.Pointer> r0 = r3.toDeallocate
                java.util.Iterator r0 = r0.iterator()
            L6:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L1c
                java.lang.Object r1 = r0.next()
                org.bytedeco.javacpp.Pointer r1 = (org.bytedeco.javacpp.Pointer) r1
                boolean r2 = r1.isNull()
                if (r2 != 0) goto L6
                r1.deallocate()
                goto L6
            L1c:
                java.util.ArrayList<T extends org.bytedeco.javacpp.Pointer> r3 = r3.toDeallocate
                r3.clear()
                return
        }
    }

    static java.lang.Boolean getBoolean(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2, java.lang.Boolean r3) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L1b
            com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r3 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r3.<init>(r1)
            boolean r1 = r3.booleanValue()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.deallocate()
            return r1
        L1b:
            return r3
    }

    static int getInteger(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2, int r3) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L17
            com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r3.<init>(r1)
            int r1 = r3.intValue()
            r3.deallocate()
            return r1
        L17:
            return r3
    }

    static java.lang.String getString(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2, java.lang.String r3) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L17
            com.apple.android.mediaservices.javanative.common.CFTypes$CFString r3 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFString
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r3.<init>(r1)
            java.lang.String r1 = r3.toString()
            r3.deallocate()
            return r1
        L17:
            return r3
    }
}
