.class public final synthetic LR4/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/B;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Lkotlin/jvm/internal/D;

.field public final synthetic d:LR4/m;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/B;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;LR4/m;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR4/l;->a:Lkotlin/jvm/internal/B;

    .line 5
    .line 6
    iput-object p2, p0, LR4/l;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, LR4/l;->c:Lkotlin/jvm/internal/D;

    .line 9
    .line 10
    iput-object p4, p0, LR4/l;->d:LR4/m;

    .line 11
    .line 12
    iput-object p5, p0, LR4/l;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LO4/s;

    .line 2
    .line 3
    const-string v0, "entry"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LR4/l;->a:Lkotlin/jvm/internal/B;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 12
    .line 13
    iget-object v0, p0, LR4/l;->b:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, -0x1

    .line 20
    if-eq v2, v3, :cond_0

    .line 21
    .line 22
    iget-object v3, p0, LR4/l;->c:Lkotlin/jvm/internal/D;

    .line 23
    .line 24
    iget v4, v3, Lkotlin/jvm/internal/D;->a:I

    .line 25
    .line 26
    add-int/2addr v2, v1

    .line 27
    invoke-virtual {v0, v4, v2}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput v2, v3, Lkotlin/jvm/internal/D;->a:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 35
    .line 36
    :goto_0
    iget-object v1, p1, LO4/s;->b:LO4/G;

    .line 37
    .line 38
    iget-object v2, p0, LR4/l;->d:LR4/m;

    .line 39
    .line 40
    iget-object p0, p0, LR4/l;->e:Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-virtual {v2, v1, p0, p1, v0}, LR4/m;->a(LO4/G;Landroid/os/Bundle;LO4/s;Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
