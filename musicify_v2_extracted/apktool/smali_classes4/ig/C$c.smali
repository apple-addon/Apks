.class public final Lig/C$c;
.super Lcom/google/crypto/tink/shaded/protobuf/w;
.source "MusicApp"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lig/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lig/C$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/w<",
        "Lig/C$c;",
        "Lig/C$c$a;",
        ">;",
        "Lcom/google/crypto/tink/shaded/protobuf/Q;"
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lig/C$c;

.field public static final KEY_DATA_FIELD_NUMBER:I = 0x1

.field public static final KEY_ID_FIELD_NUMBER:I = 0x3

.field public static final OUTPUT_PREFIX_TYPE_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:Lcom/google/crypto/tink/shaded/protobuf/Y; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/Y<",
            "Lig/C$c;",
            ">;"
        }
    .end annotation
.end field

.field public static final STATUS_FIELD_NUMBER:I = 0x2


# instance fields
.field private keyData_:Lig/y;

.field private keyId_:I

.field private outputPrefixType_:I

.field private status_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lig/C$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lig/C$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lig/C$c;->DEFAULT_INSTANCE:Lig/C$c;

    .line 7
    .line 8
    const-class v1, Lig/C$c;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->o(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/w;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/w;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p()Lig/C$c;
    .locals 1

    .line 1
    sget-object v0, Lig/C$c;->DEFAULT_INSTANCE:Lig/C$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static q(Lig/C$c;Lig/y;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lig/C$c;->keyData_:Lig/y;

    .line 5
    .line 6
    return-void
.end method

.method public static r(Lig/C$c;Lig/I;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lig/I;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lig/C$c;->outputPrefixType_:I

    .line 9
    .line 10
    return-void
.end method

.method public static s(Lig/C$c;Lig/z;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lig/z;->getNumber()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lig/C$c;->status_:I

    .line 9
    .line 10
    return-void
.end method

.method public static t(Lig/C$c;I)V
    .locals 0

    .line 1
    iput p1, p0, Lig/C$c;->keyId_:I

    .line 2
    .line 3
    return-void
.end method

.method public static z()Lig/C$c$a;
    .locals 1

    .line 1
    sget-object v0, Lig/C$c;->DEFAULT_INSTANCE:Lig/C$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->h()Lcom/google/crypto/tink/shaded/protobuf/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lig/C$c$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final i(Lcom/google/crypto/tink/shaded/protobuf/w$f;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object p0, Lig/C$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :pswitch_1
    const/4 p0, 0x1

    .line 21
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_2
    sget-object p0, Lig/C$c;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/Y;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lig/C$c;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lig/C$c;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/Y;

    .line 34
    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    new-instance p0, Lcom/google/crypto/tink/shaded/protobuf/w$b;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object p0, Lig/C$c;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/Y;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    monitor-exit p1

    .line 48
    return-object p0

    .line 49
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    throw p0

    .line 51
    :cond_1
    return-object p0

    .line 52
    :pswitch_3
    sget-object p0, Lig/C$c;->DEFAULT_INSTANCE:Lig/C$c;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_4
    const-string p0, "keyData_"

    .line 56
    .line 57
    const-string p1, "status_"

    .line 58
    .line 59
    const-string v0, "keyId_"

    .line 60
    .line 61
    const-string v1, "outputPrefixType_"

    .line 62
    .line 63
    filled-new-array {p0, p1, v0, v1}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const-string p1, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\u000c\u0003\u000b\u0004\u000c"

    .line 68
    .line 69
    sget-object v0, Lig/C$c;->DEFAULT_INSTANCE:Lig/C$c;

    .line 70
    .line 71
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/d0;

    .line 72
    .line 73
    invoke-direct {v1, v0, p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/d0;-><init>(Lcom/google/crypto/tink/shaded/protobuf/P;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-object v1

    .line 77
    :pswitch_5
    new-instance p0, Lig/C$c$a;

    .line 78
    .line 79
    invoke-direct {p0}, Lig/C$c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_6
    new-instance p0, Lig/C$c;

    .line 84
    .line 85
    invoke-direct {p0}, Lig/C$c;-><init>()V

    .line 86
    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final u()Lig/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lig/C$c;->keyData_:Lig/y;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lig/y;->t()Lig/y;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final v()I
    .locals 0

    .line 1
    iget p0, p0, Lig/C$c;->keyId_:I

    .line 2
    .line 3
    return p0
.end method

.method public final w()Lig/I;
    .locals 0

    .line 1
    iget p0, p0, Lig/C$c;->outputPrefixType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lig/I;->a(I)Lig/I;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lig/I;->UNRECOGNIZED:Lig/I;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public final x()Lig/z;
    .locals 1

    .line 1
    iget p0, p0, Lig/C$c;->status_:I

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p0, Lig/z;->DESTROYED:Lig/z;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object p0, Lig/z;->DISABLED:Lig/z;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    sget-object p0, Lig/z;->ENABLED:Lig/z;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    sget-object p0, Lig/z;->UNKNOWN_STATUS:Lig/z;

    .line 26
    .line 27
    :goto_0
    if-nez p0, :cond_4

    .line 28
    .line 29
    sget-object p0, Lig/z;->UNRECOGNIZED:Lig/z;

    .line 30
    .line 31
    :cond_4
    return-object p0
.end method

.method public final y()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lig/C$c;->keyData_:Lig/y;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
