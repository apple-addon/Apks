.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/HttpTimeException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# static fields
.field public static final NO_DATA:I = 0x2


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/HttpTimeException;->getApiExceptionMessage(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/HttpTimeException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method private static getApiExceptionMessage(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const-string p0, "error"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string p0, "\u65e0\u6570\u636e"

    .line 8
    .line 9
    :goto_0
    return-object p0
.end method
