.class public final Lj6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lj6/h;


# instance fields
.field public final a:Lj6/g;


# direct methods
.method public constructor <init>(Lj6/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj6/d;->a:Lj6/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LX5/k;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/d;->a:Lj6/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lj6/d;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Lj6/d;

    .line 10
    .line 11
    iget-object p1, p1, Lj6/d;->a:Lj6/g;

    .line 12
    .line 13
    iget-object p0, p0, Lj6/d;->a:Lj6/g;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/d;->a:Lj6/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lj6/g;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
