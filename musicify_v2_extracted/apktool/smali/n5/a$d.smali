.class public final enum Ln5/a$d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ln5/a$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ln5/a$d;

.field public static final enum AES256_SIV:Ln5/a$d;


# instance fields
.field private final mDeterministicAeadKeyTemplate:Lbg/e;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Ln5/a$d;

    .line 3
    .line 4
    sget-object v2, Lbg/e$b;->TINK:Lbg/e$b;

    .line 5
    .line 6
    invoke-static {}, Lig/q;->s()Lig/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 11
    .line 12
    .line 13
    iget-object v4, v3, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 14
    .line 15
    check-cast v4, Lig/q;

    .line 16
    .line 17
    invoke-static {v4}, Lig/q;->q(Lig/q;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lig/q;

    .line 25
    .line 26
    new-instance v4, Leg/a;

    .line 27
    .line 28
    const-class v5, Lbg/c;

    .line 29
    .line 30
    invoke-direct {v4, v5}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    new-array v5, v5, [Lbg/f$b;

    .line 35
    .line 36
    aput-object v4, v5, v0

    .line 37
    .line 38
    new-instance v4, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    aget-object v6, v5, v0

    .line 44
    .line 45
    iget-object v7, v6, Lbg/f$b;->a:Ljava/lang/Class;

    .line 46
    .line 47
    invoke-virtual {v4, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    iget-object v8, v6, Lbg/f$b;->a:Ljava/lang/Class;

    .line 52
    .line 53
    if-nez v7, :cond_0

    .line 54
    .line 55
    invoke-virtual {v4, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    aget-object v0, v5, v0

    .line 59
    .line 60
    iget-object v0, v0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 61
    .line 62
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/a;->toByteArray()[B

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v3, "type.googleapis.com/google.crypto.tink.AesSivKey"

    .line 70
    .line 71
    invoke-static {v3, v0, v2}, Lbg/e;->a(Ljava/lang/String;[BLbg/e$b;)Lbg/e;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-direct {v1, v0}, Ln5/a$d;-><init>(Lbg/e;)V

    .line 76
    .line 77
    .line 78
    sput-object v1, Ln5/a$d;->AES256_SIV:Ln5/a$d;

    .line 79
    .line 80
    filled-new-array {v1}, [Ln5/a$d;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    sput-object v0, Ln5/a$d;->$VALUES:[Ln5/a$d;

    .line 85
    .line 86
    return-void

    .line 87
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 88
    .line 89
    new-instance v1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v2, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 92
    .line 93
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v8, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v0
.end method

.method public constructor <init>(Lbg/e;)V
    .locals 2

    .line 1
    const-string v0, "AES256_SIV"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Ln5/a$d;->mDeterministicAeadKeyTemplate:Lbg/e;

    .line 8
    .line 9
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ln5/a$d;
    .locals 1

    .line 1
    const-class v0, Ln5/a$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ln5/a$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ln5/a$d;
    .locals 1

    .line 1
    sget-object v0, Ln5/a$d;->$VALUES:[Ln5/a$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ln5/a$d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ln5/a$d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Lbg/e;
    .locals 0

    .line 1
    iget-object p0, p0, Ln5/a$d;->mDeterministicAeadKeyTemplate:Lbg/e;

    .line 2
    .line 3
    return-object p0
.end method
