.class public final Lbg/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbg/e$b;
    }
.end annotation


# instance fields
.field public final a:Lig/A;


# direct methods
.method public constructor <init>(Lig/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbg/e;->a:Lig/A;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/lang/String;[BLbg/e$b;)Lbg/e;
    .locals 3

    .line 1
    new-instance v0, Lbg/e;

    .line 2
    .line 3
    invoke-static {}, Lig/A;->x()Lig/A$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 11
    .line 12
    check-cast v2, Lig/A;

    .line 13
    .line 14
    invoke-static {v2, p0}, Lig/A;->q(Lig/A;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    array-length p0, p1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {p1, v2, p0}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 24
    .line 25
    .line 26
    iget-object p1, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 27
    .line 28
    check-cast p1, Lig/A;

    .line 29
    .line 30
    invoke-static {p1, p0}, Lig/A;->r(Lig/A;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lbg/e$a;->b:[I

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    aget p0, p0, p1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    if-eq p0, p1, :cond_3

    .line 43
    .line 44
    const/4 p1, 0x2

    .line 45
    if-eq p0, p1, :cond_2

    .line 46
    .line 47
    const/4 p1, 0x3

    .line 48
    if-eq p0, p1, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x4

    .line 51
    if-ne p0, p1, :cond_0

    .line 52
    .line 53
    sget-object p0, Lig/I;->CRUNCHY:Lig/I;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string p1, "Unknown output prefix type"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_1
    sget-object p0, Lig/I;->RAW:Lig/I;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    sget-object p0, Lig/I;->LEGACY:Lig/I;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    sget-object p0, Lig/I;->TINK:Lig/I;

    .line 71
    .line 72
    :goto_0
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 73
    .line 74
    .line 75
    iget-object p1, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 76
    .line 77
    check-cast p1, Lig/A;

    .line 78
    .line 79
    invoke-static {p1, p0}, Lig/A;->s(Lig/A;Lig/I;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Lig/A;

    .line 87
    .line 88
    invoke-direct {v0, p0}, Lbg/e;-><init>(Lig/A;)V

    .line 89
    .line 90
    .line 91
    return-object v0
.end method
