.class public final Ll0/E;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ll0/m1;

.field public b:I

.field public final c:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Loi/l<",
            "Lk0/a;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll0/m1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/E;->a:Ll0/m1;

    .line 5
    .line 6
    new-instance p1, LB0/c;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    new-array v0, v0, [Loi/l;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v1, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Ll0/E;->c:LB0/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget v0, p0, Ll0/E;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Ll0/E;->b:I

    .line 6
    .line 7
    return-void
.end method

.method public final b()Z
    .locals 11

    .line 1
    iget v0, p0, Ll0/E;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Ll0/E;->b:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Ll0/E;->c:LB0/c;

    .line 11
    .line 12
    iget v2, v0, LB0/c;->c:I

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, Ll0/E;->a:Ll0/m1;

    .line 17
    .line 18
    iget-object v3, v2, Ll0/m1;->a:Lk0/e;

    .line 19
    .line 20
    iget-object v4, v2, Ll0/m1;->b:Lb0/b1;

    .line 21
    .line 22
    sget-object v5, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 23
    .line 24
    iget-object v6, v3, Lk0/e;->b:Lk0/a;

    .line 25
    .line 26
    invoke-virtual {v6}, Lk0/a;->a()Ll0/n;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v6}, Ll0/n;->b()V

    .line 31
    .line 32
    .line 33
    iget-object v6, v3, Lk0/e;->b:Lk0/a;

    .line 34
    .line 35
    iget-object v7, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 36
    .line 37
    iget v8, v0, LB0/c;->c:I

    .line 38
    .line 39
    move v9, v1

    .line 40
    :goto_0
    if-ge v9, v8, :cond_0

    .line 41
    .line 42
    aget-object v10, v7, v9

    .line 43
    .line 44
    check-cast v10, Loi/l;

    .line 45
    .line 46
    invoke-interface {v10, v6}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    add-int/lit8 v9, v9, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v2, v6}, Ll0/m1;->l(Lk0/a;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v3, v4, v1, v5}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, LB0/c;->o()V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget p0, p0, Ll0/E;->b:I

    .line 62
    .line 63
    if-lez p0, :cond_2

    .line 64
    .line 65
    const/4 p0, 0x1

    .line 66
    return p0

    .line 67
    :cond_2
    return v1
.end method
