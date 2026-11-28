.class public final Lq8/G0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/R0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq8/G0;->E(Lq8/w0;Landroidx/recyclerview/widget/RecyclerView;LZ6/f;Lf8/g;Landroidx/recyclerview/widget/RecyclerView$t;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/f;

.field public final synthetic b:Landroidx/paging/h$b;

.field public final synthetic c:Landroidx/paging/T$d;

.field public final synthetic d:LZ6/a;

.field public final synthetic e:Lf8/g;

.field public final synthetic f:I

.field public final synthetic g:Landroidx/paging/g;


# direct methods
.method public constructor <init>(LZ6/f;Landroidx/paging/h$b;Landroidx/paging/T$d;LZ6/a;Lf8/g;ILandroidx/paging/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq8/G0$a;->a:LZ6/f;

    .line 5
    .line 6
    iput-object p2, p0, Lq8/G0$a;->b:Landroidx/paging/h$b;

    .line 7
    .line 8
    iput-object p3, p0, Lq8/G0$a;->c:Landroidx/paging/T$d;

    .line 9
    .line 10
    iput-object p4, p0, Lq8/G0$a;->d:LZ6/a;

    .line 11
    .line 12
    iput-object p5, p0, Lq8/G0$a;->e:Lf8/g;

    .line 13
    .line 14
    iput p6, p0, Lq8/G0$a;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Lq8/G0$a;->g:Landroidx/paging/g;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lq8/G0$a;->a:LZ6/f;

    .line 2
    .line 3
    invoke-interface {p1, p2}, LZ6/f;->getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, v0}, LZ6/f;->removeItemAt(I)V

    .line 11
    .line 12
    .line 13
    instance-of p2, p2, Lcom/apple/android/music/model/SocialProfile;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lq8/G0$a;->b:Landroidx/paging/h$b;

    .line 18
    .line 19
    invoke-virtual {p2}, Landroidx/paging/h$b;->a()Landroidx/paging/h;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const-string v0, "dataSource"

    .line 24
    .line 25
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v5, p0, Lq8/G0$a;->c:Landroidx/paging/T$d;

    .line 29
    .line 30
    sget-object v3, LNj/k0;->a:LNj/k0;

    .line 31
    .line 32
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 33
    .line 34
    sget-object v2, LXj/b;->b:LXj/b;

    .line 35
    .line 36
    new-instance v7, Landroidx/paging/u;

    .line 37
    .line 38
    invoke-direct {v7, v2, p2}, Landroidx/paging/u;-><init>(Lei/e;Landroidx/paging/h;)V

    .line 39
    .line 40
    .line 41
    iget p2, v5, Landroidx/paging/T$d;->a:I

    .line 42
    .line 43
    invoke-virtual {v7, p2}, Landroidx/paging/u;->a(I)V

    .line 44
    .line 45
    .line 46
    sget p2, Landroidx/paging/T;->k:I

    .line 47
    .line 48
    sget-object p2, LUj/q;->a:LOj/e;

    .line 49
    .line 50
    invoke-virtual {p2}, LOj/e;->z0()LOj/e;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const/4 v4, 0x0

    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-static/range {v1 .. v8}, Landroidx/paging/T$c;->a(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)Landroidx/paging/g;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    iget-object v0, p0, Lq8/G0$a;->d:LZ6/a;

    .line 62
    .line 63
    iget-object v0, v0, LT4/Y;->d:Landroidx/paging/a;

    .line 64
    .line 65
    invoke-virtual {v0, p2}, Landroidx/paging/a;->d(Landroidx/paging/T;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-nez p2, :cond_1

    .line 73
    .line 74
    instance-of p2, p1, Lcom/apple/android/music/model/PageModule;

    .line 75
    .line 76
    if-eqz p2, :cond_1

    .line 77
    .line 78
    iget-object p2, p0, Lq8/G0$a;->e:Lf8/g;

    .line 79
    .line 80
    check-cast p2, Lf8/a;

    .line 81
    .line 82
    iget p0, p0, Lq8/G0$a;->f:I

    .line 83
    .line 84
    check-cast p1, Lcom/apple/android/music/model/PageModule;

    .line 85
    .line 86
    invoke-virtual {p2, p0, p1}, Lf8/a;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_1
    iget-object p0, p0, Lq8/G0$a;->g:Landroidx/paging/g;

    .line 91
    .line 92
    invoke-virtual {p0}, Landroidx/paging/T;->f()Landroidx/paging/h;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Landroidx/paging/h;->c()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
