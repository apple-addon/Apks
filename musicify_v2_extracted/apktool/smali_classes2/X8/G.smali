.class public final synthetic LX8/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:LX8/m0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:Lcom/apple/android/music/common/t0;


# direct methods
.method public synthetic constructor <init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/G;->a:LX8/m0;

    .line 5
    .line 6
    iput-object p2, p0, LX8/G;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, LX8/G;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LX8/G;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    iput-object p5, p0, LX8/G;->e:Lcom/apple/android/music/common/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/G1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    instance-of p2, p1, Lq8/qf;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lq8/qf;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/16 p2, 0x147

    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 24
    .line 25
    const-string p2, "getRoot(...)"

    .line 26
    .line 27
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, LX8/G;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    iget-object v2, p0, LX8/G;->d:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    iget-object v4, p0, LX8/G;->e:Lcom/apple/android/music/common/t0;

    .line 35
    .line 36
    iget-object v7, p0, LX8/G;->a:LX8/m0;

    .line 37
    .line 38
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v0, LX8/J;

    .line 42
    .line 43
    iget-object v6, p0, LX8/G;->c:Ljava/lang/String;

    .line 44
    .line 45
    const/4 v8, 0x0

    .line 46
    move v5, p3

    .line 47
    invoke-direct/range {v0 .. v8}, LX8/J;-><init>(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;ILjava/lang/String;LX8/m0;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LX8/K;

    .line 54
    .line 55
    invoke-direct {p0, v5, v4, v3}, LX8/K;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method
