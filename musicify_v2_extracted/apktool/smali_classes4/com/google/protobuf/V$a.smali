.class public final Lcom/google/protobuf/V$a;
.super Lcom/google/protobuf/a$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/protobuf/a$a<",
        "Lcom/google/protobuf/V$a<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/a$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/google/protobuf/V$a;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/google/protobuf/V$a;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/V;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/V<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/google/protobuf/V;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/V;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p1, "There is no repeated field in a map entry message."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final b()Lcom/google/protobuf/V$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/V$a<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/protobuf/V$a;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/google/protobuf/V$a;->a:Z

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/google/protobuf/V$a;->b:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lcom/google/protobuf/V$a;-><init>(ZZ)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->a()Lcom/google/protobuf/V;

    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final build()Lcom/google/protobuf/g0;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->a()Lcom/google/protobuf/V;

    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/protobuf/V;

    .line 2
    invoke-direct {p0}, Lcom/google/protobuf/V;-><init>()V

    return-object p0
.end method

.method public final buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 3
    new-instance p0, Lcom/google/protobuf/V;

    .line 4
    invoke-direct {p0}, Lcom/google/protobuf/V;-><init>()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->b()Lcom/google/protobuf/V$a;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->b()Lcom/google/protobuf/V$a;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->b()Lcom/google/protobuf/V$a;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->b()Lcom/google/protobuf/V$a;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/V$a;->b()Lcom/google/protobuf/V$a;

    move-result-object p0

    return-object p0
.end method

.method public final getAllFields()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TreeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    throw p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    const/4 p0, 0x0

    .line 1
    throw p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasField(Lcom/google/protobuf/q$g;)Z
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
.end method

.method public final newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    return-object p0
.end method
