.class public final Lcom/google/protobuf/q$l;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "l"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/p$p;

.field public final b:Ljava/lang/String;

.field public final c:Lcom/google/protobuf/q$h;

.field public final d:[Lcom/google/protobuf/q$j;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/p$p;Lcom/google/protobuf/q$h;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/q$l;->a:Lcom/google/protobuf/p$p;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/p$p;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p2, v1, v0}, Lcom/google/protobuf/q;->a(Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/protobuf/q$l;->b:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/google/protobuf/q$l;->c:Lcom/google/protobuf/q$h;

    .line 18
    .line 19
    iget-object v0, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    new-array v0, v0, [Lcom/google/protobuf/q$j;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/google/protobuf/q$l;->d:[Lcom/google/protobuf/q$j;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v1, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ge v0, v1, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, Lcom/google/protobuf/q$l;->d:[Lcom/google/protobuf/q$j;

    .line 39
    .line 40
    new-instance v2, Lcom/google/protobuf/q$j;

    .line 41
    .line 42
    iget-object v3, p1, Lcom/google/protobuf/p$p;->c:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lcom/google/protobuf/p$l;

    .line 49
    .line 50
    invoke-direct {v2, v3, p2, p0}, Lcom/google/protobuf/q$j;-><init>(Lcom/google/protobuf/p$l;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$l;)V

    .line 51
    .line 52
    .line 53
    aput-object v2, v1, v0

    .line 54
    .line 55
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object p1, p2, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$l;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$l;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$l;->a:Lcom/google/protobuf/p$p;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$p;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final n()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$l;->a:Lcom/google/protobuf/p$p;

    .line 2
    .line 3
    return-object p0
.end method
