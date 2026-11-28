.class public final Lrc/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.pins.PinsWidgetRepository"
    f = "PinsWidgetRepository.kt"
    l = {
        0x51,
        0x56
    }
    m = "queryAndCachePins"
.end annotation


# instance fields
.field public a:Lrc/k;

.field public b:Ljava/util/ArrayList;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lrc/k;

.field public e:I


# direct methods
.method public constructor <init>(Lrc/k;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lrc/h;->d:Lrc/k;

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
    iput-object p1, p0, Lrc/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lrc/h;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lrc/h;->e:I

    .line 9
    .line 10
    sget-object p1, Lrc/k;->c:Lrc/k;

    .line 11
    .line 12
    iget-object p1, p0, Lrc/h;->d:Lrc/k;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lrc/k;->k(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
