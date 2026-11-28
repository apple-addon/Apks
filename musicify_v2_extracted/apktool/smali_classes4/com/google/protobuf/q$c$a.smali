.class public final Lcom/google/protobuf/q$c$a;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Lcom/google/protobuf/q$h;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/google/protobuf/q$h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/google/protobuf/q$c$a;->c:Lcom/google/protobuf/q$h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/protobuf/q$c$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/google/protobuf/q$c$a;->a:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$c$a;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$c$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$c$a;->c:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 4
    .line 5
    return-object p0
.end method
