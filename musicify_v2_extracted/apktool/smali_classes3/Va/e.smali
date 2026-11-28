.class public final synthetic LVa/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/Z;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(LV0/Z;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVa/e;->a:LV0/Z;

    .line 5
    .line 6
    iput p2, p0, LVa/e;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/c;

    .line 3
    .line 4
    const-string p1, "$this$onDrawWithContent"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0}, LX0/e;->t()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    iget-object v1, p0, LVa/e;->a:LV0/Z;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    const/16 v6, 0xe

    .line 17
    .line 18
    iget v2, p0, LVa/e;->b:F

    .line 19
    .line 20
    const/16 v7, 0x38

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
