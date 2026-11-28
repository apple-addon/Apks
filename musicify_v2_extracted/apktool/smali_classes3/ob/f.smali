.class public final Lob/f;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.foothill.MescalUtils"
    f = "MescalUtils.kt"
    l = {
        0x180,
        0x58
    }
    m = "ensureEstablishedSession"
.end annotation


# instance fields
.field public a:Lob/e;

.field public b:LZj/a;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lob/e;

.field public e:I


# direct methods
.method public constructor <init>(Lob/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lob/f;->d:Lob/e;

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
    iput-object p1, p0, Lob/f;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lob/f;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lob/f;->e:I

    .line 9
    .line 10
    sget-object p1, Lob/e;->d:LZj/c;

    .line 11
    .line 12
    iget-object p1, p0, Lob/f;->d:Lob/e;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lob/e;->a(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
