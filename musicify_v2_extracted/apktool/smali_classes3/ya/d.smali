.class public final Lya/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/R0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lya/k;

.field public final synthetic b:Lcom/apple/android/music/common/t0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lya/k;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/d;->a:Lya/k;

    .line 5
    .line 6
    iput-object p2, p0, Lya/d;->b:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lya/d;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/R0;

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
    instance-of v0, p2, Lq8/Xb;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Xb;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object p2, p0, Lya/d;->a:Lya/k;

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Lya/k;->b(I)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    new-instance p3, Lya/b;

    .line 28
    .line 29
    iget-object v0, p0, Lya/d;->b:Lcom/apple/android/music/common/t0;

    .line 30
    .line 31
    iget-object p0, p0, Lya/d;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    invoke-direct {p3, p2, v0, p0}, Lya/b;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    new-instance p3, Lya/c;

    .line 42
    .line 43
    invoke-direct {p3, p2, v0, p0}, Lya/c;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method
