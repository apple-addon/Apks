.class public final Lׅ/vx1;
.super Lcom/google/android/gms/common/api/internal/BasePendingResult;
.source "_"


# instance fields
.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/vx1;->h:I

    invoke-direct {p0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Looper;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/vx1;->h:I

    invoke-direct {p0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final n(Lcom/google/android/gms/common/api/Status;)Lׅ/ck1;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/vx1;->h:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lׅ/wj;->Н:Lׅ/sn0;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-instance v0, Lׅ/ai2;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p1, v1}, Lׅ/ai2;-><init>(Lcom/google/android/gms/common/api/Status;I)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_1
    return-object p1

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
