.class public final Luc/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:La3/m;

.field public final synthetic b:Landroid/graphics/Bitmap;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Z

.field public final synthetic j:LY2/e;


# direct methods
.method public constructor <init>(La3/m;Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luc/p;->a:La3/m;

    .line 5
    .line 6
    iput-object p2, p0, Luc/p;->b:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput p3, p0, Luc/p;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Luc/p;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Luc/p;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Luc/p;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Luc/p;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-boolean p8, p0, Luc/p;->h:Z

    .line 19
    .line 20
    iput-object p9, p0, Luc/p;->j:LY2/e;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/k;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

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
    const-string v2, "$this$Column"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 24
    .line 25
    invoke-static {v1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget v2, Loc/b;->j:F

    .line 30
    .line 31
    invoke-static {v1, v2}, Lg3/t;->b(LX2/s;F)LX2/s;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, v0, Luc/p;->a:La3/m;

    .line 36
    .line 37
    invoke-static {v1, v2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v7, Luc/o;

    .line 42
    .line 43
    iget-object v10, v0, Luc/p;->d:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v15, v0, Luc/p;->j:LY2/e;

    .line 46
    .line 47
    iget-object v8, v0, Luc/p;->b:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    iget v9, v0, Luc/p;->c:I

    .line 50
    .line 51
    iget-object v11, v0, Luc/p;->e:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v12, v0, Luc/p;->f:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v13, v0, Luc/p;->g:Ljava/lang/String;

    .line 56
    .line 57
    iget-boolean v14, v0, Luc/p;->h:Z

    .line 58
    .line 59
    invoke-direct/range {v7 .. v15}, Luc/o;-><init>(Landroid/graphics/Bitmap;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLY2/e;)V

    .line 60
    .line 61
    .line 62
    const v0, -0x718ca980    # -2.999371E-30f

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-static {v0, v1, v7, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    const/16 v7, 0xc00

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v3, 0x1

    .line 74
    const/4 v4, 0x1

    .line 75
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 76
    .line 77
    .line 78
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object v0
.end method
