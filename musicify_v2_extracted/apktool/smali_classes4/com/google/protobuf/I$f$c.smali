.class public final Lcom/google/protobuf/I$f$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/q$b;

.field public final b:Ljava/lang/reflect/Method;

.field public final c:Ljava/lang/reflect/Method;

.field public final d:Ljava/lang/reflect/Method;

.field public final e:Lcom/google/protobuf/q$g;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$b;ILjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$b;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/protobuf/I;",
            ">;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/google/protobuf/I$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/I$f$c;->a:Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/q$b;->u()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/google/protobuf/q$k;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/google/protobuf/q$k;->o()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/protobuf/I$f$c;->b:Ljava/lang/reflect/Method;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/google/protobuf/I$f$c;->c:Ljava/lang/reflect/Method;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/google/protobuf/q$k;->g:[Lcom/google/protobuf/q$g;

    .line 29
    .line 30
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/google/protobuf/q$g;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/google/protobuf/I$f$c;->e:Lcom/google/protobuf/q$g;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const-string p1, "get"

    .line 48
    .line 49
    const-string p2, "Case"

    .line 50
    .line 51
    invoke-static {p1, p3, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-array v3, v1, [Ljava/lang/Class;

    .line 56
    .line 57
    invoke-static {p4, v2, v3}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object p4

    .line 61
    iput-object p4, p0, Lcom/google/protobuf/I$f$c;->b:Ljava/lang/reflect/Method;

    .line 62
    .line 63
    invoke-static {p1, p3, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-array p2, v1, [Ljava/lang/Class;

    .line 68
    .line 69
    invoke-static {p5, p1, p2}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lcom/google/protobuf/I$f$c;->c:Ljava/lang/reflect/Method;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/google/protobuf/I$f$c;->e:Lcom/google/protobuf/q$g;

    .line 76
    .line 77
    :goto_0
    const-string p1, "clear"

    .line 78
    .line 79
    invoke-static {p1, p3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-array p2, v1, [Ljava/lang/Class;

    .line 84
    .line 85
    invoke-static {p5, p1, p2}, Lcom/google/protobuf/I;->access$1000(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lcom/google/protobuf/I$f$c;->d:Ljava/lang/reflect/Method;

    .line 90
    .line 91
    return-void
.end method
