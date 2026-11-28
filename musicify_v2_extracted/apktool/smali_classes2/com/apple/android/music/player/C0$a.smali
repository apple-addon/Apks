.class public final Lcom/apple/android/music/player/C0$a;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/C0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic T:Lcom/apple/android/music/player/C0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/C0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/C0$a;->T:Lcom/apple/android/music/player/C0;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p3, p2, p1, v0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 3
    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/C0$a;->T:Lcom/apple/android/music/player/C0;

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
