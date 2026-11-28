.class public final Lk8/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/g1;->a:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->ON_RESUME:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lk8/g1;->a:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
