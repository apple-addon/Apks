.class public final synthetic Lva/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replay/ReplayFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/replay/ReplayFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lva/b;->a:Lcom/apple/android/music/replay/ReplayFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p0, p0, Lva/b;->a:Lcom/apple/android/music/replay/ReplayFragment;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->e1()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
