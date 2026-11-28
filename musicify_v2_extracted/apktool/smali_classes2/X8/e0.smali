.class public final LX8/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/E1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:LX8/m0;

.field public final synthetic c:Lcom/apple/android/music/common/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/e0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, LX8/e0;->b:LX8/m0;

    .line 7
    .line 8
    iput-object p3, p0, LX8/e0;->c:Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/E1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of v0, p2, Lq8/gf;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/gf;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, LX8/c0;

    .line 22
    .line 23
    iget-object v0, p0, LX8/e0;->c:Lcom/apple/android/music/common/t0;

    .line 24
    .line 25
    iget-object v1, p0, LX8/e0;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-direct {p2, p3, v0, v1}, LX8/c0;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 28
    .line 29
    .line 30
    iget-object v8, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v8, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, LX8/d0;

    .line 36
    .line 37
    invoke-direct {p2, p3, v0, v1}, LX8/d0;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v8, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const-string v4, "ShelfItem"

    .line 48
    .line 49
    const/16 v7, 0x60

    .line 50
    .line 51
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    move v3, p3

    .line 55
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LX8/e0;->b:LX8/m0;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const p1, 0x7f0a0786

    .line 68
    .line 69
    .line 70
    invoke-virtual {v8, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method
