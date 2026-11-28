.class public final synthetic Lcom/apple/android/music/player/fragment/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# instance fields
.field public final synthetic a:LM6/d;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LM6/d;Ljava/util/concurrent/atomic/AtomicReference;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/i;->a:LM6/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/i;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/player/fragment/i;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lv6/a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/i;->a:LM6/d;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/i;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/Vector;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p1, v1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lv6/a$a;

    .line 25
    .line 26
    iget-object p1, p1, Lv6/a$a;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1}, Li7/e;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    new-instance p1, Landroid/util/Pair;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/String;

    .line 42
    .line 43
    iget-wide v1, p0, Lcom/apple/android/music/player/fragment/i;->c:J

    .line 44
    .line 45
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-direct {p1, v0, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-object p1
.end method
