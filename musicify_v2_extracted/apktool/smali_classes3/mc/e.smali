.class public final Lmc/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository"
    f = "BaseConfigurableWidgetRepository.kt"
    l = {
        0x5b,
        0x5f
    }
    m = "setDataSource"
.end annotation


# instance fields
.field public a:Lmc/h;

.field public b:Landroid/content/Context;

.field public c:LZ2/i;

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lmc/h;

.field public g:I


# direct methods
.method public constructor <init>(Lmc/h;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lmc/e;->f:Lmc/h;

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
    .locals 2

    .line 1
    iput-object p1, p0, Lmc/e;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lmc/e;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lmc/e;->g:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lmc/e;->f:Lmc/h;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1, p1, p0}, Lmc/h;->i(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
