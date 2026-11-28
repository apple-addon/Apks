.class public final Lcom/google/protobuf/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$e;


# instance fields
.field public final synthetic a:Lcom/google/protobuf/q$g;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/n;->a:Lcom/google/protobuf/q$g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/n;->a:Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->q()Lcom/google/protobuf/q$e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p1}, Lcom/google/protobuf/q$e;->o(I)Lcom/google/protobuf/q$f;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method
