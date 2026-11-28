.class public final Lxa/b$c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxa/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1$1"
    f = "PathRoomPositionalDataSource.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lxa/b;

.field public final synthetic b:Landroidx/paging/e0$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:Landroidx/paging/e0$d;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lxa/b;Landroidx/paging/e0$c;ILandroidx/paging/e0$d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxa/b;",
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;I",
            "Landroidx/paging/e0$d;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lxa/b$c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxa/b$c$a;->a:Lxa/b;

    .line 2
    .line 3
    iput-object p2, p0, Lxa/b$c$a;->b:Landroidx/paging/e0$c;

    .line 4
    .line 5
    iput p3, p0, Lxa/b$c$a;->c:I

    .line 6
    .line 7
    iput-object p4, p0, Lxa/b$c$a;->d:Landroidx/paging/e0$d;

    .line 8
    .line 9
    iput-object p5, p0, Lxa/b$c$a;->e:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/b$c$a;

    .line 2
    .line 3
    iget-object v4, p0, Lxa/b$c$a;->d:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iget-object v5, p0, Lxa/b$c$a;->e:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lxa/b$c$a;->a:Lxa/b;

    .line 8
    .line 9
    iget-object v2, p0, Lxa/b$c$a;->b:Landroidx/paging/e0$c;

    .line 10
    .line 11
    iget v3, p0, Lxa/b$c$a;->c:I

    .line 12
    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lxa/b$c$a;-><init>(Lxa/b;Landroidx/paging/e0$c;ILandroidx/paging/e0$d;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lxa/b$c$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lxa/b$c$a;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lxa/b$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/Integer;

    .line 7
    .line 8
    iget v0, p0, Lxa/b$c$a;->c:I

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lxa/b$c$a;->d:Landroidx/paging/e0$d;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/Integer;

    .line 16
    .line 17
    iget v1, v1, Landroidx/paging/e0$d;->b:I

    .line 18
    .line 19
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iget-object v4, p0, Lxa/b$c$a;->e:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v5, p0, Lxa/b$c$a;->a:Lxa/b;

    .line 26
    .line 27
    invoke-virtual {v5, v3, p1, v2, v4}, Lxa/b;->k(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p0, p0, Lxa/b$c$a;->b:Landroidx/paging/e0$c;

    .line 32
    .line 33
    invoke-virtual {v5, p0, p1}, Lxa/b;->j(Landroidx/paging/e0$c;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string p1, "loadRange(): success for "

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, v5, Lxa/b;->c:Ljava/lang/String;

    .line 44
    .line 45
    const-string v2, "   offset: "

    .line 46
    .line 47
    const-string v3, "   limit: "

    .line 48
    .line 49
    invoke-static {p0, p1, v2, v0, v3}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-string p1, "b"

    .line 60
    .line 61
    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    new-instance p1, Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 68
    .line 69
    .line 70
    return-object p1
.end method
