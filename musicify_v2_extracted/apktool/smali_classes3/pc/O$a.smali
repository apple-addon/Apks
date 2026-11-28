.class public final Lpc/O$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lpc/O;->a(Lmc/a;FZLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Landroid/content/Intent;

.field public final synthetic b:Lmc/a;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Lz0/t0;

.field public final synthetic j:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Intent;Lmc/a;FFLjava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/t0;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/O$a;->a:Landroid/content/Intent;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/O$a;->b:Lmc/a;

    .line 7
    .line 8
    iput p3, p0, Lpc/O$a;->c:F

    .line 9
    .line 10
    iput p4, p0, Lpc/O$a;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Lpc/O$a;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lpc/O$a;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lpc/O$a;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lpc/O$a;->h:Lz0/t0;

    .line 19
    .line 20
    iput-object p9, p0, Lpc/O$a;->j:Landroid/content/Context;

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
    check-cast v1, Lg3/z;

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
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 24
    .line 25
    invoke-static {v1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget v2, Loc/b;->k:F

    .line 34
    .line 35
    invoke-static {v1, v2}, LZ2/H;->a(LX2/s;F)LX2/s;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v2, v0, Lpc/O$a;->a:Landroid/content/Intent;

    .line 40
    .line 41
    invoke-static {v2}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v1, v2}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    sget v8, Loc/b;->n:F

    .line 50
    .line 51
    const/4 v9, 0x0

    .line 52
    const/16 v12, 0xe

    .line 53
    .line 54
    const/4 v10, 0x0

    .line 55
    const/4 v11, 0x0

    .line 56
    invoke-static/range {v7 .. v12}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    new-instance v7, Lpc/N;

    .line 61
    .line 62
    iget-object v14, v0, Lpc/O$a;->h:Lz0/t0;

    .line 63
    .line 64
    iget-object v15, v0, Lpc/O$a;->j:Landroid/content/Context;

    .line 65
    .line 66
    iget-object v8, v0, Lpc/O$a;->b:Lmc/a;

    .line 67
    .line 68
    iget v9, v0, Lpc/O$a;->c:F

    .line 69
    .line 70
    iget v10, v0, Lpc/O$a;->d:F

    .line 71
    .line 72
    iget-object v11, v0, Lpc/O$a;->e:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v12, v0, Lpc/O$a;->f:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v13, v0, Lpc/O$a;->g:Lz0/t0;

    .line 77
    .line 78
    invoke-direct/range {v7 .. v15}, Lpc/N;-><init>(Lmc/a;FFLjava/lang/String;Ljava/lang/String;Lz0/t0;Lz0/t0;Landroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    const v0, 0x3f387f7f

    .line 82
    .line 83
    .line 84
    const/4 v1, 0x1

    .line 85
    invoke-static {v0, v1, v7, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    const/16 v7, 0xc00

    .line 90
    .line 91
    const/4 v8, 0x2

    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v4, 0x1

    .line 94
    invoke-static/range {v2 .. v8}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 95
    .line 96
    .line 97
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object v0
.end method
