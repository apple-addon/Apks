.class public final Lcom/apple/android/music/player/m0$b;
.super Lce/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/m0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/m0$b;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    invoke-direct {p0}, Lce/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTransferFailed(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTransferred(ILbe/q;)V
    .locals 1

    .line 1
    const-string v0, "sessionState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/m0$b;->a:Lcom/apple/android/music/player/m0;

    .line 10
    .line 11
    invoke-static {p0, p2}, Lcom/apple/android/music/player/m0;->i(Lcom/apple/android/music/player/m0;Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onTransferring(I)V
    .locals 0

    .line 1
    return-void
.end method
