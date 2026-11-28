.class public final Lk8/S0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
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
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lj8/C;

.field public final synthetic c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lj8/C;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lk8/S0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/S0;->b:Lj8/C;

    .line 7
    .line 8
    iput-object p1, p0, Lk8/S0;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LU/d;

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
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/S0;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 34
    .line 35
    const/4 p3, 0x0

    .line 36
    iget-object v0, p0, Lk8/S0;->a:Loi/l;

    .line 37
    .line 38
    iget-object p0, p0, Lk8/S0;->b:Lj8/C;

    .line 39
    .line 40
    invoke-static {v0, p0, p1, p2, p3}, Lk8/i1;->c(Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
