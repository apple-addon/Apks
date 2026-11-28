.class public final Lcom/apple/android/music/foothill/javanative/ADIInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/ADIInterface;",
        "",
        "<init>",
        "()V",
        "Companion",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "ADIInterfacePublic.h"
    }
    link = {
        "storeapi"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

.field public static final b:J

.field public static final c:J

.field public static final d:J

.field public static final e:J

.field public static final f:J

.field public static final g:J

.field public static final h:J

.field public static final i:J

.field public static final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 8
    .line 9
    const-wide/16 v0, 0x12e

    .line 10
    .line 11
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->b:J

    .line 12
    .line 13
    const-wide/16 v0, 0x136

    .line 14
    .line 15
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->c:J

    .line 16
    .line 17
    const-wide/16 v0, 0x134

    .line 18
    .line 19
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->d:J

    .line 20
    .line 21
    const-wide/16 v0, 0x135

    .line 22
    .line 23
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->e:J

    .line 24
    .line 25
    const-wide/16 v0, -0x1

    .line 26
    .line 27
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 28
    .line 29
    const-wide/16 v0, -0x2

    .line 30
    .line 31
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 32
    .line 33
    const-wide/16 v0, 0x12f

    .line 34
    .line 35
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->h:J

    .line 36
    .line 37
    const-wide/16 v0, 0x1

    .line 38
    .line 39
    sput-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->i:J

    .line 40
    .line 41
    const v0, -0xb005

    .line 42
    .line 43
    .line 44
    sput v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->j:I

    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
