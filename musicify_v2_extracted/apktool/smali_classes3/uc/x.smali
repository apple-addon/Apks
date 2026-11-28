.class public final Luc/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroid/graphics/Bitmap;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:LY2/e;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:F

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(FLandroid/graphics/Bitmap;ILjava/lang/String;ZLY2/e;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Luc/x;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Luc/x;->b:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput p3, p0, Luc/x;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Luc/x;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Luc/x;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Luc/x;->f:LY2/e;

    .line 15
    .line 16
    iput-object p7, p0, Luc/x;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput p8, p0, Luc/x;->h:F

    .line 19
    .line 20
    iput-object p9, p0, Luc/x;->j:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p10, p0, Luc/x;->k:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v5, p2

    .line 8
    .line 9
    check-cast v5, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Luc/u;

    .line 24
    .line 25
    iget-object v2, v0, Luc/x;->d:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, v0, Luc/x;->b:Landroid/graphics/Bitmap;

    .line 28
    .line 29
    iget v4, v0, Luc/x;->c:I

    .line 30
    .line 31
    iget v8, v0, Luc/x;->a:F

    .line 32
    .line 33
    invoke-direct {v1, v3, v4, v8, v2}, Luc/u;-><init>(Landroid/graphics/Bitmap;IFLjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const v2, 0x27755809

    .line 37
    .line 38
    .line 39
    const/4 v9, 0x1

    .line 40
    invoke-static {v2, v9, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const/16 v6, 0x180

    .line 45
    .line 46
    const/4 v7, 0x3

    .line 47
    const/4 v2, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 50
    .line 51
    .line 52
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 53
    .line 54
    invoke-static {v1, v8}, Lg3/B;->d(LX2/s;F)LX2/s;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    sget v11, Loc/b;->j:F

    .line 59
    .line 60
    const/4 v12, 0x0

    .line 61
    const/16 v15, 0xe

    .line 62
    .line 63
    const/4 v13, 0x0

    .line 64
    const/4 v14, 0x0

    .line 65
    invoke-static/range {v10 .. v15}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    new-instance v10, Luc/w;

    .line 70
    .line 71
    iget-object v12, v0, Luc/x;->f:LY2/e;

    .line 72
    .line 73
    iget-object v15, v0, Luc/x;->j:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v1, v0, Luc/x;->k:Ljava/lang/String;

    .line 76
    .line 77
    iget-boolean v11, v0, Luc/x;->e:Z

    .line 78
    .line 79
    iget-object v13, v0, Luc/x;->g:Ljava/lang/String;

    .line 80
    .line 81
    iget v14, v0, Luc/x;->h:F

    .line 82
    .line 83
    move-object/from16 v16, v1

    .line 84
    .line 85
    invoke-direct/range {v10 .. v16}, Luc/w;-><init>(ZLY2/e;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const v0, 0x11ae50f1

    .line 89
    .line 90
    .line 91
    invoke-static {v0, v9, v10, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/16 v7, 0xc00

    .line 96
    .line 97
    const/4 v8, 0x4

    .line 98
    const/4 v3, 0x2

    .line 99
    const/4 v4, 0x0

    .line 100
    move-object v6, v5

    .line 101
    move-object v5, v0

    .line 102
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 103
    .line 104
    .line 105
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object v0
.end method
