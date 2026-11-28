.class public final LEa/j;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.search.google.VoiceSearchHelper"
    f = "VoiceSearchHelper.kt"
    l = {
        0xc2,
        0xce,
        0xde
    }
    m = "search"
.end annotation


# instance fields
.field public a:LEa/b;

.field public b:Z

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LEa/b;

.field public e:I


# direct methods
.method public constructor <init>(LEa/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LEa/j;->d:LEa/b;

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
    iput-object p1, p0, LEa/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LEa/j;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LEa/j;->e:I

    .line 9
    .line 10
    sget-object p1, LEa/b;->a:LEa/b;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    const/4 v0, 0x0

    .line 14
    iget-object v1, p0, LEa/j;->d:LEa/b;

    .line 15
    .line 16
    invoke-virtual {v1, p1, p1, v0, p0}, LEa/b;->m(Ljava/lang/String;Ljava/lang/String;ZLgi/c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
