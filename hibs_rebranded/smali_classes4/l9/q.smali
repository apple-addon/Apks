.class public Ll9/q;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll9/q$a;
    }
.end annotation


# instance fields
.field public a:[Ll9/q$a;

.field public b:[Ll9/q$a;

.field public c:[Ll9/q$a;


# direct methods
.method public constructor <init>(Lj9/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Ll9/q;->a(Lj9/m;)[Ll9/q$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Ll9/q;->a:[Ll9/q$a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ll9/q;->a(Lj9/m;)[Ll9/q$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Ll9/q;->b:[Ll9/q$a;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ll9/q;->a(Lj9/m;)[Ll9/q$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Ll9/q;->c:[Ll9/q$a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lj9/m;)[Ll9/q$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x28

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    new-instance v0, Ljava/util/Vector;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance v1, Ll9/q$a;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Ll9/q$a;-><init>(Lj9/m;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/16 v2, 0x29

    .line 33
    .line 34
    if-ne v1, v2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    new-array p1, p1, [Ll9/q$a;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    const-string v0, "NIL"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    return-object p1

    .line 65
    :cond_2
    new-instance v0, Lj9/l;

    .line 66
    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "Expected NIL, got "

    .line 70
    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {v0, p1}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_3
    new-instance p1, Lj9/l;

    .line 86
    .line 87
    const-string v0, "Expected NIL, got null"

    .line 88
    .line 89
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1
.end method
