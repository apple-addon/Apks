.class public final Lqc/m;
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
.field public final synthetic a:F

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lmc/O$c;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lqc/m;->a:F

    .line 5
    .line 6
    iput-boolean p6, p0, Lqc/m;->b:Z

    .line 7
    .line 8
    iput-object p2, p0, Lqc/m;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, Lqc/m;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p4, p0, Lqc/m;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p7, p0, Lqc/m;->f:Z

    .line 15
    .line 16
    iput-boolean p8, p0, Lqc/m;->g:Z

    .line 17
    .line 18
    iput-object p5, p0, Lqc/m;->h:Lmc/O$c;

    .line 19
    .line 20
    iput-boolean p9, p0, Lqc/m;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lqc/m;->k:Z

    .line 23
    .line 24
    iput-boolean p11, p0, Lqc/m;->l:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    check-cast v3, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 32
    .line 33
    invoke-static {v1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget v2, v0, Lqc/m;->a:F

    .line 38
    .line 39
    invoke-static {v1, v2}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget v2, Lqc/s;->a:F

    .line 44
    .line 45
    invoke-static {v1, v2}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v4, Lqc/l;

    .line 50
    .line 51
    iget-object v6, v0, Lqc/m;->c:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v7, v0, Lqc/m;->d:Ljava/lang/String;

    .line 54
    .line 55
    iget-boolean v14, v0, Lqc/m;->k:Z

    .line 56
    .line 57
    iget-boolean v15, v0, Lqc/m;->l:Z

    .line 58
    .line 59
    iget v5, v0, Lqc/m;->a:F

    .line 60
    .line 61
    iget-boolean v10, v0, Lqc/m;->b:Z

    .line 62
    .line 63
    iget-object v8, v0, Lqc/m;->e:Ljava/lang/String;

    .line 64
    .line 65
    iget-boolean v11, v0, Lqc/m;->f:Z

    .line 66
    .line 67
    iget-boolean v12, v0, Lqc/m;->g:Z

    .line 68
    .line 69
    iget-object v9, v0, Lqc/m;->h:Lmc/O$c;

    .line 70
    .line 71
    iget-boolean v13, v0, Lqc/m;->j:Z

    .line 72
    .line 73
    invoke-direct/range {v4 .. v15}, Lqc/l;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V

    .line 74
    .line 75
    .line 76
    const v0, -0x747ec818

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    invoke-static {v0, v2, v4, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    move-object v0, v1

    .line 85
    const/4 v1, 0x0

    .line 86
    const/16 v4, 0x180

    .line 87
    .line 88
    const/4 v5, 0x2

    .line 89
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object v0
.end method
