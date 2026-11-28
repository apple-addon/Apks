.class public final Lz3/w$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Landroid/net/Uri;

.field public c:Ljava/lang/String;

.field public d:Lz3/w$c$a;

.field public e:Lz3/w$e$a;

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/I;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/lang/String;

.field public h:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Lz3/w$j;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lz3/w$a;

.field public j:J

.field public k:Lz3/y;

.field public l:Lz3/w$f$a;

.field public m:Lz3/w$h;


# virtual methods
.method public final a()Lz3/w;
    .locals 11

    .line 1
    iget-object v0, p0, Lz3/w$b;->e:Lz3/w$e$a;

    .line 2
    .line 3
    iget-object v1, v0, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lz3/w$b;->b:Landroid/net/Uri;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz v2, :cond_3

    .line 22
    .line 23
    new-instance v1, Lz3/w$g;

    .line 24
    .line 25
    iget-object v3, p0, Lz3/w$b;->e:Lz3/w$e$a;

    .line 26
    .line 27
    iget-object v4, v3, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 28
    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    new-instance v0, Lz3/w$e;

    .line 32
    .line 33
    invoke-direct {v0, v3}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    move-object v4, v0

    .line 37
    iget-object v8, p0, Lz3/w$b;->h:LUf/E;

    .line 38
    .line 39
    iget-object v3, p0, Lz3/w$b;->c:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v5, p0, Lz3/w$b;->i:Lz3/w$a;

    .line 42
    .line 43
    iget-object v6, p0, Lz3/w$b;->f:Ljava/util/List;

    .line 44
    .line 45
    iget-object v7, p0, Lz3/w$b;->g:Ljava/lang/String;

    .line 46
    .line 47
    iget-wide v9, p0, Lz3/w$b;->j:J

    .line 48
    .line 49
    invoke-direct/range {v1 .. v10}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 50
    .line 51
    .line 52
    move-object v5, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move-object v5, v0

    .line 55
    :goto_2
    new-instance v2, Lz3/w;

    .line 56
    .line 57
    iget-object v0, p0, Lz3/w$b;->a:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    :goto_3
    move-object v3, v0

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    const-string v0, ""

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :goto_4
    iget-object v0, p0, Lz3/w$b;->d:Lz3/w$c$a;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    new-instance v4, Lz3/w$d;

    .line 72
    .line 73
    invoke-direct {v4, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lz3/w$b;->l:Lz3/w$f$a;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    new-instance v6, Lz3/w$f;

    .line 82
    .line 83
    invoke-direct {v6, v0}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lz3/w$b;->k:Lz3/y;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    :goto_5
    move-object v7, v0

    .line 91
    goto :goto_6

    .line 92
    :cond_5
    sget-object v0, Lz3/y;->L:Lz3/y;

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :goto_6
    iget-object v8, p0, Lz3/w$b;->m:Lz3/w$h;

    .line 96
    .line 97
    invoke-direct/range {v2 .. v8}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 98
    .line 99
    .line 100
    return-object v2
.end method
