.class public final Lud/o;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final c:Lud/n;

.field public static final d:Lud/n;

.field public static final e:Lud/n;

.field public static final f:Lud/n;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final b:LBd/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LBd/j<",
            "Lod/g;",
            "Lud/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, LAd/k;->J1(Ljava/lang/Class;)LAd/k;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lud/a;

    .line 8
    .line 9
    invoke-direct {v2, v0}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {v0, v1, v2}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lud/o;->c:Lud/n;

    .line 18
    .line 19
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 20
    .line 21
    invoke-static {v1}, LAd/k;->J1(Ljava/lang/Class;)LAd/k;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lud/a;

    .line 26
    .line 27
    invoke-direct {v3, v1}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v2, v3}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sput-object v1, Lud/o;->d:Lud/n;

    .line 35
    .line 36
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 37
    .line 38
    invoke-static {v1}, LAd/k;->J1(Ljava/lang/Class;)LAd/k;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lud/a;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v2, v3}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sput-object v1, Lud/o;->e:Lud/n;

    .line 52
    .line 53
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 54
    .line 55
    invoke-static {v1}, LAd/k;->J1(Ljava/lang/Class;)LAd/k;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    new-instance v3, Lud/a;

    .line 60
    .line 61
    invoke-direct {v3, v1}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v2, v3}, Lud/n;->d(Lqd/f;Lod/g;Lud/a;)Lud/n;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lud/o;->f:Lud/n;

    .line 69
    .line 70
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x1c

    .line 3
    .line 4
    invoke-direct {p0, v0, v1}, Lde/f;-><init>(ZI)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LBd/j;

    .line 8
    .line 9
    const/16 v1, 0x10

    .line 10
    .line 11
    const/16 v2, 0x40

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, LBd/j;-><init>(II)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lud/o;->b:LBd/j;

    .line 17
    .line 18
    return-void
.end method

.method public static h1(Lod/g;)Lud/n;
    .locals 1

    .line 1
    iget-object p0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lud/o;->d:Lud/n;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 17
    .line 18
    if-ne p0, v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lud/o;->e:Lud/n;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 24
    .line 25
    if-ne p0, v0, :cond_3

    .line 26
    .line 27
    sget-object p0, Lud/o;->f:Lud/n;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    const-class v0, Ljava/lang/String;

    .line 31
    .line 32
    if-ne p0, v0, :cond_3

    .line 33
    .line 34
    sget-object p0, Lud/o;->c:Lud/n;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_3
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method public static i1(Lqd/f;Lod/g;Lqd/f;)Lud/a;
    .locals 12

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LAd/a;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lqd/g;

    .line 11
    .line 12
    iget-object p0, p0, Lqd/g;->d:Lud/C;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance p0, Lud/a;

    .line 18
    .line 19
    iget-object p1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 20
    .line 21
    invoke-direct {p0, p1}, Lud/a;-><init>(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Lud/b;

    .line 26
    .line 27
    invoke-direct {v0, p0, p1, p2}, Lud/b;-><init>(Lqd/f;Lod/g;Lqd/f;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {p1, v1}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    const-class v1, Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    const/16 v2, 0x8

    .line 51
    .line 52
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-static {p1, v1, v2}, LBd/g;->b(Lod/g;Ljava/util/ArrayList;Z)V

    .line 57
    .line 58
    .line 59
    :goto_0
    move-object v5, v1

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    :goto_1
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :goto_2
    new-instance v2, Lud/a;

    .line 65
    .line 66
    invoke-virtual {v0, v5}, Lud/b;->c(Ljava/util/List;)LBd/a;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 71
    .line 72
    iget-object v11, p0, Lqd/a;->c:LAd/n;

    .line 73
    .line 74
    iget-object v8, v0, Lud/b;->c:LAd/m;

    .line 75
    .line 76
    iget-object v9, v0, Lud/b;->a:Lod/a;

    .line 77
    .line 78
    iget-object v4, v0, Lud/b;->d:Ljava/lang/Class;

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    move-object v3, p1

    .line 82
    move-object v10, p2

    .line 83
    invoke-direct/range {v2 .. v11}, Lud/a;-><init>(Lod/g;Ljava/lang/Class;Ljava/util/List;Ljava/lang/Class;LBd/a;LAd/m;Lod/a;Lqd/f;LAd/n;)V

    .line 84
    .line 85
    .line 86
    return-object v2
.end method
