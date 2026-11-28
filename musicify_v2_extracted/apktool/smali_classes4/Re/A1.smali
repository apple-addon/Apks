.class public final enum LRe/A1;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LRe/A1;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:LRe/A1;

.field public static final enum zzb:LRe/A1;

.field public static final enum zzc:LRe/A1;

.field public static final enum zzd:LRe/A1;

.field private static final synthetic zze:[LRe/A1;


# instance fields
.field private final zzf:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LRe/A1;

    .line 2
    .line 3
    const-string v1, "uninitialized"

    .line 4
    .line 5
    const-string v2, "UNINITIALIZED"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LRe/A1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LRe/A1;->zza:LRe/A1;

    .line 12
    .line 13
    new-instance v1, LRe/A1;

    .line 14
    .line 15
    const-string v2, "eu_consent_policy"

    .line 16
    .line 17
    const-string v3, "POLICY"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, LRe/A1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LRe/A1;->zzb:LRe/A1;

    .line 24
    .line 25
    new-instance v2, LRe/A1;

    .line 26
    .line 27
    const-string v3, "denied"

    .line 28
    .line 29
    const-string v4, "DENIED"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, LRe/A1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LRe/A1;->zzc:LRe/A1;

    .line 36
    .line 37
    new-instance v3, LRe/A1;

    .line 38
    .line 39
    const-string v4, "granted"

    .line 40
    .line 41
    const-string v5, "GRANTED"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, LRe/A1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LRe/A1;->zzd:LRe/A1;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [LRe/A1;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LRe/A1;->zze:[LRe/A1;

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
    iput-object p3, p0, LRe/A1;->zzf:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static values()[LRe/A1;
    .locals 1

    .line 1
    sget-object v0, LRe/A1;->zze:[LRe/A1;

    .line 2
    .line 3
    invoke-virtual {v0}, [LRe/A1;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LRe/A1;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LRe/A1;->zzf:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
