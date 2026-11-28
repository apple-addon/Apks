.class public final synthetic Lv7/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:LO1/a;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lm1/y0;LO1/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/h;->a:Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/h;->b:LO1/a;

    .line 7
    .line 8
    iput p3, p0, Lv7/h;->c:I

    .line 9
    .line 10
    iput p4, p0, Lv7/h;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    const-string v0, "$this$layout"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lv7/h;->b:LO1/a;

    .line 9
    .line 10
    iget-wide v1, v0, LO1/a;->a:J

    .line 11
    .line 12
    invoke-static {v1, v2}, LO1/a;->h(J)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lv7/h;->c:I

    .line 17
    .line 18
    sub-int/2addr v1, v2

    .line 19
    div-int/lit8 v1, v1, 0x2

    .line 20
    .line 21
    iget-wide v2, v0, LO1/a;->a:J

    .line 22
    .line 23
    invoke-static {v2, v3}, LO1/a;->g(J)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget v2, p0, Lv7/h;->d:I

    .line 28
    .line 29
    sub-int/2addr v0, v2

    .line 30
    div-int/lit8 v0, v0, 0x2

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    iget-object p0, p0, Lv7/h;->a:Lm1/y0;

    .line 34
    .line 35
    invoke-virtual {p1, p0, v1, v0, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
