.class public final enum Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/google/gson/annotations/JsonAdapter;
    value = Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus$Adapter;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus$Adapter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum c:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum d:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum e:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum f:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum g:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final enum h:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

.field public static final synthetic i:[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Queued"

    .line 5
    .line 6
    const-string v3, "QUEUED"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->b:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "Converting"

    .line 17
    .line 18
    const-string v3, "CONVERTING"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->c:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "ReadyToTransfer"

    .line 29
    .line 30
    const-string v3, "READYTOTRANSFER"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->d:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "Transferring"

    .line 41
    .line 42
    const-string v3, "TRANSFERRING"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->e:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "Completed"

    .line 53
    .line 54
    const-string v3, "COMPLETED"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->f:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "CompletedWithError"

    .line 65
    .line 66
    const-string v3, "COMPLETEDWITHERROR"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->g:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "Failed"

    .line 77
    .line 78
    const-string v3, "FAILED"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->h:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->a()[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->i:[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 90
    .line 91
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
    iput-object p3, p0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;
    .locals 3

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 3
    .line 4
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->b:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->c:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->d:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->e:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->f:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->g:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    aput-object v1, v0, v2

    .line 33
    .line 34
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->h:Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 35
    .line 36
    const/4 v2, 0x6

    .line 37
    aput-object v1, v0, v2

    .line 38
    .line 39
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->values()[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->i:[Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/SyncSyncJobStatus;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
