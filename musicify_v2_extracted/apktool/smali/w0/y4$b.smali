.class public final Lw0/y4$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/y4;->b(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LX0/e;",
        "LU0/c;",
        "LV0/y;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lw0/y4$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/y4$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/y4$b;->a:Lw0/y4$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    check-cast p2, LU0/c;

    .line 5
    .line 6
    iget-wide v4, p2, LU0/c;->a:J

    .line 7
    .line 8
    check-cast p3, LV0/y;

    .line 9
    .line 10
    iget-wide v1, p3, LV0/y;->a:J

    .line 11
    .line 12
    sget-object p0, Lw0/y4;->a:Lw0/y4;

    .line 13
    .line 14
    sget p0, Lw0/y4;->c:F

    .line 15
    .line 16
    invoke-interface {v0, p0}, LO1/c;->A1(F)F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/high16 p1, 0x40000000    # 2.0f

    .line 21
    .line 22
    div-float v3, p0, p1

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/16 v9, 0x78

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    invoke-static/range {v0 .. v9}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
