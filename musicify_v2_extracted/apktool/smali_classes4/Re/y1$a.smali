.class public final enum LRe/y1$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRe/y1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LRe/y1$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:LRe/y1$a;

.field public static final enum zzb:LRe/y1$a;

.field public static final enum zzc:LRe/y1$a;

.field public static final enum zzd:LRe/y1$a;

.field private static final synthetic zzf:[LRe/y1$a;


# instance fields
.field public final zze:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LRe/y1$a;

    .line 2
    .line 3
    const-string v1, "ad_storage"

    .line 4
    .line 5
    const-string v2, "AD_STORAGE"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LRe/y1$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LRe/y1$a;->zza:LRe/y1$a;

    .line 12
    .line 13
    new-instance v1, LRe/y1$a;

    .line 14
    .line 15
    const-string v2, "analytics_storage"

    .line 16
    .line 17
    const-string v3, "ANALYTICS_STORAGE"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, LRe/y1$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LRe/y1$a;->zzb:LRe/y1$a;

    .line 24
    .line 25
    new-instance v2, LRe/y1$a;

    .line 26
    .line 27
    const-string v3, "ad_user_data"

    .line 28
    .line 29
    const-string v4, "AD_USER_DATA"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, LRe/y1$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LRe/y1$a;->zzc:LRe/y1$a;

    .line 36
    .line 37
    new-instance v3, LRe/y1$a;

    .line 38
    .line 39
    const-string v4, "ad_personalization"

    .line 40
    .line 41
    const-string v5, "AD_PERSONALIZATION"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, LRe/y1$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LRe/y1$a;->zzd:LRe/y1$a;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [LRe/y1$a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LRe/y1$a;->zzf:[LRe/y1$a;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LRe/y1$a;->zze:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static values()[LRe/y1$a;
    .locals 1

    .line 1
    sget-object v0, LRe/y1$a;->zzf:[LRe/y1$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LRe/y1$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LRe/y1$a;

    .line 8
    .line 9
    return-object v0
.end method
