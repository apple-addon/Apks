.class public final enum Lyb/c$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyb/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyb/c$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lyb/c$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lyb/c$a;

.field public static final enum AccountMissing:Lyb/c$a;

.field public static final enum BagSyncDataMissing:Lyb/c$a;

.field public static final Companion:Lyb/c$a$a;

.field public static final enum UnknownErrorHasOccurred:Lyb/c$a;

.field public static final enum Unset:Lyb/c$a;

.field public static final enum WeakTokenExpired:Lyb/c$a;

.field public static final enum WeakTokenMissing:Lyb/c$a;

.field public static final enum XTokenMissing:Lyb/c$a;


# instance fields
.field private final value:J


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Lyb/c$a;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    const-string v3, "Unset"

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v0, v4, v1, v2, v3}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lyb/c$a;->Unset:Lyb/c$a;

    .line 12
    .line 13
    new-instance v1, Lyb/c$a;

    .line 14
    .line 15
    const-wide/16 v2, 0x3e9

    .line 16
    .line 17
    const-string v4, "AccountMissing"

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    invoke-direct {v1, v5, v2, v3, v4}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lyb/c$a;->AccountMissing:Lyb/c$a;

    .line 24
    .line 25
    new-instance v2, Lyb/c$a;

    .line 26
    .line 27
    const-wide/16 v3, 0x3eb

    .line 28
    .line 29
    const-string v5, "XTokenMissing"

    .line 30
    .line 31
    const/4 v6, 0x2

    .line 32
    invoke-direct {v2, v6, v3, v4, v5}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lyb/c$a;->XTokenMissing:Lyb/c$a;

    .line 36
    .line 37
    new-instance v3, Lyb/c$a;

    .line 38
    .line 39
    const-wide/16 v4, 0x3ec

    .line 40
    .line 41
    const-string v6, "WeakTokenMissing"

    .line 42
    .line 43
    const/4 v7, 0x3

    .line 44
    invoke-direct {v3, v7, v4, v5, v6}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lyb/c$a;->WeakTokenMissing:Lyb/c$a;

    .line 48
    .line 49
    new-instance v4, Lyb/c$a;

    .line 50
    .line 51
    const-wide/16 v5, 0x7f2

    .line 52
    .line 53
    const-string v7, "WeakTokenExpired"

    .line 54
    .line 55
    const/4 v8, 0x4

    .line 56
    invoke-direct {v4, v8, v5, v6, v7}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, Lyb/c$a;->WeakTokenExpired:Lyb/c$a;

    .line 60
    .line 61
    new-instance v5, Lyb/c$a;

    .line 62
    .line 63
    const-wide/16 v6, 0x13f1

    .line 64
    .line 65
    const-string v8, "BagSyncDataMissing"

    .line 66
    .line 67
    const/4 v9, 0x5

    .line 68
    invoke-direct {v5, v9, v6, v7, v8}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v5, Lyb/c$a;->BagSyncDataMissing:Lyb/c$a;

    .line 72
    .line 73
    new-instance v6, Lyb/c$a;

    .line 74
    .line 75
    const-wide/16 v7, 0x138a

    .line 76
    .line 77
    const-string v9, "UnknownErrorHasOccurred"

    .line 78
    .line 79
    const/4 v10, 0x6

    .line 80
    invoke-direct {v6, v10, v7, v8, v9}, Lyb/c$a;-><init>(IJLjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v6, Lyb/c$a;->UnknownErrorHasOccurred:Lyb/c$a;

    .line 84
    .line 85
    filled-new-array/range {v0 .. v6}, [Lyb/c$a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lyb/c$a;->$VALUES:[Lyb/c$a;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, Lyb/c$a;->$ENTRIES:Lhi/a;

    .line 96
    .line 97
    new-instance v0, Lyb/c$a$a;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    sput-object v0, Lyb/c$a;->Companion:Lyb/c$a$a;

    .line 103
    .line 104
    return-void
.end method

.method public constructor <init>(IJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lyb/c$a;->value:J

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lyb/c$a;
    .locals 1

    .line 1
    const-class v0, Lyb/c$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyb/c$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lyb/c$a;
    .locals 1

    .line 1
    sget-object v0, Lyb/c$a;->$VALUES:[Lyb/c$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lyb/c$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lyb/c$a;->value:J

    .line 2
    .line 3
    return-wide v0
.end method
