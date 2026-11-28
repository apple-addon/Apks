.class public final Lge/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lge/r;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lge/q;Lge/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lge/o;->a:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lge/o;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Loi/l;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lge/o;->a:Ljava/lang/Object;

    .line 4
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Lge/o;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;JILG/b;JJ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lge/o;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lge/r;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/16 v1, 0x7d1

    .line 8
    .line 9
    if-ne p4, v1, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lge/o;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lge/q;

    .line 14
    .line 15
    iget p4, p0, Lge/q;->i:I

    .line 16
    .line 17
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    iget-object v2, p0, Lge/v;->a:Lge/b;

    .line 26
    .line 27
    const-string v3, "Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d"

    .line 28
    .line 29
    invoke-virtual {v2, v3, p4}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lge/q;->h:Lde/F;

    .line 33
    .line 34
    iget-object p0, p0, Lde/F;->a:Lde/h;

    .line 35
    .line 36
    iget-object p0, p0, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    if-eqz p4, :cond_0

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    check-cast p4, Lde/h$a;

    .line 53
    .line 54
    invoke-virtual {p4}, Lde/h$a;->zzh()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move p4, v1

    .line 59
    :cond_1
    move-object p0, v0

    .line 60
    invoke-interface/range {p0 .. p9}, Lge/r;->a(Ljava/lang/String;JILG/b;JJ)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public b(Ljava/lang/String;JJJ)V
    .locals 8

    .line 1
    iget-object p0, p0, Lge/o;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Lge/r;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-wide v4, p4

    .line 11
    move-wide v6, p6

    .line 12
    invoke-interface/range {v0 .. v7}, Lge/r;->b(Ljava/lang/String;JJJ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
