package com.apple.android.mediaservices.javanative.common;

import android.util.Pair;
import com.apple.android.mediaservices.utils.C10529a;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.FloatPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Platform;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"CoreFoundation/CFArray.h", "CoreFoundation/CFDictionary.h", "CFRetainSupport.h", "CFNumber.h", "CFDictionary.h", "CFData.h"}, link = {"mediaplatform"})
@NoException
public class CFTypes {
    private static final String TAG = "CFTypes";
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
    @Opaque
    @Name({"CFArrayRef"})
    public static class CFArray extends CFType implements Iterable<Pointer>, RandomAccess {
        public CFArray() {
        }

        @Const
        @Name({"static_cast<CFArrayRef>"})
        @Namespace("")
        public static native CFArray castToCFArray(@ByRef CFType cFType);

        public static CFArray createMutable() {
            return createMutable(16);
        }

        public void add(CFType cFType) {
            CFTypes.CFArrayAppendValue(this, cFType);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            return asList();
        }

        public List<?> asList() {
            int size = (int) size();
            if (size < 0) {
                throw new IllegalStateException("Array too large");
            }
            if (size == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(get(i10).narrow().asJavaType());
            }
            return arrayList;
        }

        public CFType get(int i10) {
            return CFTypes.CFArrayGetValueAtIndex(this, i10);
        }

        @Override // java.lang.Iterable
        public Iterator<Pointer> iterator() {
            return new CFArrayIterator(this);
        }

        public long size() {
            return CFTypes.CFArrayGetCount(this);
        }

        public CFArray(Pointer pointer) {
            super(pointer);
        }

        public static CFArray createMutable(int i10) {
            return new CFArray(CFTypes.CFArrayCreateMutable(null, i10, CFTypes.kCFTypeArrayCallBacks()));
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFArrayCallBacks extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFArrayIterator implements Iterator<Pointer> {
        private final CFArray array;
        private int index = 0;

        public CFArrayIterator(CFArray cFArray) {
            this.array = cFArray;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return CFTypes.CFArrayGetCount(this.array) > ((long) this.index);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.util.Iterator
        public Pointer next() {
            CFArray cFArray = this.array;
            int i10 = this.index;
            this.index = i10 + 1;
            return CFTypes.CFArrayGetValueAtIndex(cFArray, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mediaplatform::CFRetainedPointer<CFArrayRef>"})
    public static class CFArrayRPtr extends Pointer {
        public CFArrayRPtr(CFArray cFArray) {
            allocate(cFArray);
        }

        private native void allocate(@ByRef CFArray cFArray);

        @Name({"operator!"})
        public native boolean isInvalid();

        @Const
        @Name({"refPtr"})
        public native CFArray ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFBooleanRef"})
    public static class CFBoolean extends CFType {
        public CFBoolean() {
        }

        public static CFBoolean valueOf(boolean z10) {
            return z10 ? CFTypes.kCFBooleanTrue() : CFTypes.kCFBooleanFalse();
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            return Boolean.valueOf(booleanValue());
        }

        public boolean booleanValue() {
            return CFTypes.CFBooleanGetValue(this);
        }

        public CFBoolean(Pointer pointer) {
            super(pointer);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFDataRef"})
    public static class CFData extends CFType {
        public CFData() {
        }

        public static CFData valueOf(byte[] bArr) {
            return CFTypes.CFDataCreate(null, bArr, bArr.length);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            int size = size();
            byte[] bArr = new byte[size];
            CFTypes.CFDataGetBytes(this, new CFRange(0, size), bArr);
            return bArr;
        }

        public int size() {
            return CFTypes.CFDataGetLength(this);
        }

        public CFData(Pointer pointer) {
            super(pointer);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mediaplatform::CFRetainedPointer<CFDataRef>"})
    public static class CFDataRPtr extends Pointer {
        @Name({"operator!"})
        public native boolean isInvalid();

        @Const
        @Name({"refPtr"})
        public native CFData ref();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Opaque
    @Name({"CFDictionaryRef"})
    public static class CFDictionary extends CFType implements Iterable<Pair<CFType, CFType>> {
        public CFDictionary() {
        }

        @Const
        @Name({"static_cast<CFDictionaryRef>"})
        @Namespace("")
        public static native CFDictionary castToCFDictionary(@ByRef CFType cFType);

        public static CFDictionary createMutable() {
            return createMutable(16);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            return asMap();
        }

        public Map<?, ?> asMap() {
            int size = (int) size();
            if (size < 0) {
                throw new IllegalStateException("Dictionary too large");
            }
            if (size == 0) {
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap(size * 2);
            for (Pair<CFType, CFType> pair : this) {
                try {
                    map.put(((CFType) pair.first).narrow().asJavaType(), ((CFType) pair.second).narrow().asJavaType());
                } catch (UnsupportedOperationException e10) {
                    e10.getMessage();
                }
            }
            return map;
        }

        public boolean containsKey(String str) {
            CFString cFStringValueOf = CFString.valueOf(str);
            try {
                return CFTypes.CFDictionaryContainsKey(this, cFStringValueOf);
            } finally {
                CFTypes.CFRelease(cFStringValueOf);
                cFStringValueOf.deallocate();
            }
        }

        public Pointer get(CFString cFString) {
            return CFTypes.CFDictionaryGetValue(this, cFString);
        }

        @Override // java.lang.Iterable
        public Iterator<Pair<CFType, CFType>> iterator() {
            return new CFDictionaryIterator(this);
        }

        public void put(String str, CFType cFType) {
            CFString cFStringValueOf = CFString.valueOf(str);
            try {
                put(cFStringValueOf, cFType);
            } finally {
                CFTypes.CFRelease(cFStringValueOf);
                cFStringValueOf.deallocate();
            }
        }

        public long size() {
            return CFTypes.CFDictionaryGetCount(this);
        }

        public CFDictionary(Pointer pointer) {
            super(pointer);
        }

        public static CFDictionary createMutable(int i10) {
            return new CFDictionary(CFTypes.CFDictionaryCreateMutable(null, i10, CFTypes.kCFTypeDictionaryKeyCallBacks(), CFTypes.kCFTypeDictionaryValueCallBacks()));
        }

        public Pointer get(String str) {
            CFString cFStringValueOf = CFString.valueOf(str);
            try {
                return get(cFStringValueOf);
            } finally {
                CFTypes.CFRelease(cFStringValueOf);
                cFStringValueOf.deallocate();
            }
        }

        public void put(CFString cFString, CFType cFType) {
            CFTypes.CFDictionaryAddValue(this, cFString, cFType);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryIterator implements Iterator<Pair<CFType, CFType>> {
        private final CFDictionary dictionary;
        private int index;
        private final CFType keys;
        private final long size;

        public CFDictionaryIterator(CFDictionary cFDictionary) {
            this.dictionary = cFDictionary;
            long jCFDictionaryGetCount = CFTypes.CFDictionaryGetCount(cFDictionary);
            this.size = jCFDictionaryGetCount;
            CFType cFType = new CFType((int) jCFDictionaryGetCount);
            this.keys = cFType;
            CFTypes.CFDictionaryGetKeysAndValues(cFDictionary, cFType, null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.size > ((long) this.index);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Pair<CFType, CFType> next() {
            this.keys.position(this.index);
            this.keys.limit(this.index + 1);
            CFType cFType = this.keys;
            Pair<CFType, CFType> pair = new Pair<>(cFType, CFTypes.CFDictionaryGetValue(this.dictionary, cFType));
            this.index++;
            return pair;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryKeyCallBacks extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFDictionaryValueCallBacks extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFNumberRef"})
    public static class CFNumber extends CFType {
        public CFNumber() {
        }

        public static CFNumber s64BitvalueOf(long j10) {
            LongPointer longPointer = new LongPointer(1L);
            longPointer.put(0L, j10);
            return CFTypes.CFNumberCreate(null, 4, longPointer);
        }

        public static CFNumber valueOf(int i10) {
            IntPointer intPointer = new IntPointer(1L);
            intPointer.put(0L, i10);
            return CFTypes.CFNumberCreate(null, 3, intPointer);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            int iCFNumberGetType = CFTypes.CFNumberGetType(this);
            if (iCFNumberGetType == 4 || iCFNumberGetType == 10 || iCFNumberGetType == 11 || iCFNumberGetType == 14) {
                return Long.valueOf(longValue());
            }
            if (iCFNumberGetType == 5 || iCFNumberGetType == 12) {
                return Float.valueOf(floatValue());
            }
            return (iCFNumberGetType == 6 || iCFNumberGetType == 13 || iCFNumberGetType == 16) ? Double.valueOf(doubleValue()) : Integer.valueOf(intValue());
        }

        public double doubleValue() {
            DoublePointer doublePointer = new DoublePointer(1L);
            CFTypes.CFNumberGetValue(this, 6, doublePointer);
            return doublePointer.get();
        }

        public float floatValue() {
            FloatPointer floatPointer = new FloatPointer(1L);
            CFTypes.CFNumberGetValue(this, 5, floatPointer);
            return floatPointer.get();
        }

        public int intValue() {
            IntPointer intPointer = new IntPointer(1L);
            CFTypes.CFNumberGetValue(this, 3, intPointer);
            return intPointer.get();
        }

        public long longValue() {
            LongPointer longPointer = new LongPointer(1L);
            CFTypes.CFNumberGetValue(this, 4, longPointer);
            return longPointer.get();
        }

        public CFNumber(Pointer pointer) {
            super(pointer);
        }

        public static CFNumber valueOf(long j10) {
            LongPointer longPointer = new LongPointer(1L);
            longPointer.put(0L, j10);
            return CFTypes.CFNumberCreate(null, 4, longPointer);
        }

        public static CFNumber valueOf(float f10) {
            FloatPointer floatPointer = new FloatPointer(1L);
            floatPointer.put(0L, f10);
            return CFTypes.CFNumberCreate(floatPointer, 5, floatPointer);
        }

        public static CFNumber valueOf(double d10) {
            DoublePointer doublePointer = new DoublePointer(1L);
            doublePointer.put(0L, d10);
            return CFTypes.CFNumberCreate(null, 6, doublePointer);
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFStringRef"})
    public static class CFString extends CFType implements CharSequence {
        public CFString() {
        }

        public static CFString valueOf(String str) {
            CFString cFStringCFStringCreateWithCString = CFTypes.CFStringCreateWithCString(null, str, CFTypes.kCFStringEncodingUTF8);
            if (cFStringCFStringCreateWithCString != null) {
                return cFStringCFStringCreateWithCString;
            }
            throw new RuntimeException("CFStringCreateWithCString returned null");
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public Object asJavaType() {
            return toString();
        }

        @Override // java.lang.CharSequence
        public char charAt(int i10) {
            return CFTypes.CFStringGetCharacterAtIndex(this, i10);
        }

        @Override // java.lang.CharSequence
        public int length() {
            return (int) CFTypes.CFStringGetLength(this);
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int i10, int i11) {
            if (i11 == i10) {
                return "";
            }
            int length = length();
            if (i10 < 0 || i10 > i11 || i11 > length) {
                throw new IllegalArgumentException(String.format("Out of bounds subsequence request for %d,%d with string length %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(length)));
            }
            char[] cArr = new char[i11 - i10];
            CFTypes.CFStringGetCharacters(this, new CFRange(i10, i11), cArr);
            return new String(cArr);
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public String toString() {
            int length = length();
            CFRange cFRange = new CFRange(0, length);
            char[] cArr = new char[length];
            CFTypes.CFStringGetCharacters(this, cFRange, cArr);
            return new String(cArr);
        }

        public CFString(Pointer pointer) {
            super(pointer);
        }

        public static CFString valueOf(byte[] bArr) {
            CFString cFStringCFStringCreateWithBytes = CFTypes.CFStringCreateWithBytes(null, bArr, bArr.length, CFTypes.kCFStringEncodingUTF8, false);
            if (cFStringCFStringCreateWithBytes != null) {
                return cFStringCFStringCreateWithBytes;
            }
            throw new RuntimeException("CFStringCreateWithCString returned null");
        }

        @Override // com.apple.android.mediaservices.javanative.common.CFTypes.CFType
        public CFType narrow() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFTypeRef"})
    public static class CFType extends Pointer {
        private static long arrayTypeId;
        private static long booleanTypeId;
        private static long dictionaryTypeId;
        private static long numberTypeId;
        private static long stringTypeId;

        public CFType() {
        }

        private native void allocateArray(int i10);

        public static CFType valueOf(Object obj) {
            if (obj instanceof CharSequence) {
                return CFString.valueOf(obj.toString());
            }
            if (obj instanceof Number) {
                return CFNumber.valueOf(((Number) obj).longValue());
            }
            if (obj instanceof Boolean) {
                return CFBoolean.valueOf(((Boolean) obj).booleanValue());
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                CFDictionary cFDictionaryCreateMutable = CFDictionary.createMutable(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        CFString cFStringValueOf = CFString.valueOf(entry.getKey().toString());
                        CFType cFTypeValueOf = valueOf(entry.getValue());
                        cFDictionaryCreateMutable.put(cFStringValueOf, cFTypeValueOf);
                        CFTypes.CFRelease(cFStringValueOf);
                        CFTypes.CFRelease(cFTypeValueOf);
                        cFStringValueOf.deallocate();
                        cFTypeValueOf.deallocate();
                    }
                }
                return cFDictionaryCreateMutable;
            }
            if (!(obj instanceof Collection)) {
                if (obj instanceof byte[]) {
                    return CFData.valueOf((byte[]) obj);
                }
                throw new UnsupportedOperationException("Cannot convert " + obj.getClass().getSimpleName() + " to a CF type");
            }
            Collection collection = (Collection) obj;
            CFArray cFArrayCreateMutable = CFArray.createMutable(collection.size());
            for (Object obj2 : collection) {
                if (obj2 != null) {
                    CFType cFTypeValueOf2 = valueOf(obj2);
                    cFArrayCreateMutable.add(cFTypeValueOf2);
                    CFTypes.CFRelease(cFTypeValueOf2);
                    cFTypeValueOf2.deallocate();
                }
            }
            return cFArrayCreateMutable;
        }

        public Object asJavaType() {
            return null;
        }

        public CFType narrow() {
            synchronized (CFType.class) {
                try {
                    if (stringTypeId == 0) {
                        stringTypeId = CFTypes.CFStringGetTypeID();
                        numberTypeId = CFTypes.CFNumberGetTypeID();
                        dictionaryTypeId = CFTypes.CFDictionaryGetTypeID();
                        arrayTypeId = CFTypes.CFArrayGetTypeID();
                        booleanTypeId = CFTypes.CFBooleanGetTypeID();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            long jCFGetTypeID = CFTypes.CFGetTypeID(this);
            if (jCFGetTypeID == stringTypeId) {
                return new CFString(this);
            }
            if (jCFGetTypeID == numberTypeId) {
                return new CFNumber(this);
            }
            if (jCFGetTypeID == dictionaryTypeId) {
                return new CFDictionary(this);
            }
            if (jCFGetTypeID == arrayTypeId) {
                return new CFArray(this);
            }
            if (jCFGetTypeID == booleanTypeId) {
                return new CFBoolean(this);
            }
            if (jCFGetTypeID == CFTypes.CFDictionaryGetTypeID()) {
                return new CFDictionary(this);
            }
            if (jCFGetTypeID == CFTypes.CFNumberGetTypeID()) {
                return new CFNumber(this);
            }
            if (jCFGetTypeID == CFTypes.CFDictionaryGetTypeID()) {
                return new CFDictionary(this);
            }
            if (jCFGetTypeID == CFTypes.CFArrayGetTypeID()) {
                return new CFArray(this);
            }
            if (jCFGetTypeID == CFTypes.CFBooleanGetTypeID()) {
                return new CFBoolean(this);
            }
            StringBuilder sbM3021g = C1787a.m3021g(jCFGetTypeID, "Unsupported CF type: ", " dictionaryTypeId is ");
            sbM3021g.append(dictionaryTypeId);
            sbM3021g.append(" CFDictionaryGetTypeID() ");
            sbM3021g.append(CFTypes.CFDictionaryGetTypeID());
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(sbM3021g.toString());
            C10529a.m15173a(C10529a.b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE);
            FirebaseCrashlytics.getInstance().recordException(unsupportedOperationException);
            throw unsupportedOperationException;
        }

        public CFType(Pointer pointer) {
            super(pointer);
        }

        public CFType(int i10) {
            allocateArray(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mediaplatform::CFRetainedPointer<CFTypeRef>"})
    public static class CFTypeRPtr extends Pointer {
        @Name({"operator!"})
        public native boolean isInvalid();

        @Const
        @Name({"refPtr"})
        public native CFType ref();
    }

    public static native void CFArrayAppendValue(@ByVal @Cast({"CFMutableArrayRef*"}) CFArray cFArray, @ByVal CFType cFType);

    @ByVal
    @Cast({"CFMutableArrayRef"})
    public static native Pointer CFArrayCreateMutable(@Cast({"CFAllocatorRef"}) Pointer pointer, @Cast({"CFIndex"}) int i10, @ByPtr CFArrayCallBacks cFArrayCallBacks);

    public static native long CFArrayGetCount(@ByVal CFArray cFArray);

    @Cast({"long"})
    public static native long CFArrayGetTypeID();

    @ByVal
    @Const
    public static native CFType CFArrayGetValueAtIndex(@ByVal CFArray cFArray, long j10);

    @Cast({"long"})
    public static native long CFBooleanGetTypeID();

    public static native boolean CFBooleanGetValue(@ByVal CFBoolean cFBoolean);

    @ByVal
    public static native CFData CFDataCreate(@Cast({"CFAllocatorRef"}) Pointer pointer, @Cast({"UInt8*"}) byte[] bArr, int i10);

    public static native void CFDataGetBytes(@ByVal CFData cFData, @ByVal CFRange cFRange, @Cast({"UInt8*"}) byte[] bArr);

    @Cast({"int"})
    public static native int CFDataGetLength(@ByVal CFData cFData);

    public static native void CFDictionaryAddValue(@ByVal @Cast({"CFMutableDictionaryRef*"}) CFDictionary cFDictionary, @ByVal CFType cFType, @ByVal CFType cFType2);

    public static native boolean CFDictionaryContainsKey(@ByVal CFDictionary cFDictionary, @ByVal @Const CFType cFType);

    @ByVal
    @Cast({"CFMutableDictionaryRef"})
    public static native Pointer CFDictionaryCreateMutable(@Cast({"CFAllocatorRef"}) Pointer pointer, @Cast({"CFIndex"}) int i10, @ByPtr CFDictionaryKeyCallBacks cFDictionaryKeyCallBacks, @ByPtr CFDictionaryValueCallBacks cFDictionaryValueCallBacks);

    public static native long CFDictionaryGetCount(@ByVal CFDictionary cFDictionary);

    public static native void CFDictionaryGetKeysAndValues(@ByVal CFDictionary cFDictionary, CFType cFType, CFType cFType2);

    @Cast({"long"})
    public static native long CFDictionaryGetTypeID();

    @ByVal
    @Const
    public static native CFType CFDictionaryGetValue(@ByVal CFDictionary cFDictionary, @ByVal @Const CFType cFType);

    public static native boolean CFDictionaryGetValueIfPresent(@ByVal CFDictionary cFDictionary, @ByVal @Const CFType cFType, @Const PointerPointer pointerPointer);

    @Cast({"long"})
    public static native long CFGetTypeID(@ByVal CFType cFType);

    @ByVal
    public static native CFNumber CFNumberCreate(@Cast({"CFAllocatorRef"}) Pointer pointer, @Cast({"CFNumberType"}) int i10, Pointer pointer2);

    @Cast({"int"})
    public static native int CFNumberGetType(@ByVal CFNumber cFNumber);

    @Cast({"long"})
    public static native long CFNumberGetTypeID();

    public static native boolean CFNumberGetValue(@ByVal CFNumber cFNumber, @Cast({"const CFNumberType"}) int i10, Pointer pointer);

    public static native void CFRelease(@ByVal CFType cFType);

    @ByVal
    public static native CFType CFRetain(@ByVal CFType cFType);

    @ByVal
    public static native CFString CFStringCreateWithBytes(@Cast({"CFAllocatorRef"}) Pointer pointer, @Cast({"const UInt8*"}) byte[] bArr, @Cast({"CFIndex"}) int i10, @Cast({"CFStringEncoding"}) int i11, boolean z10);

    @ByVal
    public static native CFString CFStringCreateWithCString(@Cast({"CFAllocatorRef"}) Pointer pointer, String str, @Cast({"CFStringEncoding"}) int i10);

    public static native char CFStringGetCharacterAtIndex(@ByVal CFString cFString, long j10);

    public static native void CFStringGetCharacters(@ByVal CFString cFString, @ByVal CFRange cFRange, @Cast({"UniChar*"}) @ByPtr char[] cArr);

    public static native long CFStringGetLength(@ByVal CFString cFString);

    @Cast({"long"})
    public static native long CFStringGetTypeID();

    @ByVal
    @MemberGetter
    public static native CFBoolean kCFBooleanFalse();

    @ByVal
    @MemberGetter
    public static native CFBoolean kCFBooleanTrue();

    @ByVal
    @MemberGetter
    public static native CFArrayCallBacks kCFTypeArrayCallBacks();

    @ByVal
    @MemberGetter
    public static native CFDictionaryKeyCallBacks kCFTypeDictionaryKeyCallBacks();

    @ByVal
    @MemberGetter
    public static native CFDictionaryValueCallBacks kCFTypeDictionaryValueCallBacks();

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFRetainedPointer<CFDictionaryRef>"})
    @Namespace("mediaplatform")
    public static class CFDictionaryRPtr extends Pointer {
        public CFDictionaryRPtr() {
            allocate();
        }

        private native void allocate();

        private native void allocate(@ByRef CFDictionary cFDictionary);

        public native boolean isValid();

        @Const
        @Name({"refPtr"})
        public native CFDictionary ref();

        public CFDictionaryRPtr(Pointer pointer) {
            super(pointer);
        }

        public CFDictionaryRPtr(CFDictionary cFDictionary) {
            allocate(cFDictionary);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class CFRange extends Pointer {
        public CFRange() {
            allocate();
        }

        private native void allocate();

        @MemberGetter
        @Name({"length"})
        public native long getLength();

        @MemberGetter
        @Name({"location"})
        public native long getLocation();

        @MemberSetter
        @Name({"length"})
        public native void setLength(long j10);

        @MemberSetter
        @Name({"location"})
        public native void setLocation(long j10);

        public CFRange(int i10, int i11) {
            this();
            setLocation(i10);
            setLength(i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"CFRetainedPointer<CFStringRef>"})
    @Namespace("mediaplatform")
    public static class CFStringRPtr extends Pointer {
        public CFStringRPtr() {
            allocate();
        }

        private native void allocate();

        private native void allocate(@ByRef @Const CFString cFString);

        @Name({"operator!"})
        public native boolean isInvalid();

        @Const
        public native CFString ref();

        public CFStringRPtr(String str) {
            CFString cFStringValueOf = CFString.valueOf(str);
            allocate(cFStringValueOf);
            CFTypes.CFRelease(cFStringValueOf);
            cFStringValueOf.deallocate();
        }

        public CFStringRPtr(CFString cFString) {
            allocate(cFString);
        }
    }
}
