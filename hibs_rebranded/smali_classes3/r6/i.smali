.class public Lr6/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/i$b;
    }
.end annotation


# instance fields
.field public a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lr6/l;",
            "Lr6/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroid/util/ArrayMap;

    invoke-direct {v0}, Landroid/util/ArrayMap;-><init>()V

    iput-object v0, p0, Lr6/i;->a:Ljava/util/Map;

    .line 4
    invoke-virtual {p0}, Lr6/i;->c()V

    return-void
.end method

.method public synthetic constructor <init>(Lr6/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr6/i;-><init>()V

    return-void
.end method

.method public static b()Lr6/i;
    .locals 1

    .line 1
    invoke-static {}, Lr6/i$b;->a()Lr6/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a(Lr6/l;)Lr6/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lr6/i;->a:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lr6/m;

    .line 8
    .line 9
    return-object p1
.end method

.method public final c()V
    .locals 2

    .line 1
    sget-object v0, Lr6/l;->b:Lr6/l;

    .line 2
    .line 3
    new-instance v1, Lr6/h;

    .line 4
    .line 5
    invoke-direct {v1}, Lr6/h;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lr6/l;->c:Lr6/l;

    .line 12
    .line 13
    new-instance v1, Lr6/k;

    .line 14
    .line 15
    invoke-direct {v1}, Lr6/k;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lr6/l;->d:Lr6/l;

    .line 22
    .line 23
    new-instance v1, Lr6/f;

    .line 24
    .line 25
    invoke-direct {v1}, Lr6/f;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lr6/l;->f:Lr6/l;

    .line 32
    .line 33
    new-instance v1, Lr6/b;

    .line 34
    .line 35
    invoke-direct {v1}, Lr6/b;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lr6/l;->e:Lr6/l;

    .line 42
    .line 43
    new-instance v1, Lr6/a;

    .line 44
    .line 45
    invoke-direct {v1}, Lr6/a;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lr6/l;->h:Lr6/l;

    .line 52
    .line 53
    new-instance v1, Lr6/e;

    .line 54
    .line 55
    invoke-direct {v1}, Lr6/e;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lr6/l;->g:Lr6/l;

    .line 62
    .line 63
    new-instance v1, Lr6/g;

    .line 64
    .line 65
    invoke-direct {v1}, Lr6/g;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lr6/l;->i:Lr6/l;

    .line 72
    .line 73
    new-instance v1, Lr6/j;

    .line 74
    .line 75
    invoke-direct {v1}, Lr6/j;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0, v1}, Lr6/i;->d(Lr6/l;Lr6/m;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public d(Lr6/l;Lr6/m;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr6/i;->a:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
