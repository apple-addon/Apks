.class public final Lcom/apple/android/music/events/SnackBarEvent;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:LW7/d$c;

.field public final e:I

.field public final f:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View$OnClickListener;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/google/android/material/snackbar/Snackbar$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 4
    iput p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->a:I

    return-void
.end method

.method public constructor <init>(IILandroid/view/View$OnClickListener;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(I)V

    .line 8
    iput p2, p0, Lcom/apple/android/music/events/SnackBarEvent;->c:I

    if-eqz p3, :cond_0

    .line 9
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->f:Ljava/lang/ref/WeakReference;

    :cond_0
    return-void
.end method

.method public constructor <init>(LW7/d$c;)V
    .locals 2

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->d:LW7/d$c;

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v1, v0}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LW7/d$c;I)V
    .locals 0

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->d:LW7/d$c;

    .line 12
    iput p2, p0, Lcom/apple/android/music/events/SnackBarEvent;->e:I

    return-void
.end method

.method public constructor <init>(LW7/d$c;Ljava/lang/String;)V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->d:LW7/d$c;

    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0, p2}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LW7/d$c;Ljava/lang/String;I)V
    .locals 0

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->d:LW7/d$c;

    .line 18
    invoke-virtual {p1, p3, p2}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/events/SnackBarEvent;->b:Ljava/lang/String;

    return-void
.end method
