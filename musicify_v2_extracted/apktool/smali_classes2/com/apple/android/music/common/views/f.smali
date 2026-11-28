.class public final Lcom/apple/android/music/common/views/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/h;

.field public final synthetic b:Lcom/apple/android/music/common/views/g;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/h;Lcom/apple/android/music/common/views/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/f;->a:Lcom/apple/android/music/common/views/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/f;->b:Lcom/apple/android/music/common/views/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/views/f;->a:Lcom/apple/android/music/common/views/h;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/views/f;->b:Lcom/apple/android/music/common/views/g;

    .line 9
    .line 10
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method
