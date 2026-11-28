.class public final Lcom/google/protobuf/U;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/U$b;
    }
.end annotation


# static fields
.field public static final b:Lcom/google/protobuf/U$a;


# instance fields
.field public final a:Lcom/google/protobuf/U$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/U$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/U;->b:Lcom/google/protobuf/U$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lcom/google/protobuf/U$b;

    .line 3
    .line 4
    :try_start_0
    const-class v2, Lcom/google/protobuf/o;

    .line 5
    .line 6
    sget-object v3, Lcom/google/protobuf/o;->a:Ljava/util/HashSet;

    .line 7
    .line 8
    const-string v3, "getInstance"

    .line 9
    .line 10
    new-array v4, v0, [Ljava/lang/Class;

    .line 11
    .line 12
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-array v3, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/google/protobuf/f0;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    sget-object v2, Lcom/google/protobuf/U;->b:Lcom/google/protobuf/U$a;

    .line 27
    .line 28
    :goto_0
    const/4 v3, 0x2

    .line 29
    new-array v3, v3, [Lcom/google/protobuf/f0;

    .line 30
    .line 31
    sget-object v4, Lcom/google/protobuf/G;->a:Lcom/google/protobuf/G;

    .line 32
    .line 33
    aput-object v4, v3, v0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v2, v3, v0

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v3, v1, Lcom/google/protobuf/U$b;->a:[Lcom/google/protobuf/f0;

    .line 42
    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/google/protobuf/U;->a:Lcom/google/protobuf/U$b;

    .line 49
    .line 50
    return-void
.end method
