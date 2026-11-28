.class public abstract Lvd/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Lod/c;)Lvd/d;
.end method

.method public abstract b()Ljava/lang/String;
.end method

.method public abstract c()Lhd/A$a;
.end method

.method public final d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;
    .locals 1

    .line 1
    new-instance v0, Lmd/a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lmd/a;-><init>(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lvd/d$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Lvd/d;->c()Lhd/A$a;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    aget p1, p1, p2

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    if-eq p1, p2, :cond_4

    .line 20
    .line 21
    const/4 p2, 0x2

    .line 22
    if-eq p1, p2, :cond_3

    .line 23
    .line 24
    const/4 p2, 0x3

    .line 25
    if-eq p1, p2, :cond_2

    .line 26
    .line 27
    const/4 p0, 0x4

    .line 28
    if-eq p1, p0, :cond_1

    .line 29
    .line 30
    const/4 p0, 0x5

    .line 31
    if-ne p1, p0, :cond_0

    .line 32
    .line 33
    sget-object p0, Lmd/a$a;->WRAPPER_OBJECT:Lmd/a$a;

    .line 34
    .line 35
    iput-object p0, v0, Lmd/a;->e:Lmd/a$a;

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    sget p0, Lnd/j;->a:I

    .line 39
    .line 40
    new-instance p0, Ljava/lang/RuntimeException;

    .line 41
    .line 42
    const-string p1, "Internal error: this code path should never get executed"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_1
    sget-object p0, Lmd/a$a;->WRAPPER_ARRAY:Lmd/a$a;

    .line 49
    .line 50
    iput-object p0, v0, Lmd/a;->e:Lmd/a$a;

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    sget-object p1, Lmd/a$a;->METADATA_PROPERTY:Lmd/a$a;

    .line 54
    .line 55
    iput-object p1, v0, Lmd/a;->e:Lmd/a$a;

    .line 56
    .line 57
    invoke-virtual {p0}, Lvd/d;->b()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iput-object p0, v0, Lmd/a;->d:Ljava/lang/String;

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_3
    sget-object p1, Lmd/a$a;->PARENT_PROPERTY:Lmd/a$a;

    .line 65
    .line 66
    iput-object p1, v0, Lmd/a;->e:Lmd/a$a;

    .line 67
    .line 68
    invoke-virtual {p0}, Lvd/d;->b()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    iput-object p0, v0, Lmd/a;->d:Ljava/lang/String;

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_4
    sget-object p1, Lmd/a$a;->PAYLOAD_PROPERTY:Lmd/a$a;

    .line 76
    .line 77
    iput-object p1, v0, Lmd/a;->e:Lmd/a$a;

    .line 78
    .line 79
    invoke-virtual {p0}, Lvd/d;->b()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iput-object p0, v0, Lmd/a;->d:Ljava/lang/String;

    .line 84
    .line 85
    return-object v0
.end method

.method public abstract e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
