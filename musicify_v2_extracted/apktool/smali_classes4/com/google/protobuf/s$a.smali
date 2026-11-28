.class public final Lcom/google/protobuf/s$a;
.super Lcom/google/protobuf/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/protobuf/s;->getParserForType()Lcom/google/protobuf/s0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/c<",
        "Lcom/google/protobuf/s;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/google/protobuf/s;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/protobuf/s$a;->a:Lcom/google/protobuf/s;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/s$a;->a:Lcom/google/protobuf/s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/s$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :catch_0
    move-exception p0

    .line 19
    new-instance p1, Lcom/google/protobuf/L;

    .line 20
    .line 21
    invoke-direct {p1, p0}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 29
    .line 30
    throw p1

    .line 31
    :catch_1
    move-exception p0

    .line 32
    invoke-virtual {v0}, Lcom/google/protobuf/s$c;->b()Lcom/google/protobuf/s;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 37
    .line 38
    throw p0
.end method
