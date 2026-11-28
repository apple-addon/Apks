.class public final Lsj/j$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsj/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/util/LinkedHashMap;

.field public final b:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "Ldj/f;",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic d:Lsj/j;


# direct methods
.method public constructor <init>(Lsj/j;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsj/j$c;->d:Lsj/j;

    .line 5
    .line 6
    iget-object v0, p1, Lsj/j;->e:LYi/b;

    .line 7
    .line 8
    iget-object v0, v0, LYi/b;->V:Ljava/util/List;

    .line 9
    .line 10
    const-string v1, "getEnumEntryList(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v0, Ljava/lang/Iterable;

    .line 16
    .line 17
    const/16 v1, 0xa

    .line 18
    .line 19
    invoke-static {v0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-static {v1}, Lbi/G;->n(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/16 v2, 0x10

    .line 28
    .line 29
    if-ge v1, v2, :cond_0

    .line 30
    .line 31
    move v1, v2

    .line 32
    :cond_0
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    move-object v3, v1

    .line 52
    check-cast v3, LYi/f;

    .line 53
    .line 54
    iget-object v4, p1, Lsj/j;->x:Lqj/n;

    .line 55
    .line 56
    iget-object v4, v4, Lqj/n;->b:Laj/c;

    .line 57
    .line 58
    iget v3, v3, LYi/f;->d:I

    .line 59
    .line 60
    invoke-static {v4, v3}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iput-object v2, p0, Lsj/j$c;->a:Ljava/util/LinkedHashMap;

    .line 69
    .line 70
    iget-object p1, p0, Lsj/j$c;->d:Lsj/j;

    .line 71
    .line 72
    iget-object v0, p1, Lsj/j;->x:Lqj/n;

    .line 73
    .line 74
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 75
    .line 76
    iget-object v0, v0, Lqj/l;->a:Ltj/c;

    .line 77
    .line 78
    new-instance v1, Lsj/k;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1}, Lsj/k;-><init>(Lsj/j$c;Lsj/j;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lsj/j$c;->b:Ltj/h;

    .line 88
    .line 89
    iget-object p1, p0, Lsj/j$c;->d:Lsj/j;

    .line 90
    .line 91
    iget-object p1, p1, Lsj/j;->x:Lqj/n;

    .line 92
    .line 93
    iget-object p1, p1, Lqj/n;->a:Lqj/l;

    .line 94
    .line 95
    iget-object p1, p1, Lqj/l;->a:Ltj/c;

    .line 96
    .line 97
    new-instance v0, LRi/g;

    .line 98
    .line 99
    const/4 v1, 0x1

    .line 100
    invoke-direct {v0, p0, v1}, LRi/g;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    new-instance v1, Ltj/c$h;

    .line 107
    .line 108
    invoke-direct {v1, p1, v0}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 109
    .line 110
    .line 111
    iput-object v1, p0, Lsj/j$c;->c:Ltj/i;

    .line 112
    .line 113
    return-void
.end method
