.class public final Lcom/apple/android/music/common/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/r;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/t;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/t;->a:Lcom/apple/android/music/common/r;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const p1, 0x7f0a008c

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
