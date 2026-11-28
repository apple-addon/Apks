.class public final synthetic Lt7/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LU4/e;

.field public final synthetic b:Lt7/i;

.field public final synthetic c:I

.field public final synthetic d:Lz0/D1;


# direct methods
.method public synthetic constructor <init>(LU4/e;Lt7/i;ILz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt7/g;->a:LU4/e;

    .line 5
    .line 6
    iput-object p2, p0, Lt7/g;->b:Lt7/i;

    .line 7
    .line 8
    iput p3, p0, Lt7/g;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lt7/g;->d:Lz0/D1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lt7/g;->a:LU4/e;

    .line 2
    .line 3
    iget-object v0, v0, LU4/e;->d:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LT4/B;

    .line 10
    .line 11
    iget-object v1, p0, Lt7/g;->b:Lt7/i;

    .line 12
    .line 13
    const-string v2, "items"

    .line 14
    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v2, "rowKey"

    .line 19
    .line 20
    iget-object v1, v1, Lt7/i;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lbi/c$b;

    .line 26
    .line 27
    invoke-direct {v2, v0}, Lbi/c$b;-><init>(Lbi/c;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    :goto_0
    invoke-virtual {v2}, Lbi/c$b;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Lbi/c$b;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, LD7/p;

    .line 42
    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-interface {v3}, LD7/p;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v0, -0x1

    .line 60
    :goto_1
    const/4 v1, 0x0

    .line 61
    if-gez v0, :cond_2

    .line 62
    .line 63
    move-object v0, v1

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    iget v2, p0, Lt7/g;->c:I

    .line 66
    .line 67
    add-int/2addr v0, v2

    .line 68
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :goto_2
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    iget-object p0, p0, Lt7/g;->d:Lz0/D1;

    .line 79
    .line 80
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Ljava/lang/Number;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-ge v2, p0, :cond_3

    .line 91
    .line 92
    return-object v0

    .line 93
    :cond_3
    return-object v1
.end method
