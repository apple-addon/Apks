.class public final LTa/j0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTa/j0;->a(FLoi/a;Loi/a;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Loi/a;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTa/j0$a;->a:Loi/a;

    .line 5
    .line 6
    iput-boolean p2, p0, LTa/j0$a;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$AnimatedVisibility"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LTa/j0$a;->a:Loi/a;

    .line 17
    .line 18
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 p1, 0x0

    .line 23
    const/4 p2, 0x6

    .line 24
    const/16 p3, 0x7d0

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p3, p1, v1, p2}, LI/m;->f(IILI/B;I)LI/R0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance p1, LTa/i0;

    .line 32
    .line 33
    iget-boolean p0, p0, LTa/j0$a;->b:Z

    .line 34
    .line 35
    invoke-direct {p1, p0}, LTa/i0;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    const p0, -0x7377658f

    .line 39
    .line 40
    .line 41
    const/4 p2, 0x1

    .line 42
    invoke-static {p0, p2, p1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const/16 v6, 0x6180

    .line 47
    .line 48
    const/16 v7, 0xa

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    invoke-static/range {v0 .. v7}, LH/l0;->b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
