.class public final LA0/d$o;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "o"
.end annotation


# static fields
.field public static final c:LA0/d$o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, v1, v2}, LA0/d;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA0/d$o;->c:LA0/d$o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p4

    .line 6
    check-cast p4, Loi/a;

    .line 7
    .line 8
    invoke-interface {p4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    const/4 p5, 0x1

    .line 13
    invoke-virtual {p1, p5}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    check-cast p5, Lz0/a;

    .line 18
    .line 19
    invoke-virtual {p1, p0}, LA0/h$a;->a(I)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3, p5}, Lz0/o1;->c(Lz0/a;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-virtual {p3, p1, p4}, Lz0/o1;->X(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p2, p0, p4}, Lz0/c;->e(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, p4}, Lz0/c;->j(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final b(LA0/h$a;)Lz0/a;
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    check-cast p0, Lz0/a;

    .line 7
    .line 8
    return-object p0
.end method
