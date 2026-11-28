.class public final Lk8/M0$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/M0;->c(LS/A;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V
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
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/A;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lj8/A;",
            "Lkotlin/Unit;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lz0/t0<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/M0$c;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/M0$c;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/M0$c;->c:Lz0/t0;

    .line 9
    .line 10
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
    iget-object p2, p0, Lk8/M0$c;->c:Lz0/t0;

    .line 26
    .line 27
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/util/Set;

    .line 32
    .line 33
    iget-object v0, p0, Lk8/M0$c;->a:Loi/l;

    .line 34
    .line 35
    iget-object p0, p0, Lk8/M0$c;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    const/16 v1, 0x30

    .line 38
    .line 39
    invoke-static {p2, v0, p0, p1, v1}, Lk8/D0;->a(Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
