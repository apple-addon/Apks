package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"CoreFoundation/CFArray.h", "CoreFoundation/CFDictionary.h", "CFRetainSupport.h", "CFNumber.h", "CFDictionary.h", "CFData.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.NoException
public class CFTypes {
    private static final java.lang.String TAG = "CFTypes";
    public static final int kCFNumberCFIndexType = 14;
    public static final int kCFNumberCharType = 7;
    public static final int kCFNumberDoubleType = 13;
    public static final int kCFNumberFloat32Type = 5;
    public static final int kCFNumberFloat64Type = 6;
    public static final int kCFNumberFloatType = 12;
    public static final int kCFNumberIntType = 9;
    public static final int kCFNumberLongLongType = 11;
    public static final int kCFNumberLongType = 10;
    public static final int kCFNumberMaxType = 16;
    public static final int kCFNumberSInt16Type = 2;
    public static final int kCFNumberSInt32Type = 3;
    public static final int kCFNumberSInt64Type = 4;
    public static final int kCFNumberSInt8Type = 1;
    public static final int kCFNumberShortType = 8;
    public static final int kCFStringEncodingASCII = 1536;
    public static final int kCFStringEncodingISOLatin1 = 513;
    public static final int kCFStringEncodingMacRoman = 0;
    public static final int kCFStringEncodingNextStepLatin = 2817;
    public static final int kCFStringEncodingNonLossyASCII = 3071;
    public static final int kCFStringEncodingUTF16 = 256;
    public static final int kCFStringEncodingUTF16BE = 268435712;
    public static final int kCFStringEncodingUTF16LE = 335544576;
    public static final int kCFStringEncodingUTF32 = 201326848;
    public static final int kCFStringEncodingUTF32BE = 402653440;
    public static final int kCFStringEncodingUTF32LE = 469762304;
    public static final int kCFStringEncodingUTF8 = 134217984;
    public static final int kCFStringEncodingUnicode = 256;
    public static final int kCFStringEncodingWindowsLatin1 = 1280;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Opaque
    @org.bytedeco.javacpp.annotation.Name({"CFArrayRef"})
    public static class CFArray extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType implements java.lang.Iterable<org.bytedeco.javacpp.Pointer>, java.util.RandomAccess {
        public CFArray() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFArray(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"static_cast<CFArrayRef>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFArray castToCFArray(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.mediaservices.javanative.common.CFTypes.CFType r0);

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFArray createMutable() {
                r0 = 16
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = createMutable(r0)
                return r0
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFArray createMutable(int r3) {
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
                r1 = 0
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArrayCallBacks r2 = com.apple.android.mediaservices.javanative.common.CFTypes.kCFTypeArrayCallBacks()
                org.bytedeco.javacpp.Pointer r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayCreateMutable(r1, r3, r2)
                r0.<init>(r3)
                return r0
        }

        public void add(com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayAppendValue(r0, r1)
                return
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r0 = this;
                java.util.List r0 = r0.asList()
                return r0
        }

        public java.util.List<?> asList() {
                r4 = this;
                long r0 = r4.size()
                int r0 = (int) r0
                if (r0 < 0) goto L27
                if (r0 != 0) goto Lc
                java.util.List r4 = java.util.Collections.EMPTY_LIST
                return r4
            Lc:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
            L12:
                if (r2 >= r0) goto L26
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r3 = r4.get(r2)
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r3 = r3.narrow()
                java.lang.Object r3 = r3.asJavaType()
                r1.add(r3)
                int r2 = r2 + 1
                goto L12
            L26:
                return r1
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "Array too large"
                r4.<init>(r0)
                throw r4
        }

        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType get(int r3) {
                r2 = this;
                long r0 = (long) r3
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetValueAtIndex(r2, r0)
                return r2
        }

        @Override // java.lang.Iterable
        public java.util.Iterator<org.bytedeco.javacpp.Pointer> iterator() {
                r1 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArrayIterator r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArrayIterator
                r0.<init>(r1)
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }

        public long size() {
                r2 = this;
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetCount(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFArrayCallBacks extends org.bytedeco.javacpp.Pointer {
        public CFArrayCallBacks() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFArrayIterator implements java.util.Iterator<org.bytedeco.javacpp.Pointer> {
        private final com.apple.android.mediaservices.javanative.common.CFTypes.CFArray array;
        private int index;

        public CFArrayIterator(com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.index = r0
                r1.array = r2
                return
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
                r4 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = r4.array
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetCount(r0)
                int r4 = r4.index
                long r2 = (long) r4
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto Lf
                r4 = 1
                return r4
            Lf:
                r4 = 0
                return r4
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer next() {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = r0.next2()
                return r0
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
        public org.bytedeco.javacpp.Pointer next2() {
                r3 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = r3.array
                int r1 = r3.index
                int r2 = r1 + 1
                r3.index = r2
                long r1 = (long) r1
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetValueAtIndex(r0, r1)
                return r3
        }

        @Override // java.util.Iterator
        public void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "remove"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mediaplatform::CFRetainedPointer<CFArrayRef>"})
    public static class CFArrayRPtr extends org.bytedeco.javacpp.Pointer {
        public CFArrayRPtr(com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r1);

        @org.bytedeco.javacpp.annotation.Name({"operator!"})
        public native boolean isInvalid();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"refPtr"})
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFArray ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFBooleanRef"})
    public static class CFBoolean extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType {
        public CFBoolean() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFBoolean(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFBoolean valueOf(boolean r0) {
                if (r0 == 0) goto L7
                com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r0 = com.apple.android.mediaservices.javanative.common.CFTypes.kCFBooleanTrue()
                return r0
            L7:
                com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r0 = com.apple.android.mediaservices.javanative.common.CFTypes.kCFBooleanFalse()
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r0 = this;
                boolean r0 = r0.booleanValue()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }

        public boolean booleanValue() {
                r0 = this;
                boolean r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFBooleanGetValue(r0)
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFDataRef"})
    public static class CFData extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType {
        public CFData() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFData(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFData valueOf(byte[] r2) {
                int r0 = r2.length
                r1 = 0
                com.apple.android.mediaservices.javanative.common.CFTypes$CFData r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDataCreate(r1, r2, r0)
                return r2
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r4 = this;
                int r0 = r4.size()
                byte[] r1 = new byte[r0]
                com.apple.android.mediaservices.javanative.common.CFTypes$CFRange r2 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFRange
                r3 = 0
                r2.<init>(r3, r0)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFDataGetBytes(r4, r2, r1)
                return r1
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }

        public int size() {
                r0 = this;
                int r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDataGetLength(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mediaplatform::CFRetainedPointer<CFDataRef>"})
    public static class CFDataRPtr extends org.bytedeco.javacpp.Pointer {
        public CFDataRPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator!"})
        public native boolean isInvalid();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"refPtr"})
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFData ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Opaque
    @org.bytedeco.javacpp.annotation.Name({"CFDictionaryRef"})
    public static class CFDictionary extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType implements java.lang.Iterable<android.util.Pair<com.apple.android.mediaservices.javanative.common.CFTypes.CFType, com.apple.android.mediaservices.javanative.common.CFTypes.CFType>> {
        public CFDictionary() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFDictionary(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"static_cast<CFDictionaryRef>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary castToCFDictionary(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.mediaservices.javanative.common.CFTypes.CFType r0);

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary createMutable() {
                r0 = 16
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = createMutable(r0)
                return r0
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary createMutable(int r4) {
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionaryKeyCallBacks r1 = com.apple.android.mediaservices.javanative.common.CFTypes.kCFTypeDictionaryKeyCallBacks()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionaryValueCallBacks r2 = com.apple.android.mediaservices.javanative.common.CFTypes.kCFTypeDictionaryValueCallBacks()
                r3 = 0
                org.bytedeco.javacpp.Pointer r4 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryCreateMutable(r3, r4, r1, r2)
                r0.<init>(r4)
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r0 = this;
                java.util.Map r0 = r0.asMap()
                return r0
        }

        public java.util.Map<?, ?> asMap() {
                r3 = this;
                long r0 = r3.size()
                int r0 = (int) r0
                if (r0 < 0) goto L45
                if (r0 != 0) goto Lc
                java.util.Map r3 = java.util.Collections.EMPTY_MAP
                return r3
            Lc:
                java.util.HashMap r1 = new java.util.HashMap
                int r0 = r0 * 2
                r1.<init>(r0)
                java.util.Iterator r3 = r3.iterator()
            L17:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L44
                java.lang.Object r0 = r3.next()
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r2 = r0.first     // Catch: java.lang.UnsupportedOperationException -> L3f
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r2 = (com.apple.android.mediaservices.javanative.common.CFTypes.CFType) r2     // Catch: java.lang.UnsupportedOperationException -> L3f
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r2 = r2.narrow()     // Catch: java.lang.UnsupportedOperationException -> L3f
                java.lang.Object r2 = r2.asJavaType()     // Catch: java.lang.UnsupportedOperationException -> L3f
                java.lang.Object r0 = r0.second     // Catch: java.lang.UnsupportedOperationException -> L3f
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = (com.apple.android.mediaservices.javanative.common.CFTypes.CFType) r0     // Catch: java.lang.UnsupportedOperationException -> L3f
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = r0.narrow()     // Catch: java.lang.UnsupportedOperationException -> L3f
                java.lang.Object r0 = r0.asJavaType()     // Catch: java.lang.UnsupportedOperationException -> L3f
                r1.put(r2, r0)     // Catch: java.lang.UnsupportedOperationException -> L3f
                goto L17
            L3f:
                r0 = move-exception
                r0.getMessage()
                goto L17
            L44:
                return r1
            L45:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "Dictionary too large"
                r3.<init>(r0)
                throw r3
        }

        public boolean containsKey(java.lang.String r1) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r1)
                boolean r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryContainsKey(r0, r1)     // Catch: java.lang.Throwable -> Lf
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                return r0
            Lf:
                r0 = move-exception
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                throw r0
        }

        public org.bytedeco.javacpp.Pointer get(com.apple.android.mediaservices.javanative.common.CFTypes.CFString r1) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetValue(r0, r1)
                return r0
        }

        public org.bytedeco.javacpp.Pointer get(java.lang.String r1) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r1)
                org.bytedeco.javacpp.Pointer r0 = r0.get(r1)     // Catch: java.lang.Throwable -> Lf
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                return r0
            Lf:
                r0 = move-exception
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                throw r0
        }

        @Override // java.lang.Iterable
        public java.util.Iterator<android.util.Pair<com.apple.android.mediaservices.javanative.common.CFTypes.CFType, com.apple.android.mediaservices.javanative.common.CFTypes.CFType>> iterator() {
                r1 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionaryIterator r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionaryIterator
                r0.<init>(r1)
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }

        public void put(com.apple.android.mediaservices.javanative.common.CFTypes.CFString r1, com.apple.android.mediaservices.javanative.common.CFTypes.CFType r2) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryAddValue(r0, r1, r2)
                return
        }

        public void put(java.lang.String r1, com.apple.android.mediaservices.javanative.common.CFTypes.CFType r2) {
                r0 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r1)
                r0.put(r1, r2)     // Catch: java.lang.Throwable -> Le
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                return
            Le:
                r0 = move-exception
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                throw r0
        }

        public long size() {
                r2 = this;
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetCount(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryIterator implements java.util.Iterator<android.util.Pair<com.apple.android.mediaservices.javanative.common.CFTypes.CFType, com.apple.android.mediaservices.javanative.common.CFTypes.CFType>> {
        private final com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary dictionary;
        private int index;
        private final com.apple.android.mediaservices.javanative.common.CFTypes.CFType keys;
        private final long size;

        public CFDictionaryIterator(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r4) {
                r3 = this;
                r3.<init>()
                r3.dictionary = r4
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetCount(r4)
                r3.size = r0
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r2 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFType
                int r0 = (int) r0
                r2.<init>(r0)
                r3.keys = r2
                r3 = 0
                com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetKeysAndValues(r4, r2, r3)
                return
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
                r4 = this;
                long r0 = r4.size
                int r4 = r4.index
                long r2 = (long) r4
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto Lb
                r4 = 1
                return r4
            Lb:
                r4 = 0
                return r4
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public android.util.Pair<com.apple.android.mediaservices.javanative.common.CFTypes.CFType, com.apple.android.mediaservices.javanative.common.CFTypes.CFType> next() {
                r3 = this;
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = r3.keys
                int r1 = r3.index
                long r1 = (long) r1
                r0.position(r1)
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = r3.keys
                int r1 = r3.index
                int r1 = r1 + 1
                long r1 = (long) r1
                r0.limit(r1)
                android.util.Pair r0 = new android.util.Pair
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r1 = r3.keys
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r2 = r3.dictionary
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetValue(r2, r1)
                r0.<init>(r1, r2)
                int r1 = r3.index
                int r1 = r1 + 1
                r3.index = r1
                return r0
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ android.util.Pair<com.apple.android.mediaservices.javanative.common.CFTypes.CFType, com.apple.android.mediaservices.javanative.common.CFTypes.CFType> next() {
                r0 = this;
                android.util.Pair r0 = r0.next()
                return r0
        }

        @Override // java.util.Iterator
        public void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "remove"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryKeyCallBacks extends org.bytedeco.javacpp.Pointer {
        public CFDictionaryKeyCallBacks() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFRetainedPointer<CFDictionaryRef>"})
    @org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
    public static class CFDictionaryRPtr extends org.bytedeco.javacpp.Pointer {
        public CFDictionaryRPtr() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public CFDictionaryRPtr(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        public CFDictionaryRPtr(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1);

        public native boolean isValid();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"refPtr"})
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryValueCallBacks extends org.bytedeco.javacpp.Pointer {
        public CFDictionaryValueCallBacks() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFNumberRef"})
    public static class CFNumber extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType {
        public CFNumber() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFNumber(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber s64BitvalueOf(long r3) {
                org.bytedeco.javacpp.LongPointer r0 = new org.bytedeco.javacpp.LongPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 0
                r0.put(r1, r3)
                r3 = 0
                r4 = 4
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberCreate(r3, r4, r0)
                return r3
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber valueOf(double r3) {
                org.bytedeco.javacpp.DoublePointer r0 = new org.bytedeco.javacpp.DoublePointer
                r1 = 1
                r0.<init>(r1)
                r1 = 0
                r0.put(r1, r3)
                r3 = 0
                r4 = 6
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberCreate(r3, r4, r0)
                return r3
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber valueOf(float r3) {
                org.bytedeco.javacpp.FloatPointer r0 = new org.bytedeco.javacpp.FloatPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 0
                r0.put(r1, r3)
                r3 = 5
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberCreate(r0, r3, r0)
                return r3
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber valueOf(int r3) {
                org.bytedeco.javacpp.IntPointer r0 = new org.bytedeco.javacpp.IntPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 0
                r0.put(r1, r3)
                r3 = 0
                r1 = 3
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberCreate(r3, r1, r0)
                return r3
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber valueOf(long r3) {
                org.bytedeco.javacpp.LongPointer r0 = new org.bytedeco.javacpp.LongPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 0
                r0.put(r1, r3)
                r3 = 0
                r4 = 4
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberCreate(r3, r4, r0)
                return r3
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r2 = this;
                int r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetType(r2)
                r1 = 4
                if (r0 == r1) goto L43
                r1 = 10
                if (r0 == r1) goto L43
                r1 = 11
                if (r0 == r1) goto L43
                r1 = 14
                if (r0 != r1) goto L14
                goto L43
            L14:
                r1 = 5
                if (r0 == r1) goto L3a
                r1 = 12
                if (r0 != r1) goto L1c
                goto L3a
            L1c:
                r1 = 6
                if (r0 == r1) goto L31
                r1 = 13
                if (r0 == r1) goto L31
                r1 = 16
                if (r0 != r1) goto L28
                goto L31
            L28:
                int r2 = r2.intValue()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                return r2
            L31:
                double r0 = r2.doubleValue()
                java.lang.Double r2 = java.lang.Double.valueOf(r0)
                return r2
            L3a:
                float r2 = r2.floatValue()
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                return r2
            L43:
                long r0 = r2.longValue()
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                return r2
        }

        public double doubleValue() {
                r3 = this;
                org.bytedeco.javacpp.DoublePointer r0 = new org.bytedeco.javacpp.DoublePointer
                r1 = 1
                r0.<init>(r1)
                r1 = 6
                com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetValue(r3, r1, r0)
                double r0 = r0.get()
                return r0
        }

        public float floatValue() {
                r3 = this;
                org.bytedeco.javacpp.FloatPointer r0 = new org.bytedeco.javacpp.FloatPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 5
                com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetValue(r3, r1, r0)
                float r3 = r0.get()
                return r3
        }

        public int intValue() {
                r3 = this;
                org.bytedeco.javacpp.IntPointer r0 = new org.bytedeco.javacpp.IntPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 3
                com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetValue(r3, r1, r0)
                int r3 = r0.get()
                return r3
        }

        public long longValue() {
                r3 = this;
                org.bytedeco.javacpp.LongPointer r0 = new org.bytedeco.javacpp.LongPointer
                r1 = 1
                r0.<init>(r1)
                r1 = 4
                com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetValue(r3, r1, r0)
                long r0 = r0.get()
                return r0
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFRange extends org.bytedeco.javacpp.Pointer {
        public CFRange() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public CFRange(int r3, int r4) {
                r2 = this;
                r2.<init>()
                long r0 = (long) r3
                r2.setLocation(r0)
                long r3 = (long) r4
                r2.setLength(r3)
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"length"})
        public native long getLength();

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"location"})
        public native long getLocation();

        @org.bytedeco.javacpp.annotation.MemberSetter
        @org.bytedeco.javacpp.annotation.Name({"length"})
        public native void setLength(long r1);

        @org.bytedeco.javacpp.annotation.MemberSetter
        @org.bytedeco.javacpp.annotation.Name({"location"})
        public native void setLocation(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFStringRef"})
    public static class CFString extends com.apple.android.mediaservices.javanative.common.CFTypes.CFType implements java.lang.CharSequence {
        public CFString() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFString(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFString valueOf(java.lang.String r2) {
                r0 = 0
                r1 = 134217984(0x8000100, float:3.8519774E-34)
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFStringCreateWithCString(r0, r2, r1)
                if (r2 == 0) goto Lb
                return r2
            Lb:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.String r0 = "CFStringCreateWithCString returned null"
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFString valueOf(byte[] r4) {
                int r0 = r4.length
                r1 = 134217984(0x8000100, float:3.8519774E-34)
                r2 = 0
                r3 = 0
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r4 = com.apple.android.mediaservices.javanative.common.CFTypes.CFStringCreateWithBytes(r3, r4, r0, r1, r2)
                if (r4 == 0) goto Ld
                return r4
            Ld:
                java.lang.RuntimeException r4 = new java.lang.RuntimeException
                java.lang.String r0 = "CFStringCreateWithCString returned null"
                r4.<init>(r0)
                throw r4
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public java.lang.Object asJavaType() {
                r0 = this;
                java.lang.String r0 = r0.toString()
                return r0
        }

        @Override // java.lang.CharSequence
        public char charAt(int r3) {
                r2 = this;
                long r0 = (long) r3
                char r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFStringGetCharacterAtIndex(r2, r0)
                return r2
        }

        @Override // java.lang.CharSequence
        public int length() {
                r2 = this;
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFStringGetLength(r2)
                int r2 = (int) r0
                return r2
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r0 = this;
                return r0
        }

        @Override // java.lang.CharSequence
        public java.lang.CharSequence subSequence(int r3, int r4) {
                r2 = this;
                if (r4 != r3) goto L5
                java.lang.String r2 = ""
                return r2
            L5:
                int r0 = r2.length()
                if (r3 < 0) goto L21
                if (r3 > r4) goto L21
                if (r4 > r0) goto L21
                int r0 = r4 - r3
                char[] r0 = new char[r0]
                com.apple.android.mediaservices.javanative.common.CFTypes$CFRange r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFRange
                r1.<init>(r3, r4)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFStringGetCharacters(r2, r1, r0)
                java.lang.String r2 = new java.lang.String
                r2.<init>(r0)
                return r2
            L21:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r0}
                java.lang.String r4 = "Out of bounds subsequence request for %d,%d with string length %d"
                java.lang.String r3 = java.lang.String.format(r4, r3)
                r2.<init>(r3)
                throw r2
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public java.lang.String toString() {
                r3 = this;
                int r0 = r3.length()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFRange r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFRange
                r2 = 0
                r1.<init>(r2, r0)
                char[] r0 = new char[r0]
                com.apple.android.mediaservices.javanative.common.CFTypes.CFStringGetCharacters(r3, r1, r0)
                java.lang.String r3 = new java.lang.String
                r3.<init>(r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFRetainedPointer<CFStringRef>"})
    @org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
    public static class CFStringRPtr extends org.bytedeco.javacpp.Pointer {
        public CFStringRPtr() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public CFStringRPtr(com.apple.android.mediaservices.javanative.common.CFTypes.CFString r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        public CFStringRPtr(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r1)
                r0.allocate(r1)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.CFTypes.CFString r1);

        @org.bytedeco.javacpp.annotation.Name({"operator!"})
        public native boolean isInvalid();

        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFString ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"CFTypeRef"})
    public static class CFType extends org.bytedeco.javacpp.Pointer {
        private static long arrayTypeId;
        private static long booleanTypeId;
        private static long dictionaryTypeId;
        private static long numberTypeId;
        private static long stringTypeId;

        public CFType() {
                r0 = this;
                r0.<init>()
                return
        }

        public CFType(int r1) {
                r0 = this;
                r0.<init>()
                r0.allocateArray(r1)
                return
        }

        public CFType(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocateArray(int r1);

        public static com.apple.android.mediaservices.javanative.common.CFTypes.CFType valueOf(java.lang.Object r3) {
                boolean r0 = r3 instanceof java.lang.CharSequence
                if (r0 == 0) goto Ld
                java.lang.String r3 = r3.toString()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r3)
                return r3
            Ld:
                boolean r0 = r3 instanceof java.lang.Number
                if (r0 == 0) goto L1c
                java.lang.Number r3 = (java.lang.Number) r3
                long r0 = r3.longValue()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber.valueOf(r0)
                return r3
            L1c:
                boolean r0 = r3 instanceof java.lang.Boolean
                if (r0 == 0) goto L2b
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFBoolean.valueOf(r3)
                return r3
            L2b:
                boolean r0 = r3 instanceof java.util.Map
                if (r0 == 0) goto L7e
                java.util.Map r3 = (java.util.Map) r3
                int r0 = r3.size()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary.createMutable(r0)
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L41:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L7d
                java.lang.Object r1 = r3.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r2 = r1.getKey()
                if (r2 == 0) goto L41
                java.lang.Object r2 = r1.getValue()
                if (r2 == 0) goto L41
                java.lang.Object r2 = r1.getKey()
                java.lang.String r2 = r2.toString()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFString.valueOf(r2)
                java.lang.Object r1 = r1.getValue()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r1 = valueOf(r1)
                r0.put(r2, r1)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r2)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r2.deallocate()
                r1.deallocate()
                goto L41
            L7d:
                return r0
            L7e:
                boolean r0 = r3 instanceof java.util.Collection
                if (r0 == 0) goto Lab
                java.util.Collection r3 = (java.util.Collection) r3
                int r0 = r3.size()
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArray.createMutable(r0)
                java.util.Iterator r3 = r3.iterator()
            L90:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto Laa
                java.lang.Object r1 = r3.next()
                if (r1 == 0) goto L90
                com.apple.android.mediaservices.javanative.common.CFTypes$CFType r1 = valueOf(r1)
                r0.add(r1)
                com.apple.android.mediaservices.javanative.common.CFTypes.CFRelease(r1)
                r1.deallocate()
                goto L90
            Laa:
                return r0
            Lab:
                boolean r0 = r3 instanceof byte[]
                if (r0 == 0) goto Lb6
                byte[] r3 = (byte[]) r3
                com.apple.android.mediaservices.javanative.common.CFTypes$CFData r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFData.valueOf(r3)
                return r3
            Lb6:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Cannot convert "
                r1.<init>(r2)
                java.lang.Class r3 = r3.getClass()
                java.lang.String r3 = r3.getSimpleName()
                r1.append(r3)
                java.lang.String r3 = " to a CF type"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }

        public java.lang.Object asJavaType() {
                r0 = this;
                r0 = 0
                return r0
        }

        public com.apple.android.mediaservices.javanative.common.CFTypes.CFType narrow() {
                r5 = this;
                java.lang.Class<com.apple.android.mediaservices.javanative.common.CFTypes$CFType> r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.class
                monitor-enter(r0)
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.stringTypeId     // Catch: java.lang.Throwable -> L2a
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L2d
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFStringGetTypeID()     // Catch: java.lang.Throwable -> L2a
                com.apple.android.mediaservices.javanative.common.CFTypes.CFType.stringTypeId = r1     // Catch: java.lang.Throwable -> L2a
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetTypeID()     // Catch: java.lang.Throwable -> L2a
                com.apple.android.mediaservices.javanative.common.CFTypes.CFType.numberTypeId = r1     // Catch: java.lang.Throwable -> L2a
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetTypeID()     // Catch: java.lang.Throwable -> L2a
                com.apple.android.mediaservices.javanative.common.CFTypes.CFType.dictionaryTypeId = r1     // Catch: java.lang.Throwable -> L2a
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetTypeID()     // Catch: java.lang.Throwable -> L2a
                com.apple.android.mediaservices.javanative.common.CFTypes.CFType.arrayTypeId = r1     // Catch: java.lang.Throwable -> L2a
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFBooleanGetTypeID()     // Catch: java.lang.Throwable -> L2a
                com.apple.android.mediaservices.javanative.common.CFTypes.CFType.booleanTypeId = r1     // Catch: java.lang.Throwable -> L2a
                goto L2d
            L2a:
                r5 = move-exception
                goto Le3
            L2d:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
                long r0 = com.apple.android.mediaservices.javanative.common.CFTypes.CFGetTypeID(r5)
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.stringTypeId
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L3e
                com.apple.android.mediaservices.javanative.common.CFTypes$CFString r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFString
                r0.<init>(r5)
                return r0
            L3e:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.numberTypeId
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L4a
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber
                r0.<init>(r5)
                return r0
            L4a:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.dictionaryTypeId
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L56
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
                r0.<init>(r5)
                return r0
            L56:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.arrayTypeId
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L62
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
                r0.<init>(r5)
                return r0
            L62:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.booleanTypeId
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L6e
                com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean
                r0.<init>(r5)
                return r0
            L6e:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetTypeID()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L7c
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
                r0.<init>(r5)
                return r0
            L7c:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFNumberGetTypeID()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L8a
                com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber
                r0.<init>(r5)
                return r0
            L8a:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetTypeID()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L98
                com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
                r0.<init>(r5)
                return r0
            L98:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetTypeID()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto La6
                com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
                r0.<init>(r5)
                return r0
            La6:
                long r2 = com.apple.android.mediaservices.javanative.common.CFTypes.CFBooleanGetTypeID()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto Lb4
                com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean
                r0.<init>(r5)
                return r0
            Lb4:
                java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Unsupported CF type: "
                java.lang.String r3 = " dictionaryTypeId is "
                java.lang.StringBuilder r0 = H.C1151a.g(r0, r2, r3)
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFType.dictionaryTypeId
                r0.append(r1)
                java.lang.String r1 = " CFDictionaryGetTypeID() "
                r0.append(r1)
                long r1 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetTypeID()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                com.apple.android.mediaservices.utils.a$b r0 = com.apple.android.mediaservices.utils.a.b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE
                com.apple.android.mediaservices.utils.a.a(r0)
                com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
                r0.recordException(r5)
                throw r5
            Le3:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mediaplatform::CFRetainedPointer<CFTypeRef>"})
    public static class CFTypeRPtr extends org.bytedeco.javacpp.Pointer {
        public CFTypeRPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator!"})
        public native boolean isInvalid();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"refPtr"})
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFType ref();
    }

    public CFTypes() {
            r0 = this;
            r0.<init>()
            return
    }

    public static native void CFArrayAppendValue(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"CFMutableArrayRef*"}) com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"CFMutableArrayRef"})
    public static native org.bytedeco.javacpp.Pointer CFArrayCreateMutable(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"CFIndex"}) int r1, @org.bytedeco.javacpp.annotation.ByPtr com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayCallBacks r2);

    public static native long CFArrayGetCount(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r0);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFArrayGetTypeID();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFType CFArrayGetValueAtIndex(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFArray r0, long r1);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFBooleanGetTypeID();

    public static native boolean CFBooleanGetValue(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFBoolean r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFData CFDataCreate(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"UInt8*"}) byte[] r1, int r2);

    public static native void CFDataGetBytes(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFData r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFRange r1, @org.bytedeco.javacpp.annotation.Cast({"UInt8*"}) byte[] r2);

    @org.bytedeco.javacpp.annotation.Cast({"int"})
    public static native int CFDataGetLength(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFData r0);

    public static native void CFDictionaryAddValue(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"CFMutableDictionaryRef*"}) com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r2);

    public static native boolean CFDictionaryContainsKey(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"CFMutableDictionaryRef"})
    public static native org.bytedeco.javacpp.Pointer CFDictionaryCreateMutable(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"CFIndex"}) int r1, @org.bytedeco.javacpp.annotation.ByPtr com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryKeyCallBacks r2, @org.bytedeco.javacpp.annotation.ByPtr com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryValueCallBacks r3);

    public static native long CFDictionaryGetCount(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0);

    public static native void CFDictionaryGetKeysAndValues(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0, com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1, com.apple.android.mediaservices.javanative.common.CFTypes.CFType r2);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFDictionaryGetTypeID();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFType CFDictionaryGetValue(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1);

    public static native boolean CFDictionaryGetValueIfPresent(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.CFTypes.CFType r1, @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.PointerPointer r2);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFGetTypeID(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber CFNumberCreate(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"CFNumberType"}) int r1, org.bytedeco.javacpp.Pointer r2);

    @org.bytedeco.javacpp.annotation.Cast({"int"})
    public static native int CFNumberGetType(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber r0);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFNumberGetTypeID();

    public static native boolean CFNumberGetValue(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFNumber r0, @org.bytedeco.javacpp.annotation.Cast({"const CFNumberType"}) int r1, org.bytedeco.javacpp.Pointer r2);

    public static native void CFRelease(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFType CFRetain(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFType r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFString CFStringCreateWithBytes(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, @org.bytedeco.javacpp.annotation.Cast({"const UInt8*"}) byte[] r1, @org.bytedeco.javacpp.annotation.Cast({"CFIndex"}) int r2, @org.bytedeco.javacpp.annotation.Cast({"CFStringEncoding"}) int r3, boolean r4);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFString CFStringCreateWithCString(@org.bytedeco.javacpp.annotation.Cast({"CFAllocatorRef"}) org.bytedeco.javacpp.Pointer r0, java.lang.String r1, @org.bytedeco.javacpp.annotation.Cast({"CFStringEncoding"}) int r2);

    public static native char CFStringGetCharacterAtIndex(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFString r0, long r1);

    public static native void CFStringGetCharacters(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFString r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFRange r1, @org.bytedeco.javacpp.annotation.Cast({"UniChar*"}) @org.bytedeco.javacpp.annotation.ByPtr char[] r2);

    public static native long CFStringGetLength(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.CFTypes.CFString r0);

    @org.bytedeco.javacpp.annotation.Cast({"long"})
    public static native long CFStringGetTypeID();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFBoolean kCFBooleanFalse();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFBoolean kCFBooleanTrue();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayCallBacks kCFTypeArrayCallBacks();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryKeyCallBacks kCFTypeDictionaryKeyCallBacks();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryValueCallBacks kCFTypeDictionaryValueCallBacks();
}
