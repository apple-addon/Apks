.class public final LUb/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Lz1/c;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO0/i;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lb0/L0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/k;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, LUb/k;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LUb/k;->c:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LH/m;

    .line 2
    .line 3
    move-object v1, p2

    .line 4
    check-cast v1, Lz1/c;

    .line 5
    .line 6
    move-object v9, p3

    .line 7
    check-cast v9, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v0, p4

    .line 10
    .line 11
    check-cast v0, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v2, "$this$AnimatedContent"

    .line 18
    .line 19
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "word"

    .line 23
    .line 24
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    and-int/lit8 v10, v0, 0x70

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/16 v11, 0x78

    .line 31
    .line 32
    iget-object v0, p0, LUb/k;->a:LO0/i;

    .line 33
    .line 34
    iget v2, p0, LUb/k;->b:I

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    const-wide/16 v4, 0x0

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    iget-object v8, p0, LUb/k;->c:Ljava/util/Map;

    .line 41
    .line 42
    invoke-static/range {v0 .. v11}, LUb/p;->e(LO0/i;Lz1/c;ILz1/X;JIILjava/util/Map;Lz0/n;II)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
