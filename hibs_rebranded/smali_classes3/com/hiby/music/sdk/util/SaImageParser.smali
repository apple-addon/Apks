.class public Lcom/hiby/music/sdk/util/SaImageParser;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static native OnImageDone(J)V
.end method

.method public static native OnImageEof(J)I
.end method

.method public static native OnImageGetSize(J)J
.end method

.method public static native OnImageInit(Ljava/lang/String;Ljava/lang/String;JJJJ)J
.end method

.method public static native OnImageRead(J[BI)I
.end method

.method public static native OnImageSeek(JII)J
.end method

.method public static native OnImageTell(J)J
.end method

.method public static native OnImageWrite(J[BI)I
.end method
