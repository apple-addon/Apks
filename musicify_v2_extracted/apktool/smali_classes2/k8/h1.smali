.class public final Lk8/h1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:Lj8/C;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lj8/C;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lk8/h1;->a:Lj8/C;

    .line 5
    .line 6
    iput-object p3, p0, Lk8/h1;->b:Loi/l;

    .line 7
    .line 8
    iput-object p1, p0, Lk8/h1;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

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
    const/4 p2, 0x0

    .line 26
    iget-object v0, p0, Lk8/h1;->a:Lj8/C;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const v1, -0x439df4a6

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lk8/h1;->b:Loi/l;

    .line 37
    .line 38
    invoke-static {v0, p0, p1, p2}, Lk8/i1;->b(Lj8/C;Loi/l;Lz0/n;I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1}, Lz0/n;->J()V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const v0, -0x439c5074

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lk8/h1;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 52
    .line 53
    invoke-static {p0, p1, p2}, Lk8/i1;->a(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Lz0/n;->J()V

    .line 57
    .line 58
    .line 59
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
