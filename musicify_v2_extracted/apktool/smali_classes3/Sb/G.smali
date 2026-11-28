.class public final synthetic LSb/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Lz0/r0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LSb/G;->a:I

    .line 5
    .line 6
    iput-object p1, p0, LSb/G;->b:Lz0/r0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lm1/A;

    .line 2
    .line 3
    const-string v0, "coordinates"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lm1/A;->a()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide v2, 0xffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    and-long/2addr v0, v2

    .line 18
    long-to-int p1, v0

    .line 19
    iget v0, p0, LSb/G;->a:I

    .line 20
    .line 21
    div-int/2addr p1, v0

    .line 22
    const/4 v0, 0x1

    .line 23
    if-ge p1, v0, :cond_0

    .line 24
    .line 25
    move p1, v0

    .line 26
    :cond_0
    iget-object p0, p0, LSb/G;->b:Lz0/r0;

    .line 27
    .line 28
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
