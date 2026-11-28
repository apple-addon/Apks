.class public final synthetic Lpc/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Loi/q;

.field public final synthetic c:LO1/f;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Loi/q;LO1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/Y;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/Y;->b:Loi/q;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/Y;->c:LO1/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    iget-object v0, p0, Lpc/Y;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Lcom/apple/android/music/utils/Q0;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/utils/Q0;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    new-instance v3, Lpc/a0;

    .line 21
    .line 22
    iget-object v4, p0, Lpc/Y;->b:Loi/q;

    .line 23
    .line 24
    iget-object p0, p0, Lpc/Y;->c:LO1/f;

    .line 25
    .line 26
    invoke-direct {v3, v0, v4, p0, v0}, Lpc/a0;-><init>(Ljava/util/List;Loi/q;LO1/f;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    new-instance p0, LH0/h;

    .line 30
    .line 31
    const v0, -0x65cfa8a8

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    invoke-direct {p0, v0, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v1, v2, p0}, Lb3/u;->a(ILoi/l;LH0/h;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lpc/c;->a:LH0/h;

    .line 42
    .line 43
    const-wide/high16 v0, -0x8000000000000000L

    .line 44
    .line 45
    invoke-interface {p1, v0, v1, p0}, Lb3/u;->b(JLH0/h;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method
