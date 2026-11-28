.class public final synthetic Lh/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Lh/e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lh/b;

.field public final synthetic d:Li/a;


# direct methods
.method public synthetic constructor <init>(Lh/e;Ljava/lang/String;Lh/b;Li/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh/d;->a:Lh/e;

    .line 5
    .line 6
    iput-object p2, p0, Lh/d;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lh/d;->c:Lh/b;

    .line 9
    .line 10
    iput-object p4, p0, Lh/d;->d:Li/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 3

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    iget-object v0, p0, Lh/d;->a:Lh/e;

    .line 4
    .line 5
    iget-object v1, p0, Lh/d;->b:Ljava/lang/String;

    .line 6
    .line 7
    if-ne p1, p2, :cond_1

    .line 8
    .line 9
    iget-object p1, v0, Lh/e;->e:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    new-instance p2, Lh/e$a;

    .line 12
    .line 13
    iget-object v2, p0, Lh/d;->c:Lh/b;

    .line 14
    .line 15
    iget-object p0, p0, Lh/d;->d:Li/a;

    .line 16
    .line 17
    invoke-direct {p2, p0, v2}, Lh/e$a;-><init>(Li/a;Lh/b;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    iget-object p1, v0, Lh/e;->f:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-interface {v2, p2}, Lh/b;->c(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p1, v0, Lh/e;->g:Landroid/os/Bundle;

    .line 42
    .line 43
    const-class p2, Lh/a;

    .line 44
    .line 45
    invoke-static {p1, v1, p2}, Lr2/b;->a(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lh/a;

    .line 50
    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget p1, p2, Lh/a;->a:I

    .line 57
    .line 58
    iget-object p2, p2, Lh/a;->b:Landroid/content/Intent;

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2}, Li/a;->c(ILandroid/content/Intent;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {v2, p0}, Lh/b;->c(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    sget-object p0, Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;

    .line 69
    .line 70
    if-ne p0, p2, :cond_2

    .line 71
    .line 72
    iget-object p0, v0, Lh/e;->e:Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-interface {p0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    sget-object p0, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 79
    .line 80
    if-ne p0, p2, :cond_3

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lh/e;->f(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
.end method
