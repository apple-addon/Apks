.class public final enum Ls6/Q;
.super Ljava/lang/Enum;
.source "MusicApp"


# static fields
.field public static final enum zza:Ls6/Q;

.field public static final enum zzb:Ls6/Q;

.field public static final enum zzc:Ls6/Q;

.field public static final enum zzd:Ls6/Q;

.field private static final synthetic zze:[Ls6/Q;


# instance fields
.field private final zzf:Ljava/lang/String;

.field private final zzg:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Ls6/Q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x1d

    .line 5
    .line 6
    const-string v3, "GET_BILLING_CONFIG"

    .line 7
    .line 8
    const-string v4, "getBillingConfig"

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Ls6/Q;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Ls6/Q;->zza:Ls6/Q;

    .line 14
    .line 15
    new-instance v1, Ls6/Q;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    const/16 v3, 0x21

    .line 19
    .line 20
    const-string v4, "IS_BILLING_PROGRAM_AVAILABLE_ASYNC"

    .line 21
    .line 22
    const-string v5, "isIndirectBillingProgramAvailable"

    .line 23
    .line 24
    invoke-direct {v1, v2, v3, v4, v5}, Ls6/Q;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Ls6/Q;->zzb:Ls6/Q;

    .line 28
    .line 29
    new-instance v2, Ls6/Q;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/16 v4, 0x23

    .line 33
    .line 34
    const-string v5, "CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC"

    .line 35
    .line 36
    const-string v6, "createIndirectBillingReportingDetails"

    .line 37
    .line 38
    invoke-direct {v2, v3, v4, v5, v6}, Ls6/Q;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v2, Ls6/Q;->zzc:Ls6/Q;

    .line 42
    .line 43
    new-instance v3, Ls6/Q;

    .line 44
    .line 45
    const/4 v4, 0x3

    .line 46
    const/16 v5, 0x28

    .line 47
    .line 48
    const-string v6, "GET_BILLING_CHOICE_INFO_ASYNC"

    .line 49
    .line 50
    const-string v7, "getBillingChoiceInfo"

    .line 51
    .line 52
    invoke-direct {v3, v4, v5, v6, v7}, Ls6/Q;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v3, Ls6/Q;->zzd:Ls6/Q;

    .line 56
    .line 57
    filled-new-array {v0, v1, v2, v3}, [Ls6/Q;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Ls6/Q;->zze:[Ls6/Q;

    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>(IILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Ls6/Q;->zzf:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Ls6/Q;->zzg:I

    .line 7
    .line 8
    return-void
.end method

.method public static values()[Ls6/Q;
    .locals 1

    .line 1
    sget-object v0, Ls6/Q;->zze:[Ls6/Q;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ls6/Q;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ls6/Q;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ls6/Q;->zzf:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Ls6/Q;->zzg:I

    .line 2
    .line 3
    return p0
.end method
