.class public final Lcom/apple/android/music/profiles/GenericProfileFragment$b;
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
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$b;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 6

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$b;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    iget-object v2, v1, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 7
    .line 8
    const-string v3, "classicalPrestoTooltipViewLayout"

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-eqz v5, :cond_2

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-nez v5, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$b;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 26
    .line 27
    iget-object v1, v0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, v1, Lq8/I0;->Z:Lq8/T0;

    .line 32
    .line 33
    iget-object v1, v1, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 34
    .line 35
    iget-object v2, v0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    const/16 v3, 0x8

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    move-object p5, p1

    .line 44
    move-object p2, v0

    .line 45
    move-object p3, v1

    .line 46
    move-object p4, v2

    .line 47
    move p7, v3

    .line 48
    move-object p8, v4

    .line 49
    move-object p6, v5

    .line 50
    invoke-static/range {p2 .. p8}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v4

    .line 58
    :cond_1
    const-string v0, "mBinding"

    .line 59
    .line 60
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v4

    .line 64
    :cond_2
    new-instance v0, Lcom/apple/android/music/profiles/GenericProfileFragment$c;

    .line 65
    .line 66
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment$c;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v4
.end method
