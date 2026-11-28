.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFTypeRPtr;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDataRPtr;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayRPtr;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryRPtr;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFStringRPtr;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;,
        Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "CoreFoundation/CFArray.h",
        "CoreFoundation/CFDictionary.h",
        "CFRetainSupport.h",
        "CFNumber.h",
        "CFDictionary.h",
        "CFData.h"
    }
    link = {
        "mediaplatform"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "CFTypes"

.field public static final kCFNumberCFIndexType:I = 0xe

.field public static final kCFNumberCharType:I = 0x7

.field public static final kCFNumberDoubleType:I = 0xd

.field public static final kCFNumberFloat32Type:I = 0x5

.field public static final kCFNumberFloat64Type:I = 0x6

.field public static final kCFNumberFloatType:I = 0xc

.field public static final kCFNumberIntType:I = 0x9

.field public static final kCFNumberLongLongType:I = 0xb

.field public static final kCFNumberLongType:I = 0xa

.field public static final kCFNumberMaxType:I = 0x10

.field public static final kCFNumberSInt16Type:I = 0x2

.field public static final kCFNumberSInt32Type:I = 0x3

.field public static final kCFNumberSInt64Type:I = 0x4

.field public static final kCFNumberSInt8Type:I = 0x1

.field public static final kCFNumberShortType:I = 0x8

.field public static final kCFStringEncodingASCII:I = 0x600

.field public static final kCFStringEncodingISOLatin1:I = 0x201

.field public static final kCFStringEncodingMacRoman:I = 0x0

.field public static final kCFStringEncodingNextStepLatin:I = 0xb01

.field public static final kCFStringEncodingNonLossyASCII:I = 0xbff

.field public static final kCFStringEncodingUTF16:I = 0x100

.field public static final kCFStringEncodingUTF16BE:I = 0x10000100

.field public static final kCFStringEncodingUTF16LE:I = 0x14000100

.field public static final kCFStringEncodingUTF32:I = 0xc000100

.field public static final kCFStringEncodingUTF32BE:I = 0x18000100

.field public static final kCFStringEncodingUTF32LE:I = 0x1c000100

.field public static final kCFStringEncodingUTF8:I = 0x8000100

.field public static final kCFStringEncodingUnicode:I = 0x100

.field public static final kCFStringEncodingWindowsLatin1:I = 0x500


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native CFArrayAppendValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFMutableArrayRef*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFArrayCreateMutable(Lorg/bytedeco/javacpp/Pointer;ILcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFIndex"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "CFMutableArrayRef"
        }
    .end annotation
.end method

.method public static native CFArrayGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)J
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFArrayGetTypeID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native CFArrayGetValueAtIndex(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public static native CFBooleanGetTypeID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native CFBooleanGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;)Z
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFDataCreate(Lorg/bytedeco/javacpp/Pointer;[BI)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p1    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt8*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native CFDataGetBytes(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;[B)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt8*"
            }
        .end annotation
    .end param
.end method

.method public static native CFDataGetLength(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;)I
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation
.end method

.method public static native CFDictionaryAddValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFMutableDictionaryRef*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFDictionaryContainsKey(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Z
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native CFDictionaryCreateMutable(Lorg/bytedeco/javacpp/Pointer;ILcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFIndex"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "CFMutableDictionaryRef"
        }
    .end annotation
.end method

.method public static native CFDictionaryGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)J
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFDictionaryGetKeysAndValues(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFDictionaryGetTypeID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native CFDictionaryGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public static native CFDictionaryGetValueIfPresent(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;Lorg/bytedeco/javacpp/PointerPointer;)Z
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/PointerPointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public static native CFGetTypeID(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)J
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native CFNumberCreate(Lorg/bytedeco/javacpp/Pointer;ILorg/bytedeco/javacpp/Pointer;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFNumberType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native CFNumberGetType(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;)I
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation
.end method

.method public static native CFNumberGetTypeID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native CFNumberGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;ILorg/bytedeco/javacpp/Pointer;)Z
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const CFNumberType"
            }
        .end annotation
    .end param
.end method

.method public static native CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFRetain(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native CFStringCreateWithBytes(Lorg/bytedeco/javacpp/Pointer;[BIIZ)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p1    # [B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const UInt8*"
            }
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFIndex"
            }
        .end annotation
    .end param
    .param p3    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFStringEncoding"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native CFStringCreateWithCString(Lorg/bytedeco/javacpp/Pointer;Ljava/lang/String;I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFAllocatorRef"
            }
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "CFStringEncoding"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native CFStringGetCharacterAtIndex(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;J)C
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFStringGetCharacters(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;[C)V
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFRange;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # [C
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UniChar*"
            }
        .end annotation
    .end param
.end method

.method public static native CFStringGetLength(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;)J
    .param p0    # Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public static native CFStringGetTypeID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "long"
        }
    .end annotation
.end method

.method public static native kCFBooleanFalse()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native kCFBooleanTrue()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native kCFTypeArrayCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayCallBacks;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native kCFTypeDictionaryKeyCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryKeyCallBacks;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method

.method public static native kCFTypeDictionaryValueCallBacks()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryValueCallBacks;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation
.end method
