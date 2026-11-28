.class public final Lcom/google/protobuf/G0$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/G0$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/google/protobuf/G0$c$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lcom/google/protobuf/V;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lcom/google/protobuf/V;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    check-cast p2, Lcom/google/protobuf/V;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/google/protobuf/G0$c$a;->b:Lcom/google/protobuf/V;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p2, p0, Lcom/google/protobuf/G0$c$a;->a:Ljava/lang/Object;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/google/protobuf/q$g;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/G0$c$a;

    .line 2
    .line 3
    sget-object p0, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 4
    .line 5
    const-string p1, "Invalid key for map field."

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, -0x1

    .line 11
    return p0
.end method
