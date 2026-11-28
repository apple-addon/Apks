.class public final Lj8/F;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.LocationOptionUtil"
    f = "LocationOptionUtil.kt"
    l = {
        0x3c,
        0x3f
    }
    m = "getCachedNearbyLocationOption"
.end annotation


# instance fields
.field public a:Lj8/B;

.field public b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lj8/J;

.field public e:I


# direct methods
.method public constructor <init>(Lj8/J;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj8/F;->d:Lj8/J;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lj8/F;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lj8/F;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lj8/F;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lj8/F;->d:Lj8/J;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lj8/J;->d(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
