.class public final LVb/X$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVb/X;->c(Ljava/lang/String;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/D1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "LO1/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/X$c;->a:Lz0/D1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LH/m;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Lz0/n;

    .line 12
    .line 13
    move-object/from16 v3, p4

    .line 14
    .line 15
    check-cast v3, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const-string v4, "$this$AnimatedContent"

    .line 22
    .line 23
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "monthState"

    .line 27
    .line 28
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 32
    .line 33
    move-object/from16 v4, p0

    .line 34
    .line 35
    iget-object v4, v4, LVb/X$c;->a:Lz0/D1;

    .line 36
    .line 37
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LO1/f;

    .line 42
    .line 43
    iget v4, v4, LO1/f;->a:F

    .line 44
    .line 45
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    .line 46
    .line 47
    invoke-static {v0, v4, v4, v5}, LF2/a;->b(LO0/i;FFLV0/a0$a;)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 52
    .line 53
    invoke-interface {v2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Lbc/a;

    .line 58
    .line 59
    iget-wide v4, v4, Lbc/a;->A:J

    .line 60
    .line 61
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 62
    .line 63
    invoke-interface {v2, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    check-cast v6, Lbc/g;

    .line 68
    .line 69
    iget-object v6, v6, Lbc/g;->b:Lg8/a;

    .line 70
    .line 71
    invoke-virtual {v6, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 72
    .line 73
    .line 74
    move-result-object v21

    .line 75
    shr-int/lit8 v3, v3, 0x3

    .line 76
    .line 77
    and-int/lit8 v23, v3, 0xe

    .line 78
    .line 79
    const/16 v24, 0x0

    .line 80
    .line 81
    const v25, 0x1fff8

    .line 82
    .line 83
    .line 84
    move-wide v3, v4

    .line 85
    const-wide/16 v5, 0x0

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v8, 0x0

    .line 89
    const/4 v9, 0x0

    .line 90
    const-wide/16 v10, 0x0

    .line 91
    .line 92
    const/4 v12, 0x0

    .line 93
    const/4 v13, 0x0

    .line 94
    const-wide/16 v14, 0x0

    .line 95
    .line 96
    const/16 v16, 0x0

    .line 97
    .line 98
    const/16 v17, 0x0

    .line 99
    .line 100
    const/16 v18, 0x0

    .line 101
    .line 102
    const/16 v19, 0x0

    .line 103
    .line 104
    const/16 v20, 0x0

    .line 105
    .line 106
    move-object/from16 v22, v2

    .line 107
    .line 108
    move-object v2, v0

    .line 109
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 110
    .line 111
    .line 112
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object v0
.end method
