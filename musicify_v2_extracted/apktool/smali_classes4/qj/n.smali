.class public final Lqj/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lqj/l;

.field public final b:Laj/c;

.field public final c:LEi/k;

.field public final d:Laj/g;

.field public final e:Laj/h;

.field public final f:Laj/a;

.field public final g:LWi/p;

.field public final h:Lqj/N;

.field public final i:Lqj/E;


# direct methods
.method public constructor <init>(Lqj/l;Laj/c;LEi/k;Laj/g;Laj/h;Laj/a;LWi/p;Lqj/N;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "containingDeclaration"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "versionRequirementTable"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "metadataVersion"

    .line 22
    .line 23
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "typeParameters"

    .line 27
    .line 28
    invoke-static {p9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lqj/n;->a:Lqj/l;

    .line 35
    .line 36
    iput-object p2, p0, Lqj/n;->b:Laj/c;

    .line 37
    .line 38
    iput-object p3, p0, Lqj/n;->c:LEi/k;

    .line 39
    .line 40
    iput-object p4, p0, Lqj/n;->d:Laj/g;

    .line 41
    .line 42
    iput-object p5, p0, Lqj/n;->e:Laj/h;

    .line 43
    .line 44
    iput-object p6, p0, Lqj/n;->f:Laj/a;

    .line 45
    .line 46
    iput-object p7, p0, Lqj/n;->g:LWi/p;

    .line 47
    .line 48
    move-object p1, p0

    .line 49
    new-instance p0, Lqj/N;

    .line 50
    .line 51
    new-instance p2, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string p4, "Deserializer for \""

    .line 54
    .line 55
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p3}, LEi/k;->getName()Ldj/f;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const/16 p3, 0x22

    .line 66
    .line 67
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p4

    .line 74
    if-eqz p7, :cond_1

    .line 75
    .line 76
    new-instance p2, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string p3, "Class \'"

    .line 79
    .line 80
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p7}, LWi/p;->b()Ldj/b;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    invoke-virtual {p3}, Ldj/b;->a()Ldj/c;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    iget-object p3, p3, Ldj/c;->a:Ldj/d;

    .line 92
    .line 93
    iget-object p3, p3, Ldj/d;->a:Ljava/lang/String;

    .line 94
    .line 95
    const/16 p5, 0x27

    .line 96
    .line 97
    invoke-static {p2, p3, p5}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-nez p2, :cond_0

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_0
    :goto_0
    move-object p5, p2

    .line 105
    move-object p2, p8

    .line 106
    move-object p3, p9

    .line 107
    goto :goto_2

    .line 108
    :cond_1
    :goto_1
    const-string p2, "[container not found]"

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :goto_2
    invoke-direct/range {p0 .. p5}, Lqj/N;-><init>(Lqj/n;Lqj/N;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iput-object p0, p1, Lqj/n;->h:Lqj/N;

    .line 115
    .line 116
    new-instance p0, Lqj/E;

    .line 117
    .line 118
    invoke-direct {p0, p1}, Lqj/E;-><init>(Lqj/n;)V

    .line 119
    .line 120
    .line 121
    iput-object p0, p1, Lqj/n;->i:Lqj/E;

    .line 122
    .line 123
    return-void
.end method

.method public static synthetic b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;
    .locals 7

    .line 1
    iget-object v3, p0, Lqj/n;->b:Laj/c;

    .line 2
    .line 3
    iget-object v4, p0, Lqj/n;->d:Laj/g;

    .line 4
    .line 5
    iget-object v5, p0, Lqj/n;->e:Laj/h;

    .line 6
    .line 7
    iget-object v6, p0, Lqj/n;->f:Laj/a;

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    invoke-virtual/range {v0 .. v6}, Lqj/n;->a(LEi/k;Ljava/util/List;Laj/c;Laj/g;Laj/h;Laj/a;)Lqj/n;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public final a(LEi/k;Ljava/util/List;Laj/c;Laj/g;Laj/h;Laj/a;)Lqj/n;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/k;",
            "Ljava/util/List<",
            "LYi/r;",
            ">;",
            "Laj/c;",
            "Laj/g;",
            "Laj/h;",
            "Laj/a;",
            ")",
            "Lqj/n;"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p6

    .line 2
    .line 3
    const-string v0, "typeParameterProtos"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "nameResolver"

    .line 9
    .line 10
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "versionRequirementTable"

    .line 14
    .line 15
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "metadataVersion"

    .line 19
    .line 20
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lqj/n;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iget v2, v6, Laj/a;->b:I

    .line 27
    .line 28
    if-ne v2, v1, :cond_0

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    iget v4, v6, Laj/a;->c:I

    .line 32
    .line 33
    if-ge v4, v3, :cond_1

    .line 34
    .line 35
    :cond_0
    if-le v2, v1, :cond_2

    .line 36
    .line 37
    :cond_1
    :goto_0
    move-object v5, p5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object p5, p0, Lqj/n;->e:Laj/h;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :goto_1
    iget-object v8, p0, Lqj/n;->h:Lqj/N;

    .line 43
    .line 44
    iget-object v1, p0, Lqj/n;->a:Lqj/l;

    .line 45
    .line 46
    iget-object v7, p0, Lqj/n;->g:LWi/p;

    .line 47
    .line 48
    move-object v3, p1

    .line 49
    move-object v9, p2

    .line 50
    move-object v2, p3

    .line 51
    move-object v4, p4

    .line 52
    invoke-direct/range {v0 .. v9}, Lqj/n;-><init>(Lqj/l;Laj/c;LEi/k;Laj/g;Laj/h;Laj/a;LWi/p;Lqj/N;Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method
