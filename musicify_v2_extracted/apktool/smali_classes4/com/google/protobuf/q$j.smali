.class public final Lcom/google/protobuf/q$j;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "j"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/p$l;

.field public final b:Ljava/lang/String;

.field public final c:Lcom/google/protobuf/q$h;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/p$l;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$l;)V
    .locals 1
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
    iput-object p1, p0, Lcom/google/protobuf/q$j;->a:Lcom/google/protobuf/p$l;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/protobuf/q$j;->c:Lcom/google/protobuf/q$h;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object p3, p3, Lcom/google/protobuf/q$l;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/16 p3, 0x2e

    .line 19
    .line 20
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/google/protobuf/p$l;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/google/protobuf/q$j;->b:Ljava/lang/String;

    .line 35
    .line 36
    iget-object p1, p2, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$j;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$j;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$j;->a:Lcom/google/protobuf/p$l;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$l;->getName()Ljava/lang/String;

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
    iget-object p0, p0, Lcom/google/protobuf/q$j;->a:Lcom/google/protobuf/p$l;

    .line 2
    .line 3
    return-object p0
.end method
