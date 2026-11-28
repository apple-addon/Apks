.class public final synthetic Lcom/apple/android/music/library2/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/m;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:I

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/l;->a:Lcom/apple/android/music/library2/m;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/l;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library2/l;->c:Landroid/view/View;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/library2/l;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library2/l;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    iget v3, p0, Lcom/apple/android/music/library2/l;->d:I

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/library2/l;->e:Landroid/os/Bundle;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library2/l;->a:Lcom/apple/android/music/library2/m;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library2/l;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/library2/l;->c:Landroid/view/View;

    .line 16
    .line 17
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/m;->F0(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;Z)Lkotlin/Unit;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
