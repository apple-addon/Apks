.class public final LA0/d$q;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "q"
.end annotation


# static fields
.field public static final c:LA0/d$q;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LA0/d$q;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, v2}, LA0/d;-><init>(III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LA0/d$q;->c:LA0/d$q;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 5

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Lz0/l1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v1}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lz0/a;

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-virtual {p1, v3}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, LA0/c;

    .line 21
    .line 22
    invoke-virtual {v0}, Lz0/l1;->g()Lz0/o1;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz p5, :cond_0

    .line 27
    .line 28
    :try_start_0
    new-instance v4, LA0/g;

    .line 29
    .line 30
    invoke-direct {v4, p5, p3}, LA0/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v4, 0x0

    .line 35
    :goto_0
    iget-object p5, p1, LA0/c;->c:LA0/h;

    .line 36
    .line 37
    invoke-virtual {p5}, LA0/h;->j1()Z

    .line 38
    .line 39
    .line 40
    move-result p5

    .line 41
    if-nez p5, :cond_1

    .line 42
    .line 43
    const-string p5, "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"

    .line 44
    .line 45
    invoke-static {p5}, Lz0/v;->a(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object p1, p1, LA0/c;->b:LA0/h;

    .line 49
    .line 50
    invoke-virtual {p1, p2, v3, p4, v4}, LA0/h;->i1(Lz0/c;Lz0/o1;LH0/o;LA0/e;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    invoke-virtual {v3, p0}, Lz0/o1;->e(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3}, Lz0/o1;->d()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lz0/l1;->d(Lz0/a;)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-virtual {p3, v0, p0}, Lz0/o1;->A(Lz0/l1;I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3}, Lz0/o1;->k()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p0

    .line 76
    invoke-virtual {v3, v1}, Lz0/o1;->e(Z)V

    .line 77
    .line 78
    .line 79
    throw p0
.end method
