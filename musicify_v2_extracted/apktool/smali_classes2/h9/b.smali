.class public final Lh9/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        "Lzh/m<",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LM6/d;

.field public final synthetic b:Lh9/c;


# direct methods
.method public constructor <init>(Lh9/c;LM6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh9/b;->b:Lh9/c;

    .line 5
    .line 6
    iput-object p2, p0, Lh9/b;->a:LM6/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    new-instance p1, LN6/f$a;

    .line 13
    .line 14
    invoke-direct {p1}, LN6/f$a;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lh9/b;->b:Lh9/c;

    .line 18
    .line 19
    iget-boolean v0, v0, Lcom/apple/android/music/common/r;->h:Z

    .line 20
    .line 21
    iput-boolean v0, p1, LN6/h$a;->f:Z

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 30
    .line 31
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    new-instance v1, LN6/f;

    .line 40
    .line 41
    invoke-direct {v1, p1}, LN6/f;-><init>(LN6/f$a;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lh9/b;->a:LM6/d;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 47
    .line 48
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance p1, LC3/c0;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_1
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 63
    .line 64
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method
