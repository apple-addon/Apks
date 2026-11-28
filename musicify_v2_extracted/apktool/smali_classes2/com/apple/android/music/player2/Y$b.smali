.class public final Lcom/apple/android/music/player2/Y$b;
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


# direct methods
.method public constructor <init>(FLcom/apple/android/music/player2/FullScreenVideoViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player2/Y$b;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/Y$b;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const-string p3, "$this$AnimatedVisibility"

    .line 11
    .line 12
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 16
    .line 17
    const/high16 p3, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-static {p1, p3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v1, p0, Lcom/apple/android/music/player2/Y$b;->a:F

    .line 24
    .line 25
    const/16 v5, 0xa

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    move v3, v1

    .line 30
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player2/Y$b;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getMediaSubtitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/4 p3, 0x0

    .line 41
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/player2/k0;->a(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
