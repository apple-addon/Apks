.class public final Lcb/d1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/d1;->c(Ljava/util/List;Ljava/util/Set;Ljava/lang/String;ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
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
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/d1$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v0}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lbc/g;

    .line 36
    .line 37
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 40
    .line 41
    .line 42
    move-result-object v20

    .line 43
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 44
    .line 45
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lbc/a;

    .line 50
    .line 51
    iget-wide v3, v1, Lbc/a;->J:J

    .line 52
    .line 53
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 54
    .line 55
    sget v5, Lcb/C;->b:F

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-static {v1, v5, v6, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/16 v23, 0x6000

    .line 63
    .line 64
    const v24, 0x1bff8

    .line 65
    .line 66
    .line 67
    move-object/from16 v2, p0

    .line 68
    .line 69
    iget-object v2, v2, Lcb/d1$a;->a:Ljava/lang/String;

    .line 70
    .line 71
    move-object/from16 v21, v0

    .line 72
    .line 73
    move-object v0, v2

    .line 74
    move-wide v2, v3

    .line 75
    const-wide/16 v4, 0x0

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v7, 0x0

    .line 79
    const/4 v8, 0x0

    .line 80
    const-wide/16 v9, 0x0

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v12, 0x0

    .line 84
    const-wide/16 v13, 0x0

    .line 85
    .line 86
    const/4 v15, 0x0

    .line 87
    const/16 v16, 0x0

    .line 88
    .line 89
    const/16 v17, 0x1

    .line 90
    .line 91
    const/16 v18, 0x0

    .line 92
    .line 93
    const/16 v19, 0x0

    .line 94
    .line 95
    const/16 v22, 0x30

    .line 96
    .line 97
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 98
    .line 99
    .line 100
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object v0
.end method
