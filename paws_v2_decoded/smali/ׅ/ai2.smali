.class public final synthetic Lׅ/ai2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/zy0;
.implements Lׅ/sy0;


# instance fields
.field public final synthetic В:Lׅ/ox1;


# direct methods
.method public synthetic constructor <init>(Lׅ/ox1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ai2;->В:Lׅ/ox1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Lׅ/rj;->Н:Lׅ/zm0;

    .line 4
    .line 5
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p1, v0, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/ai2;->В:Lׅ/ox1;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->s(Lׅ/ti1;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public В(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const-string v2, "unknown error"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 9
    .line 10
    .line 11
    instance-of v1, p1, Lׅ/x5;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast p1, Lׅ/x5;

    .line 16
    .line 17
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 18
    .line 19
    iget-object v1, p1, Lׅ/x5;->B:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    iget v1, v1, Lcom/google/android/gms/common/api/Status;->B:I

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, v1, p1, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget-object p1, Lׅ/rj;->Н:Lׅ/zm0;

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/ai2;->В:Lׅ/ox1;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->s(Lׅ/ti1;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
