.class public final LSb/U$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/U;->a(LO0/i;Ljava/time/LocalDateTime;LSb/V$a;ZLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:LSb/V$a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LV0/e0;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(LO0/i;LSb/V$a;Ljava/lang/String;LV0/e0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/U$a;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/U$a;->b:LSb/V$a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/U$a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/U$a;->d:LV0/e0;

    .line 11
    .line 12
    iput-object p5, p0, LSb/U$a;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    const/4 p2, 0x3

    .line 11
    and-int/2addr p1, p2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, LSb/U$a;->b:LSb/V$a;

    .line 27
    .line 28
    iget v0, p1, LSb/V$a;->a:F

    .line 29
    .line 30
    iget-object v1, p0, LSb/U$a;->a:LO0/i;

    .line 31
    .line 32
    invoke-static {v1, v0, v0}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, v1, p2}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iget v0, p1, LSb/V$a;->d:F

    .line 42
    .line 43
    invoke-static {v0}, La0/h;->a(F)La0/g;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    const v0, 0x7f070087

    .line 48
    .line 49
    .line 50
    invoke-static {v4, v0}, LE1/M;->f(Lz0/n;I)F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 55
    .line 56
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lbc/a;

    .line 61
    .line 62
    iget-wide v2, v2, Lbc/a;->b0:J

    .line 63
    .line 64
    invoke-static {v2, v3, v0}, LBd/c;->b(JF)LK/M;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-interface {v4, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lbc/a;

    .line 73
    .line 74
    iget-wide v0, v0, Lbc/a;->q:J

    .line 75
    .line 76
    const/4 v5, 0x0

    .line 77
    const/16 v6, 0xe

    .line 78
    .line 79
    const-wide/16 v2, 0x0

    .line 80
    .line 81
    invoke-static/range {v0 .. v6}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    new-instance v0, LSb/T;

    .line 86
    .line 87
    iget-object v1, p0, LSb/U$a;->d:LV0/e0;

    .line 88
    .line 89
    iget-object v3, p0, LSb/U$a;->c:Ljava/lang/String;

    .line 90
    .line 91
    iget-object p0, p0, LSb/U$a;->e:Ljava/lang/String;

    .line 92
    .line 93
    invoke-direct {v0, p1, v3, v1, p0}, LSb/T;-><init>(LSb/V$a;Ljava/lang/String;LV0/e0;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const p0, 0x1ad44daa

    .line 97
    .line 98
    .line 99
    const/4 p1, 0x1

    .line 100
    invoke-static {p0, p1, v0, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const/4 v3, 0x0

    .line 105
    move-object v1, v7

    .line 106
    const/high16 v7, 0x30000

    .line 107
    .line 108
    move-object v6, v4

    .line 109
    move-object v4, v8

    .line 110
    const/16 v8, 0x8

    .line 111
    .line 112
    move-object v0, p2

    .line 113
    invoke-static/range {v0 .. v8}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 114
    .line 115
    .line 116
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
