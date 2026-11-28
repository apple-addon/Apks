.class public final Lcom/apple/android/music/profiles/GenericProfileFragment$c;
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
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$c;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment$c;->b:Landroid/view/View;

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
    move-object p1, p0

    .line 5
    iget-object p0, p1, Lcom/apple/android/music/profiles/GenericProfileFragment$c;->a:Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object p2, p2, Lq8/I0;->Z:Lq8/T0;

    .line 13
    .line 14
    iget-object p2, p2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    move-object p4, p1

    .line 17
    move-object p1, p2

    .line 18
    iget-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/16 p5, 0x8

    .line 23
    .line 24
    const/4 p6, 0x0

    .line 25
    iget-object p3, p4, Lcom/apple/android/music/profiles/GenericProfileFragment$c;->b:Landroid/view/View;

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const-string p0, "classicalPrestoTooltipViewLayout"

    .line 33
    .line 34
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p3

    .line 38
    :cond_1
    const-string p0, "mBinding"

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p3
.end method
