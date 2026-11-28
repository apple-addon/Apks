.class public final Lׅ/kf;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/nf;


# direct methods
.method public constructor <init>(Lׅ/nf;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/kf;->В:Lׅ/nf;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/kf;->В:Lׅ/nf;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget v1, v1, Landroid/graphics/Insets;->bottom:I

    .line 22
    .line 23
    iput v1, v0, Lׅ/nf;->К:I

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/nf;->Х()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
