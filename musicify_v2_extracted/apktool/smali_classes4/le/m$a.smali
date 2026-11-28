.class public final Lle/m$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lle/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A::",
        "Lke/a$b;",
        "L:Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Lle/n;

.field public b:Lle/n;

.field public c:Lle/h;

.field public d:[Lje/d;

.field public e:I


# virtual methods
.method public final a()Lle/m;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lle/m<",
            "TA;T",
            "L;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lle/m$a;->a:Lle/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const-string v3, "Must set register function"

    .line 11
    .line 12
    invoke-static {v3, v0}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lle/m$a;->b:Lle/n;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v0, v1

    .line 22
    :goto_1
    const-string v3, "Must set unregister function"

    .line 23
    .line 24
    invoke-static {v3, v0}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lle/m$a;->c:Lle/h;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    move v1, v2

    .line 32
    :cond_2
    const-string v0, "Must set holder"

    .line 33
    .line 34
    invoke-static {v0, v1}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lle/m$a;->c:Lle/h;

    .line 38
    .line 39
    iget-object v0, v0, Lle/h;->c:Lle/h$a;

    .line 40
    .line 41
    const-string v1, "Key must not be null"

    .line 42
    .line 43
    invoke-static {v0, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Lle/m;

    .line 47
    .line 48
    new-instance v2, Lle/K;

    .line 49
    .line 50
    iget-object v3, p0, Lle/m$a;->c:Lle/h;

    .line 51
    .line 52
    iget-object v4, p0, Lle/m$a;->d:[Lje/d;

    .line 53
    .line 54
    iget v5, p0, Lle/m$a;->e:I

    .line 55
    .line 56
    invoke-direct {v2, p0, v3, v4, v5}, Lle/K;-><init>(Lle/m$a;Lle/h;[Lje/d;I)V

    .line 57
    .line 58
    .line 59
    new-instance v3, Lle/L;

    .line 60
    .line 61
    invoke-direct {v3, p0, v0}, Lle/L;-><init>(Lle/m$a;Lle/h$a;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {v1, v2, v3}, Lle/m;-><init>(Lle/K;Lle/L;)V

    .line 65
    .line 66
    .line 67
    return-object v1
.end method
