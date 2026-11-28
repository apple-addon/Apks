.class public final Lcom/apple/android/music/player2/Y$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/Y;->a(Loi/a;Loi/a;Lz0/n;I)V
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
.field public final synthetic a:F

.field public final synthetic b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public constructor <init>(FLcom/apple/android/music/player2/FullScreenVideoViewModel;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player2/Y$c;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/Y$c;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/player2/Y$c;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lcom/apple/android/music/player2/Y$c;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Lz0/n;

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
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 17
    .line 18
    const/high16 p2, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {p1, p2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget v1, p0, Lcom/apple/android/music/player2/Y$c;->a:F

    .line 25
    .line 26
    const/16 v5, 0xa

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move v3, v1

    .line 31
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object p1, p0, Lcom/apple/android/music/player2/Y$c;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getMediaTitle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-wide v4, p0, Lcom/apple/android/music/player2/Y$c;->d:J

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    iget-wide v2, p0, Lcom/apple/android/music/player2/Y$c;->c:J

    .line 45
    .line 46
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/player2/t0;->a(LO0/i;Ljava/lang/String;JJLz0/n;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
