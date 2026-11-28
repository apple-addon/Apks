.class public final Lׅ/fe;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic B:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/progressindicator/CircularProgressIndicator;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/fe;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fe;->B:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/fe;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/fe;->B:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 7
    .line 8
    iget-boolean v1, v0, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->H:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget v1, v0, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->Р:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    const/4 v0, 0x0

    .line 19
    iget-object v1, p0, Lׅ/fe;->B:Lcom/google/android/material/progressindicator/CircularProgressIndicator;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->setIndeterminate(Z)V

    .line 22
    .line 23
    .line 24
    iget v0, v1, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->A:I

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lcom/google/android/material/progressindicator/CircularProgressIndicator;->B(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
