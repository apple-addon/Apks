.class public final Ly7/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LD7/n;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LD7/u;

.field public final synthetic d:Ly7/Q;

.field public final synthetic e:Ly7/P;

.field public final synthetic f:LD7/h;

.field public final synthetic g:LSb/z5;

.field public final synthetic h:LSb/B5;

.field public final synthetic j:LSb/A5;

.field public final synthetic k:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD7/n;LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD7/n;",
            "LO0/i;",
            "LD7/u;",
            "Ly7/Q;",
            "Ly7/P;",
            "LD7/h;",
            "LSb/z5;",
            "LSb/B5;",
            "LSb/A5;",
            "Loi/l<",
            "-",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/j;->a:LD7/n;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/j;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/j;->c:LD7/u;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/j;->d:Ly7/Q;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/j;->e:Ly7/P;

    .line 13
    .line 14
    iput-object p6, p0, Ly7/j;->f:LD7/h;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/j;->g:LSb/z5;

    .line 17
    .line 18
    iput-object p8, p0, Ly7/j;->h:LSb/B5;

    .line 19
    .line 20
    iput-object p9, p0, Ly7/j;->j:LSb/A5;

    .line 21
    .line 22
    iput-object p10, p0, Ly7/j;->k:Loi/l;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Ly7/j;->a:LD7/n;

    .line 27
    .line 28
    iget-object v3, p0, Ly7/j;->e:Ly7/P;

    .line 29
    .line 30
    iget-object v2, p0, Ly7/j;->d:Ly7/Q;

    .line 31
    .line 32
    iget-boolean p1, p1, LD7/n;->j:Z

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const p1, 0x43678be4

    .line 37
    .line 38
    .line 39
    invoke-interface {v9, p1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    iget-object v6, p0, Ly7/j;->h:LSb/B5;

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    iget-object v0, p0, Ly7/j;->b:LO0/i;

    .line 46
    .line 47
    iget-object v1, p0, Ly7/j;->c:LD7/u;

    .line 48
    .line 49
    iget-object v4, p0, Ly7/j;->f:LD7/h;

    .line 50
    .line 51
    iget-object v5, p0, Ly7/j;->g:LSb/z5;

    .line 52
    .line 53
    iget-object v7, p0, Ly7/j;->j:LSb/A5;

    .line 54
    .line 55
    iget-object v8, p0, Ly7/j;->k:Loi/l;

    .line 56
    .line 57
    invoke-static/range {v0 .. v10}, Ly7/h;->b(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;Lz0/n;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v9}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const p1, 0x436d720d

    .line 65
    .line 66
    .line 67
    invoke-interface {v9, p1}, Lz0/n;->P(I)V

    .line 68
    .line 69
    .line 70
    iget-object v6, p0, Ly7/j;->h:LSb/B5;

    .line 71
    .line 72
    const/4 v10, 0x0

    .line 73
    iget-object v0, p0, Ly7/j;->b:LO0/i;

    .line 74
    .line 75
    iget-object v1, p0, Ly7/j;->c:LD7/u;

    .line 76
    .line 77
    iget-object v4, p0, Ly7/j;->f:LD7/h;

    .line 78
    .line 79
    iget-object v5, p0, Ly7/j;->g:LSb/z5;

    .line 80
    .line 81
    iget-object v7, p0, Ly7/j;->j:LSb/A5;

    .line 82
    .line 83
    iget-object v8, p0, Ly7/j;->k:Loi/l;

    .line 84
    .line 85
    invoke-static/range {v0 .. v10}, Ly7/E;->b(LO0/i;LD7/u;Ly7/Q;Ly7/P;LD7/h;LSb/z5;LSb/B5;LSb/A5;Loi/l;Lz0/n;I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v9}, Lz0/n;->J()V

    .line 89
    .line 90
    .line 91
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0
.end method
