.class public final synthetic Lpc/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:F

.field public final synthetic c:I

.field public final synthetic d:LH0/h;

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;FILH0/h;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/Q;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput p2, p0, Lpc/Q;->b:F

    .line 7
    .line 8
    iput p3, p0, Lpc/Q;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lpc/Q;->d:LH0/h;

    .line 11
    .line 12
    iput p5, p0, Lpc/Q;->e:F

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lb3/u;

    .line 2
    .line 3
    const-string v0, "$this$LazyColumn"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lpc/Q;->a:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    new-instance v8, LAj/B;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-direct {v8, v2, v1}, LAj/B;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lpc/V;

    .line 21
    .line 22
    iget-object v6, p0, Lpc/Q;->d:LH0/h;

    .line 23
    .line 24
    iget v7, p0, Lpc/Q;->e:F

    .line 25
    .line 26
    iget v3, p0, Lpc/Q;->b:F

    .line 27
    .line 28
    iget v5, p0, Lpc/Q;->c:I

    .line 29
    .line 30
    move-object v4, v2

    .line 31
    invoke-direct/range {v1 .. v7}, Lpc/V;-><init>(Ljava/util/ArrayList;FLjava/util/ArrayList;ILH0/h;F)V

    .line 32
    .line 33
    .line 34
    new-instance p0, LH0/h;

    .line 35
    .line 36
    const v2, -0x65cfa8a8

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    invoke-direct {p0, v2, v1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0, v8, p0}, Lb3/u;->a(ILoi/l;LH0/h;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lpc/b;->a:LH0/h;

    .line 47
    .line 48
    const-wide/high16 v0, -0x8000000000000000L

    .line 49
    .line 50
    invoke-interface {p1, v0, v1, p0}, Lb3/u;->b(JLH0/h;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
