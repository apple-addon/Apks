.class public final LN8/c$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:I

.field public final e:Ljava/util/ArrayList;

.field public f:LN8/c$d;

.field public final g:Ljava/util/ArrayList;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Z

.field public n:Ljava/lang/String;

.field public o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN8/c$b;->e:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LN8/c$b;->g:Ljava/util/ArrayList;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()LN8/c;
    .locals 11

    .line 1
    new-instance v0, LN8/c;

    .line 2
    .line 3
    iget-object v1, p0, LN8/c$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LN8/c$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LN8/c$b;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget v4, p0, LN8/c$b;->d:I

    .line 10
    .line 11
    iget-object v5, p0, LN8/c$b;->e:Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v6, p0, LN8/c$b;->o:Ljava/util/Map;

    .line 14
    .line 15
    iget-object v7, p0, LN8/c$b;->h:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, p0, LN8/c$b;->i:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, p0, LN8/c$b;->g:Ljava/util/ArrayList;

    .line 20
    .line 21
    const-string v10, "impressionTimes"

    .line 22
    .line 23
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v10, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v1, v0, LN8/c;->a:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput v1, v0, LN8/c;->b:I

    .line 38
    .line 39
    iput-object v2, v0, LN8/c;->c:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v3, v0, LN8/c;->d:Ljava/lang/String;

    .line 42
    .line 43
    iput v4, v0, LN8/c;->e:I

    .line 44
    .line 45
    iput-object v5, v0, LN8/c;->f:Ljava/util/List;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    iput-object v1, v0, LN8/c;->g:Ljava/lang/Integer;

    .line 49
    .line 50
    iput-object v1, v0, LN8/c;->i:Ljava/util/Map;

    .line 51
    .line 52
    iput-object v6, v0, LN8/c;->j:Ljava/util/Map;

    .line 53
    .line 54
    iput-object v7, v0, LN8/c;->n:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v8, v0, LN8/c;->o:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v9, v0, LN8/c;->k:Ljava/util/List;

    .line 59
    .line 60
    iget-object v2, p0, LN8/c$b;->j:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v2, v0, LN8/c;->p:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v2, p0, LN8/c$b;->k:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v2, v0, LN8/c;->q:Ljava/lang/String;

    .line 67
    .line 68
    iget-boolean v2, p0, LN8/c$b;->l:Z

    .line 69
    .line 70
    iput-boolean v2, v0, LN8/c;->r:Z

    .line 71
    .line 72
    iget-boolean v2, p0, LN8/c$b;->m:Z

    .line 73
    .line 74
    iput-boolean v2, v0, LN8/c;->s:Z

    .line 75
    .line 76
    iget-object v2, p0, LN8/c$b;->f:LN8/c$d;

    .line 77
    .line 78
    iput-object v2, v0, LN8/c;->l:LN8/c$d;

    .line 79
    .line 80
    iput-object v1, v0, LN8/c;->m:Ljava/lang/String;

    .line 81
    .line 82
    iput-object v1, v0, LN8/c;->h:Ljava/lang/String;

    .line 83
    .line 84
    iget-object p0, p0, LN8/c$b;->n:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p0, v0, LN8/c;->t:Ljava/lang/String;

    .line 87
    .line 88
    return-object v0
.end method

.method public final b(J)V
    .locals 1

    .line 1
    iget-object p0, p0, LN8/c$b;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p2, "s"

    .line 19
    .line 20
    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
