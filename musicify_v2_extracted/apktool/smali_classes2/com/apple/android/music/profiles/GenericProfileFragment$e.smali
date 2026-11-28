.class public final Lcom/apple/android/music/profiles/GenericProfileFragment$e;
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

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/GenericProfileFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;->b:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    iget-object p2, p1, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget-object p2, p2, Lq8/I0;->Y:Lq8/T0;

    .line 12
    .line 13
    iget-object p2, p2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 14
    .line 15
    move-object p4, p3

    .line 16
    iget-object p3, p1, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 17
    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    const/16 p6, 0x8

    .line 21
    .line 22
    const/4 p7, 0x0

    .line 23
    iget-object p4, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;->b:Landroid/view/View;

    .line 24
    .line 25
    const/4 p5, 0x0

    .line 26
    invoke-static/range {p1 .. p7}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$e;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 30
    .line 31
    invoke-static {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->r1(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    const-string p0, "favoriteToolbarTooltipViewLayout"

    .line 36
    .line 37
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p4

    .line 41
    :cond_1
    move-object p4, p3

    .line 42
    const-string p0, "mBinding"

    .line 43
    .line 44
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p4
.end method
