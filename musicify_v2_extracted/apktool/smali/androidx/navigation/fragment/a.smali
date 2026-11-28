.class public final synthetic Landroidx/navigation/fragment/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/fragment/app/K;


# instance fields
.field public final synthetic a:Landroidx/navigation/fragment/b;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/fragment/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigation/fragment/a;->a:Landroidx/navigation/fragment/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Landroidx/fragment/app/G;Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/navigation/fragment/a;->a:Landroidx/navigation/fragment/b;

    .line 7
    .line 8
    iget-object p1, p0, Landroidx/navigation/fragment/b;->e:Ljava/util/LinkedHashSet;

    .line 9
    .line 10
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1, v0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v0, p0, Landroidx/navigation/fragment/b;->f:Landroidx/navigation/fragment/b$b;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p0, p0, Landroidx/navigation/fragment/b;->g:Ljava/util/LinkedHashMap;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getTag()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-void
.end method
