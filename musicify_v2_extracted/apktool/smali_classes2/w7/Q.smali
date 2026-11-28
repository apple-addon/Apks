.class public final synthetic Lw7/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lz0/D1;


# direct methods
.method public synthetic constructor <init>(ZLz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw7/Q;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw7/Q;->b:Lz0/D1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LS0/f;

    .line 2
    .line 3
    const-string v0, "$this$drawWithCache"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lw7/O;

    .line 9
    .line 10
    iget-boolean v1, p0, Lw7/Q;->a:Z

    .line 11
    .line 12
    iget-object p0, p0, Lw7/Q;->b:Lz0/D1;

    .line 13
    .line 14
    invoke-direct {v0, v1, p0}, Lw7/O;-><init>(ZLz0/D1;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LS0/f;->b(Loi/l;)Llh/f;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
