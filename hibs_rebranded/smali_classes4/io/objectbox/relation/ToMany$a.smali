.class public Lio/objectbox/relation/ToMany$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/objectbox/relation/ToMany;->C()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "TTARGET;>;"
    }
.end annotation


# instance fields
.field public a:LZ9/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ9/d<",
            "TTARGET;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lio/objectbox/relation/ToMany;


# direct methods
.method public constructor <init>(Lio/objectbox/relation/ToMany;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/relation/ToMany$a;->b:Lio/objectbox/relation/ToMany;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lio/objectbox/relation/ToMany;->b(Lio/objectbox/relation/ToMany;)Lda/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p1, p1, Lda/a;->b:LS9/h;

    .line 11
    .line 12
    invoke-interface {p1}, LS9/h;->J1()LZ9/d;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lio/objectbox/relation/ToMany$a;->a:LZ9/d;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTARGET;TTARGET;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/relation/ToMany$a;->a:LZ9/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LZ9/d;->a(Ljava/lang/Object;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, Lio/objectbox/relation/ToMany$a;->a:LZ9/d;

    .line 8
    .line 9
    invoke-interface {p1, p2}, LZ9/d;->a(Ljava/lang/Object;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-wide v2, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    cmp-long v6, v0, v4

    .line 21
    .line 22
    if-nez v6, :cond_0

    .line 23
    .line 24
    move-wide v0, v2

    .line 25
    :cond_0
    cmp-long v6, p1, v4

    .line 26
    .line 27
    if-nez v6, :cond_1

    .line 28
    .line 29
    move-wide p1, v2

    .line 30
    :cond_1
    sub-long/2addr v0, p1

    .line 31
    cmp-long p1, v0, v4

    .line 32
    .line 33
    if-gez p1, :cond_2

    .line 34
    .line 35
    const/4 p1, -0x1

    .line 36
    return p1

    .line 37
    :cond_2
    if-lez p1, :cond_3

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_3
    const/4 p1, 0x0

    .line 42
    return p1
.end method
