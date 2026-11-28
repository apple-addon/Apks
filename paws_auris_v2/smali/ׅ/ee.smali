.class public final Lׅ/ee;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/progressindicator/CircularProgressIndicator;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ee;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ee;->A:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ee;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ee;->A:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->В(Lcom/google/android/material/progressindicator/CircularProgressIndicator;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lׅ/ee;->A:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 13
    .line 14
    iget v1, v0, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->y:I

    .line 15
    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
