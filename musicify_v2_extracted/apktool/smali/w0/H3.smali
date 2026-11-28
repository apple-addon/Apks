.class public final synthetic Lw0/H3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:Lm1/y0;

.field public final synthetic c:Lm1/y0;

.field public final synthetic d:I

.field public final synthetic e:LS/t1;

.field public final synthetic f:Lm1/N0;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:Lm1/y0;

.field public final synthetic k:Lw0/D1;

.field public final synthetic l:Lm1/y0;

.field public final synthetic x:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lm1/y0;Lm1/y0;Lm1/y0;ILS/t1;Lm1/N0;IILm1/y0;Lw0/D1;Lm1/y0;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/H3;->a:Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/H3;->b:Lm1/y0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/H3;->c:Lm1/y0;

    .line 9
    .line 10
    iput p4, p0, Lw0/H3;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lw0/H3;->e:LS/t1;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/H3;->f:Lm1/N0;

    .line 15
    .line 16
    iput p7, p0, Lw0/H3;->g:I

    .line 17
    .line 18
    iput p8, p0, Lw0/H3;->h:I

    .line 19
    .line 20
    iput-object p9, p0, Lw0/H3;->j:Lm1/y0;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/H3;->k:Lw0/D1;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/H3;->l:Lm1/y0;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/H3;->x:Ljava/lang/Integer;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lw0/H3;->a:Lm1/y0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, v0, v1, v1}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lw0/H3;->b:Lm1/y0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p1, v0, v1, v1, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lw0/H3;->c:Lm1/y0;

    .line 16
    .line 17
    iget v3, v0, Lm1/y0;->a:I

    .line 18
    .line 19
    iget v4, p0, Lw0/H3;->d:I

    .line 20
    .line 21
    sub-int/2addr v4, v3

    .line 22
    iget-object v3, p0, Lw0/H3;->f:Lm1/N0;

    .line 23
    .line 24
    invoke-interface {v3}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    iget-object v6, p0, Lw0/H3;->e:LS/t1;

    .line 29
    .line 30
    invoke-interface {v6, v3, v5}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    add-int/2addr v5, v4

    .line 35
    invoke-interface {v3}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-interface {v6, v3, v4}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    sub-int/2addr v5, v3

    .line 44
    div-int/lit8 v5, v5, 0x2

    .line 45
    .line 46
    iget v3, p0, Lw0/H3;->h:I

    .line 47
    .line 48
    iget v4, p0, Lw0/H3;->g:I

    .line 49
    .line 50
    sub-int v3, v4, v3

    .line 51
    .line 52
    invoke-virtual {p1, v0, v5, v3, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lw0/H3;->j:Lm1/y0;

    .line 56
    .line 57
    iget v3, v0, Lm1/y0;->b:I

    .line 58
    .line 59
    sub-int v3, v4, v3

    .line 60
    .line 61
    invoke-virtual {p1, v0, v1, v3, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lw0/H3;->k:Lw0/D1;

    .line 65
    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    iget-object v1, p0, Lw0/H3;->x:Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    sub-int/2addr v4, v1

    .line 78
    iget-object p0, p0, Lw0/H3;->l:Lm1/y0;

    .line 79
    .line 80
    iget v0, v0, Lw0/D1;->a:I

    .line 81
    .line 82
    invoke-virtual {p1, p0, v0, v4, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 83
    .line 84
    .line 85
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
