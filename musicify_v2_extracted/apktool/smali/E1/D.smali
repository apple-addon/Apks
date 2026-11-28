.class public final LE1/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/Z;


# instance fields
.field public final a:C


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LE1/D;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 p1, 0x2022

    iput-char p1, p0, LE1/D;->a:C

    return-void
.end method


# virtual methods
.method public final a(Lz1/c;)LE1/Y;
    .locals 2

    .line 1
    new-instance v0, LE1/Y;

    .line 2
    .line 3
    new-instance v1, Lz1/c;

    .line 4
    .line 5
    iget-char p0, p0, LE1/D;->a:C

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1, p0}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-direct {v1, p0}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, LE1/B$a;->a:LE1/B$a$a;

    .line 25
    .line 26
    invoke-direct {v0, v1, p0}, LE1/Y;-><init>(Lz1/c;LE1/B;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LE1/D;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, LE1/D;

    .line 10
    .line 11
    iget-char p1, p1, LE1/D;->a:C

    .line 12
    .line 13
    iget-char p0, p0, LE1/D;->a:C

    .line 14
    .line 15
    if-eq p0, p1, :cond_2

    .line 16
    .line 17
    :goto_0
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-char p0, p0, LE1/D;->a:C

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Character;->hashCode(C)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
