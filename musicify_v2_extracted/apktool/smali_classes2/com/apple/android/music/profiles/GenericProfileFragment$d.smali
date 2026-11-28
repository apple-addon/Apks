.class public final Lcom/apple/android/music/profiles/GenericProfileFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/GenericProfileFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/GenericProfileFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$d;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 7

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$d;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    iget-object p3, p2, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 7
    .line 8
    const-string p4, "favoriteToolbarTooltipViewLayout"

    .line 9
    .line 10
    const/4 p5, 0x0

    .line 11
    if-eqz p3, :cond_3

    .line 12
    .line 13
    invoke-virtual {p3}, Landroid/view/View;->isLaidOut()Z

    .line 14
    .line 15
    .line 16
    move-result p6

    .line 17
    if-eqz p6, :cond_2

    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/view/View;->isLayoutRequested()Z

    .line 20
    .line 21
    .line 22
    move-result p6

    .line 23
    if-nez p6, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$d;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 26
    .line 27
    iget-object p0, v0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 32
    .line 33
    iget-object v1, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 34
    .line 35
    iget-object v2, v0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    const/16 v5, 0x8

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    move-object v3, p1

    .line 44
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p2}, Lcom/apple/android/music/profiles/GenericProfileFragment;->r1(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    invoke-static {p4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p5

    .line 55
    :cond_1
    const-string p0, "mBinding"

    .line 56
    .line 57
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p5

    .line 61
    :cond_2
    new-instance p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;

    .line 62
    .line 63
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment$e;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p3, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    invoke-static {p4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p5
.end method
