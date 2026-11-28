.class public final Ly7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly7/e$a;
    }
.end annotation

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
.field public final synthetic a:Ly7/a;

.field public final synthetic b:LD7/h;

.field public final synthetic c:LD7/n;

.field public final synthetic d:LD7/u;

.field public final synthetic e:LSb/z5;

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(Ly7/a;LD7/h;LD7/n;LD7/u;LSb/z5;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/e;->a:Ly7/a;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/e;->b:LD7/h;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/e;->c:LD7/n;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/e;->d:LD7/u;

    .line 11
    .line 12
    iput-object p5, p0, Ly7/e;->e:LSb/z5;

    .line 13
    .line 14
    iput-boolean p6, p0, Ly7/e;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Ly7/e;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, Ly7/e$a;->a:[I

    .line 27
    .line 28
    iget-object p2, p0, Ly7/e;->a:Ly7/a;

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    aget p1, p1, p2

    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    iget-object v1, p0, Ly7/e;->c:LD7/n;

    .line 38
    .line 39
    if-ne p1, p2, :cond_2

    .line 40
    .line 41
    const p1, -0x5b8d2e62

    .line 42
    .line 43
    .line 44
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Ly7/e;->b:LD7/h;

    .line 48
    .line 49
    iget-object p0, p0, LD7/h;->d:LD7/t;

    .line 50
    .line 51
    instance-of p0, p0, LD7/t$a;

    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    iget p1, v1, LD7/n;->e:I

    .line 55
    .line 56
    invoke-static {p1, v6, p0}, Ly7/E;->a(ILz0/n;I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v6}, Lz0/n;->J()V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const p1, -0x5b894d89

    .line 64
    .line 65
    .line 66
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 67
    .line 68
    .line 69
    iget-boolean v4, p0, Ly7/e;->f:Z

    .line 70
    .line 71
    iget-boolean v5, p0, Ly7/e;->g:Z

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    iget-object v2, p0, Ly7/e;->d:LD7/u;

    .line 75
    .line 76
    iget-object v3, p0, Ly7/e;->e:LSb/z5;

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    invoke-static/range {v0 .. v7}, Ly7/h;->a(LO0/i$a;LD7/n;LD7/u;LSb/z5;ZZLz0/n;I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v6}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
