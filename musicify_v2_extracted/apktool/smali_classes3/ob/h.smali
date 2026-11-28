.class public final Lob/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.foothill.MescalUtils"
    f = "MescalUtils.kt"
    l = {
        0xb0
    }
    m = "getCert"
.end annotation


# instance fields
.field public a:Lob/e;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lob/e;

.field public d:I


# direct methods
.method public constructor <init>(Lob/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lob/h;->c:Lob/e;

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
    iput-object p1, p0, Lob/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lob/h;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lob/h;->d:I

    .line 9
    .line 10
    sget-object p1, Lob/e;->d:LZj/c;

    .line 11
    .line 12
    iget-object p1, p0, Lob/h;->c:Lob/e;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0, p0}, Lob/e;->c(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
