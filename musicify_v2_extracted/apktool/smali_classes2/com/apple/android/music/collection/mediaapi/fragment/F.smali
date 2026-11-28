.class public interface abstract Lcom/apple/android/music/collection/mediaapi/fragment/F;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/F$a;
    }
.end annotation


# static fields
.field public static final s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/F;->s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public a0(Lcom/apple/android/music/collection/mediaapi/fragment/F;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->requireContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const v0, 0x7f050015

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    instance-of p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/E;

    .line 19
    .line 20
    return p0

    .line 21
    :cond_0
    instance-of p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;

    .line 22
    .line 23
    return p0
.end method

.method public abstract dismiss()V
.end method

.method public e(Lcom/apple/android/music/collection/mediaapi/fragment/F;Landroidx/fragment/app/G;)Z
    .locals 4

    .line 1
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->a0(Lcom/apple/android/music/collection/mediaapi/fragment/F;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_2

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->dismiss()V

    .line 8
    .line 9
    .line 10
    new-instance p2, Lo7/E;

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->requireContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p2, v0}, Lo7/E;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->getArguments()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F;->s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v0, v1

    .line 39
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->getArguments()Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :cond_1
    invoke-virtual {p2, v0, v1}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return p1
.end method

.method public abstract getArguments()Landroid/os/Bundle;
.end method

.method public abstract requireContext()Landroid/content/Context;
.end method
