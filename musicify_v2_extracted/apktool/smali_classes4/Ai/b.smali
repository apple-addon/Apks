.class public final LAi/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/LinkedHashSet;

.field public static final b:Ldj/b;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, LNi/B;->a:Ldj/c;

    .line 2
    .line 3
    sget-object v1, LNi/B;->h:Ldj/c;

    .line 4
    .line 5
    sget-object v2, LNi/B;->i:Ldj/c;

    .line 6
    .line 7
    sget-object v3, LNi/B;->c:Ldj/c;

    .line 8
    .line 9
    sget-object v4, LNi/B;->d:Ldj/c;

    .line 10
    .line 11
    sget-object v5, LNi/B;->f:Ldj/c;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ldj/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Iterable;

    .line 22
    .line 23
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ldj/c;

    .line 43
    .line 44
    const-string v3, "topLevelFqName"

    .line 45
    .line 46
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Ldj/b;

    .line 50
    .line 51
    invoke-virtual {v2}, Ldj/c;->b()Ldj/c;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iget-object v2, v2, Ldj/c;->a:Ldj/d;

    .line 56
    .line 57
    invoke-virtual {v2}, Ldj/d;->f()Ldj/f;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-direct {v3, v4, v2}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    sput-object v1, LAi/b;->a:Ljava/util/LinkedHashSet;

    .line 69
    .line 70
    sget-object v0, LNi/B;->g:Ldj/c;

    .line 71
    .line 72
    const-string v1, "REPEATABLE_ANNOTATION"

    .line 73
    .line 74
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v1, Ldj/b;

    .line 78
    .line 79
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 84
    .line 85
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v1, v2, v0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 90
    .line 91
    .line 92
    sput-object v1, LAi/b;->b:Ldj/b;

    .line 93
    .line 94
    return-void
.end method
