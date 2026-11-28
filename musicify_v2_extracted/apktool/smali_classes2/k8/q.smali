.class public final synthetic Lk8/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

.field public final synthetic b:F

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;FJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/q;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 5
    .line 6
    iput p2, p0, Lk8/q;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lk8/q;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    const-string v0, "$this$DisposableEffect"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget p1, Lm7/f;->k:I

    .line 9
    .line 10
    sget-wide v0, LV0/y;->b:J

    .line 11
    .line 12
    iget p1, p0, Lk8/q;->b:F

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, LV0/y;->b(JF)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iget-wide v2, p0, Lk8/q;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF3/m;->A(JJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    sget-object p1, Lm7/c;->g:Lm7/c$a;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    invoke-static {v4, p1}, Lm7/c$a;->b(ILcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    new-instance v2, Lm7/f;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    move v5, v4

    .line 42
    move v6, v4

    .line 43
    invoke-direct/range {v2 .. v7}, Lm7/f;-><init>(ZIIII)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lk8/q;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate(Lm7/c;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, Lk8/t$a;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    return-object p0
.end method
