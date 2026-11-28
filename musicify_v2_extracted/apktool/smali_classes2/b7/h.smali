.class public final Lb7/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.HomeMediaProvider"
    f = "HomeMediaProvider.kt"
    l = {
        0x71,
        0x72,
        0x9b
    }
    m = "provideChildrenForHome"
.end annotation


# instance fields
.field public a:Lb7/i;

.field public b:Ljava/util/List;

.field public c:Ljava/util/ArrayList;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lb7/i;

.field public f:I


# direct methods
.method public constructor <init>(Lb7/i;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/h;->e:Lb7/i;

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
    iput-object p1, p0, Lb7/h;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/h;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/h;->f:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Lb7/h;->e:Lb7/i;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p1, p0, v1}, Lb7/i;->f(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
