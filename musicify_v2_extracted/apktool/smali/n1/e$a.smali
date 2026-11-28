.class public final Ln1/e$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln1/e;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ln1/e;


# direct methods
.method public constructor <init>(Ln1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln1/e$a;->a:Ln1/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object p0, p0, Ln1/e$a;->a:Ln1/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Ln1/e;->f:Z

    .line 5
    .line 6
    new-instance v1, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Ln1/e;->d:LB0/c;

    .line 12
    .line 13
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget v4, v2, LB0/c;->c:I

    .line 16
    .line 17
    move v5, v0

    .line 18
    :goto_0
    iget-object v6, p0, Ln1/e;->e:LB0/c;

    .line 19
    .line 20
    if-ge v5, v4, :cond_1

    .line 21
    .line 22
    aget-object v7, v3, v5

    .line 23
    .line 24
    check-cast v7, Lo1/E;

    .line 25
    .line 26
    iget-object v6, v6, LB0/c;->a:[Ljava/lang/Object;

    .line 27
    .line 28
    aget-object v6, v6, v5

    .line 29
    .line 30
    check-cast v6, Ln1/c;

    .line 31
    .line 32
    iget-object v7, v7, Lo1/E;->i0:Lo1/b0;

    .line 33
    .line 34
    iget-object v7, v7, Lo1/b0;->f:LO0/i$c;

    .line 35
    .line 36
    iget-boolean v8, v7, LO0/i$c;->H:Z

    .line 37
    .line 38
    if-eqz v8, :cond_0

    .line 39
    .line 40
    invoke-static {v7, v6, v1}, Ln1/e;->b(LO0/i$c;Ln1/c;Ljava/util/HashSet;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v2}, LB0/c;->o()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6}, LB0/c;->o()V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Ln1/e;->b:LB0/c;

    .line 53
    .line 54
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 55
    .line 56
    iget v4, v2, LB0/c;->c:I

    .line 57
    .line 58
    :goto_1
    iget-object v5, p0, Ln1/e;->c:LB0/c;

    .line 59
    .line 60
    if-ge v0, v4, :cond_3

    .line 61
    .line 62
    aget-object v6, v3, v0

    .line 63
    .line 64
    check-cast v6, Lo1/c;

    .line 65
    .line 66
    iget-object v5, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 67
    .line 68
    aget-object v5, v5, v0

    .line 69
    .line 70
    check-cast v5, Ln1/c;

    .line 71
    .line 72
    iget-boolean v7, v6, LO0/i$c;->H:Z

    .line 73
    .line 74
    if-eqz v7, :cond_2

    .line 75
    .line 76
    invoke-static {v6, v5, v1}, Ln1/e;->b(LO0/i$c;Ln1/c;Ljava/util/HashSet;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    invoke-virtual {v2}, LB0/c;->o()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, LB0/c;->o()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lo1/c;

    .line 103
    .line 104
    invoke-virtual {v0}, Lo1/c;->t2()V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0
.end method
