.class public final Lud/f;
.super Lud/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lud/f$a;
    }
.end annotation


# instance fields
.field public final d:LAd/n;

.field public final e:Lqd/f;


# direct methods
.method public constructor <init>(Lod/a;LAd/n;Lqd/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lud/q;-><init>(Lod/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lud/f;->d:LAd/n;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    :cond_0
    iput-object p3, p0, Lud/f;->e:Lqd/f;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final e(Lud/D;Lod/g;)Ljava/util/Map;
    .locals 7

    .line 1
    invoke-virtual {p2}, Lod/g;->r1()Lod/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v1, Lud/D$a;

    .line 10
    .line 11
    iget-object v2, p0, Lud/f;->d:LAd/n;

    .line 12
    .line 13
    invoke-virtual {v0}, Lod/g;->k1()LAd/m;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v1, v2, v3}, Lud/D$a;-><init>(LAd/n;LAd/m;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v1, v0}, Lud/f;->e(Lud/D;Lod/g;)Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 25
    .line 26
    iget-object p2, p2, Lod/g;->b:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    array-length v1, p2

    .line 33
    const/4 v2, 0x0

    .line 34
    :goto_0
    if-ge v2, v1, :cond_5

    .line 35
    .line 36
    aget-object v3, p2, v2

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->isSynthetic()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-static {v4}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    if-nez v0, :cond_3

    .line 57
    .line 58
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 61
    .line 62
    .line 63
    :cond_3
    new-instance v4, Lud/f$a;

    .line 64
    .line 65
    invoke-direct {v4, p1, v3}, Lud/f$a;-><init>(Lud/D;Ljava/lang/reflect/Field;)V

    .line 66
    .line 67
    .line 68
    iget-object v5, p0, Lud/q;->a:Lod/a;

    .line 69
    .line 70
    if-eqz v5, :cond_4

    .line 71
    .line 72
    sget-object v5, Lud/m$a;->b:Lud/m$a;

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getDeclaredAnnotations()[Ljava/lang/annotation/Annotation;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {p0, v5, v6}, Lud/q;->a(Lud/m;[Ljava/lang/annotation/Annotation;)Lud/m;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    iput-object v5, v4, Lud/f$a;->c:Lud/m;

    .line 83
    .line 84
    :cond_4
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    iget-object p0, p0, Lud/f;->e:Lqd/f;

    .line 95
    .line 96
    if-eqz p0, :cond_6

    .line 97
    .line 98
    check-cast p0, Lqd/g;

    .line 99
    .line 100
    iget-object p0, p0, Lqd/g;->d:Lud/C;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    :cond_6
    return-object v0
.end method
