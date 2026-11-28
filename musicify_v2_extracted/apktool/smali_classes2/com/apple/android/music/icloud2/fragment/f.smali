.class public final Lcom/apple/android/music/icloud2/fragment/f;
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
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/f;->a:Lz0/t0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object/from16 v11, p1

    .line 2
    .line 3
    check-cast v11, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x3

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;->e:I

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/f;->a:Lz0/t0;

    .line 32
    .line 33
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/String;

    .line 38
    .line 39
    const v1, -0x6ce39d7a

    .line 40
    .line 41
    .line 42
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v11, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    if-ne v2, v1, :cond_3

    .line 58
    .line 59
    :cond_2
    new-instance v2, Lb9/n;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-direct {v2, p0, v1}, Lb9/n;-><init>(Lz0/t0;I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v11, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    move-object v1, v2

    .line 69
    check-cast v1, Loi/l;

    .line 70
    .line 71
    invoke-interface {v11}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    const p0, 0x7f14016e

    .line 75
    .line 76
    .line 77
    invoke-static {v11, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    const/4 v13, 0x0

    .line 82
    const/16 v14, 0x6dc

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    const/4 v3, 0x0

    .line 86
    const/4 v4, 0x0

    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v8, 0x7

    .line 90
    const/4 v9, 0x0

    .line 91
    const/4 v10, 0x0

    .line 92
    const/high16 v12, 0x6000000

    .line 93
    .line 94
    invoke-static/range {v0 .. v14}, La9/s;->c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V

    .line 95
    .line 96
    .line 97
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
