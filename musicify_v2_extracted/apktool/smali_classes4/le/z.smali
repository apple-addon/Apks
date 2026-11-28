.class public final Lle/z;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lle/a;

.field public final b:Lje/d;


# direct methods
.method public synthetic constructor <init>(Lle/a;Lje/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lle/z;->a:Lle/a;

    .line 5
    .line 6
    iput-object p2, p0, Lle/z;->b:Lje/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lle/z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lle/z;

    .line 7
    .line 8
    iget-object v0, p1, Lle/z;->a:Lle/a;

    .line 9
    .line 10
    iget-object v2, p0, Lle/z;->a:Lle/a;

    .line 11
    .line 12
    invoke-static {v2, v0}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lle/z;->b:Lje/d;

    .line 19
    .line 20
    iget-object p1, p1, Lle/z;->b:Lje/d;

    .line 21
    .line 22
    invoke-static {p0, p1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lle/z;->a:Lle/a;

    .line 2
    .line 3
    iget-object p0, p0, Lle/z;->b:Lje/d;

    .line 4
    .line 5
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lne/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lne/l$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "key"

    .line 7
    .line 8
    iget-object v2, p0, Lle/z;->a:Lle/a;

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Lne/l$a;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lle/z;->b:Lje/d;

    .line 14
    .line 15
    const-string v1, "feature"

    .line 16
    .line 17
    invoke-virtual {v0, p0, v1}, Lne/l$a;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lne/l$a;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
