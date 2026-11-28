.class public final Lcom/google/protobuf/F0$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/F0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Lcom/google/protobuf/u0;

.field public c:Z

.field public d:Z

.field public e:[I

.field public f:Lcom/google/protobuf/d0;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/protobuf/F0$a;->e:[I

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/protobuf/F0$a;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/F0;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/F0$a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/protobuf/F0$a;->b:Lcom/google/protobuf/u0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/google/protobuf/F0$a;->c:Z

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/protobuf/F0$a;->a:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/google/protobuf/F0;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/google/protobuf/F0$a;->b:Lcom/google/protobuf/u0;

    .line 20
    .line 21
    iget-boolean v3, p0, Lcom/google/protobuf/F0$a;->d:Z

    .line 22
    .line 23
    iget-object v4, p0, Lcom/google/protobuf/F0$a;->e:[I

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    new-array v5, v5, [Lcom/google/protobuf/C;

    .line 27
    .line 28
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v5, v0

    .line 33
    check-cast v5, [Lcom/google/protobuf/C;

    .line 34
    .line 35
    iget-object v6, p0, Lcom/google/protobuf/F0$a;->f:Lcom/google/protobuf/d0;

    .line 36
    .line 37
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/F0;-><init>(Lcom/google/protobuf/u0;Z[I[Lcom/google/protobuf/C;Lcom/google/protobuf/d0;)V

    .line 38
    .line 39
    .line 40
    return-object v1

    .line 41
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v0, "Must specify a proto syntax"

    .line 44
    .line 45
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v0, "Builder can only build once"

    .line 52
    .line 53
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final b(Lcom/google/protobuf/C;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/F0$a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/protobuf/F0$a;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string p1, "Builder can only build once"

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method
