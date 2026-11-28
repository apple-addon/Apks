.class public final Lcom/apple/android/music/room/BaseMediaApiRoomFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
            "TT;TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
            "TT;TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$b;->a:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    new-instance p2, Lcom/apple/android/music/room/a;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$b;->a:Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lcom/apple/android/music/room/a;-><init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V

    .line 30
    .line 31
    .line 32
    const p0, -0x5d84fdcf

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-static {p0, v0, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/16 p2, 0x30

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-static {v1, p0, p1, p2, v0}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 44
    .line 45
    .line 46
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
