.class public final Lzd/m;
.super Lzd/T;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/T<",
        "Ljava/lang/Enum<",
        "*>;>;",
        "Lxd/h;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final c:LBd/i;

.field public final d:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(LBd/i;Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p1, LBd/i;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lzd/m;->c:LBd/i;

    .line 7
    .line 8
    iput-object p2, p0, Lzd/m;->d:Ljava/lang/Boolean;

    .line 9
    .line 10
    return-void
.end method

.method public static o(Ljava/lang/Class;Lhd/i$d;ZLjava/lang/Boolean;)Ljava/lang/Boolean;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lhd/i$d;",
            "Z",
            "Ljava/lang/Boolean;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p1, Lhd/i$d;->b:Lhd/i$c;

    .line 6
    .line 7
    :goto_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    goto :goto_4

    .line 10
    :cond_1
    sget-object v0, Lhd/i$c;->ANY:Lhd/i$c;

    .line 11
    .line 12
    if-eq p1, v0, :cond_8

    .line 13
    .line 14
    sget-object v0, Lhd/i$c;->SCALAR:Lhd/i$c;

    .line 15
    .line 16
    if-ne p1, v0, :cond_2

    .line 17
    .line 18
    goto :goto_4

    .line 19
    :cond_2
    sget-object p3, Lhd/i$c;->STRING:Lhd/i$c;

    .line 20
    .line 21
    if-eq p1, p3, :cond_7

    .line 22
    .line 23
    sget-object p3, Lhd/i$c;->NATURAL:Lhd/i$c;

    .line 24
    .line 25
    if-ne p1, p3, :cond_3

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_3
    invoke-virtual {p1}, Lhd/i$c;->a()Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-nez p3, :cond_6

    .line 33
    .line 34
    sget-object p3, Lhd/i$c;->ARRAY:Lhd/i$c;

    .line 35
    .line 36
    if-ne p1, p3, :cond_4

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_4
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p2, :cond_5

    .line 46
    .line 47
    const-string p2, "class"

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_5
    const-string p2, "property"

    .line 51
    .line 52
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v1, "Unsupported serialization shape ("

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, ") for Enum "

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string p0, ", not supported as "

    .line 71
    .line 72
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p0, " annotation"

    .line 76
    .line 77
    invoke-static {v0, p2, p0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-direct {p3, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p3

    .line 85
    :cond_6
    :goto_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_7
    :goto_3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_8
    :goto_4
    return-object p3
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    iget-object v1, p0, Lzd/m;->d:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {v0, p1, p2, v1}, Lzd/m;->o(Ljava/lang/Class;Lhd/i$d;ZLjava/lang/Boolean;)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    new-instance p2, Lzd/m;

    .line 19
    .line 20
    iget-object p0, p0, Lzd/m;->c:LBd/i;

    .line 21
    .line 22
    invoke-direct {p2, p0, p1}, Lzd/m;-><init>(LBd/i;Ljava/lang/Boolean;)V

    .line 23
    .line 24
    .line 25
    return-object p2

    .line 26
    :cond_0
    return-object p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Enum;

    .line 2
    .line 3
    iget-object v0, p0, Lzd/m;->d:Ljava/lang/Boolean;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lod/v;->WRITE_ENUMS_USING_INDEX:Lod/v;

    .line 13
    .line 14
    iget-object v1, p3, Lod/w;->a:Lod/u;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lod/u;->j(Lod/v;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->u(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    sget-object v0, Lod/v;->WRITE_ENUMS_USING_TO_STRING:Lod/v;

    .line 31
    .line 32
    iget-object p3, p3, Lod/w;->a:Lod/u;

    .line 33
    .line 34
    invoke-virtual {p3, v0}, Lod/u;->j(Lod/v;)Z

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    if-eqz p3, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    iget-object p0, p0, Lzd/m;->c:LBd/i;

    .line 49
    .line 50
    iget-object p0, p0, LBd/i;->b:[Ljd/e;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    aget-object p0, p0, p1

    .line 57
    .line 58
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->v0(Ljd/e;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
