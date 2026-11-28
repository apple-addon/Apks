.class public final Lcom/google/protobuf/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/q$k;,
        Lcom/google/protobuf/q$c;,
        Lcom/google/protobuf/q$d;,
        Lcom/google/protobuf/q$i;,
        Lcom/google/protobuf/q$j;,
        Lcom/google/protobuf/q$l;,
        Lcom/google/protobuf/q$f;,
        Lcom/google/protobuf/q$e;,
        Lcom/google/protobuf/q$g;,
        Lcom/google/protobuf/q$b;,
        Lcom/google/protobuf/q$h;
    }
.end annotation


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field public static final b:[I

.field public static final c:[Lcom/google/protobuf/q$b;

.field public static final d:[Lcom/google/protobuf/q$g;

.field public static final e:[Lcom/google/protobuf/q$e;

.field public static final f:[Lcom/google/protobuf/q$l;

.field public static final g:[Lcom/google/protobuf/q$k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/google/protobuf/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/google/protobuf/q;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    new-array v1, v0, [I

    .line 15
    .line 16
    sput-object v1, Lcom/google/protobuf/q;->b:[I

    .line 17
    .line 18
    new-array v1, v0, [Lcom/google/protobuf/q$b;

    .line 19
    .line 20
    sput-object v1, Lcom/google/protobuf/q;->c:[Lcom/google/protobuf/q$b;

    .line 21
    .line 22
    new-array v1, v0, [Lcom/google/protobuf/q$g;

    .line 23
    .line 24
    sput-object v1, Lcom/google/protobuf/q;->d:[Lcom/google/protobuf/q$g;

    .line 25
    .line 26
    new-array v1, v0, [Lcom/google/protobuf/q$e;

    .line 27
    .line 28
    sput-object v1, Lcom/google/protobuf/q;->e:[Lcom/google/protobuf/q$e;

    .line 29
    .line 30
    new-array v1, v0, [Lcom/google/protobuf/q$l;

    .line 31
    .line 32
    sput-object v1, Lcom/google/protobuf/q;->f:[Lcom/google/protobuf/q$l;

    .line 33
    .line 34
    new-array v0, v0, [Lcom/google/protobuf/q$k;

    .line 35
    .line 36
    sput-object v0, Lcom/google/protobuf/q;->g:[Lcom/google/protobuf/q$k;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    new-instance p1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    return-object p2
.end method
