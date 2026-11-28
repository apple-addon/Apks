.class public final Lp1/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/l0;


# instance fields
.field public final a:Lp1/j;


# direct methods
.method public constructor <init>(Lp1/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/i;->a:Lp1/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lp1/j0;)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/i;->a:Lp1/j;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/j;->a:Landroid/content/ClipboardManager;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/ClipboardManager;->clearPrimaryClip()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p1, Lp1/j0;->a:Landroid/content/ClipData;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public final b()Lp1/j0;
    .locals 1

    .line 1
    iget-object p0, p0, Lp1/i;->a:Lp1/j;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/j;->a:Landroid/content/ClipboardManager;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lp1/j0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lp1/j0;-><init>(Landroid/content/ClipData;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final c()Landroid/content/ClipboardManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/i;->a:Lp1/j;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/j;->a:Landroid/content/ClipboardManager;

    .line 4
    .line 5
    return-object p0
.end method
