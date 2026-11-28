.class public final Lcom/google/protobuf/q$k;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# instance fields
.field public final a:I

.field public final b:Lcom/google/protobuf/p$n;

.field public final c:Ljava/lang/String;

.field public final d:Lcom/google/protobuf/q$h;

.field public final e:Lcom/google/protobuf/q$b;

.field public f:I

.field public g:[Lcom/google/protobuf/q$g;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/p$n;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/q$k;->b:Lcom/google/protobuf/p$n;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/p$n;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p2, p3, p1}, Lcom/google/protobuf/q;->a(Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/google/protobuf/q$k;->c:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/google/protobuf/q$k;->d:Lcom/google/protobuf/q$h;

    .line 17
    .line 18
    iput p4, p0, Lcom/google/protobuf/q$k;->a:I

    .line 19
    .line 20
    iput-object p3, p0, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput p1, p0, Lcom/google/protobuf/q$k;->f:I

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$k;->d:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$k;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$k;->b:Lcom/google/protobuf/p$n;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$n;->getName()Ljava/lang/String;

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
    iget-object p0, p0, Lcom/google/protobuf/q$k;->b:Lcom/google/protobuf/p$n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$k;->g:[Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v2, :cond_0

    .line 7
    .line 8
    aget-object p0, p0, v1

    .line 9
    .line 10
    iget-boolean p0, p0, Lcom/google/protobuf/q$g;->f:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    return v1
.end method
