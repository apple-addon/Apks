.class public final Lcom/apple/android/music/library/fragments/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Landroid/view/View;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/B;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/B;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;->b:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 8
    .line 9
    iget-object v0, v0, Lq8/s8;->g0:Lq8/T0;

    .line 10
    .line 11
    iget-object v0, v0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;->a:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/Y;->w()V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
