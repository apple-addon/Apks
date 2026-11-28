.class public final enum LRe/M3;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LRe/M3;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:LRe/M3;

.field public static final enum zzb:LRe/M3;

.field private static final enum zzc:LRe/M3;

.field private static final enum zzd:LRe/M3;

.field private static final synthetic zze:[LRe/M3;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LRe/M3;

    .line 2
    .line 3
    const-string v1, "CONSENT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LRe/M3;->zza:LRe/M3;

    .line 10
    .line 11
    new-instance v1, LRe/M3;

    .line 12
    .line 13
    const-string v2, "LEGITIMATE_INTEREST"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LRe/M3;->zzc:LRe/M3;

    .line 20
    .line 21
    new-instance v2, LRe/M3;

    .line 22
    .line 23
    const-string v3, "FLEXIBLE_CONSENT"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LRe/M3;->zzd:LRe/M3;

    .line 30
    .line 31
    new-instance v3, LRe/M3;

    .line 32
    .line 33
    const-string v4, "FLEXIBLE_LEGITIMATE_INTEREST"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LRe/M3;->zzb:LRe/M3;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [LRe/M3;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LRe/M3;->zze:[LRe/M3;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static values()[LRe/M3;
    .locals 1

    .line 1
    sget-object v0, LRe/M3;->zze:[LRe/M3;

    .line 2
    .line 3
    invoke-virtual {v0}, [LRe/M3;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LRe/M3;

    .line 8
    .line 9
    return-object v0
.end method
