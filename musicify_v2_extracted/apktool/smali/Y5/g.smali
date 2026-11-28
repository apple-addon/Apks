.class public final LY5/g;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LY5/m;

.field public final c:LX5/g;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LY5/m;LX5/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY5/g;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LY5/g;->b:LY5/m;

    .line 7
    .line 8
    iput-object p3, p0, LY5/g;->c:LX5/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, LY5/g;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, LY5/g;

    .line 9
    .line 10
    iget-object v0, p1, LY5/g;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v1, p0, LY5/g;->b:LY5/m;

    .line 13
    .line 14
    iget-object v2, p0, LY5/g;->a:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-interface {v1, v2, v0}, LY5/m;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, LY5/g;->c:LX5/g;

    .line 23
    .line 24
    iget-object p1, p1, LY5/g;->c:LX5/g;

    .line 25
    .line 26
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, LY5/g;->b:LY5/m;

    .line 2
    .line 3
    iget-object v1, p0, LY5/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LY5/m;->a(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget-object p0, p0, LY5/g;->c:LX5/g;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    add-int/2addr p0, v0

    .line 18
    return p0
.end method
