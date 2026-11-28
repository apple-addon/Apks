.class public final LA0/d$w;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "w"
.end annotation


# static fields
.field public static final c:LA0/d$w;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v2}, LA0/d;-><init>(III)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA0/d$w;->c:LA0/d$w;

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
    move-result-object p0

    .line 6
    check-cast p0, Lz0/S0;

    .line 7
    .line 8
    iget-object p1, p4, LH0/o;->a:Ljava/util/Set;

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p2, LH0/k;

    .line 14
    .line 15
    invoke-direct {p2, p1}, LH0/k;-><init>(Ljava/util/Set;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p4, LH0/o;->i:LF/K;

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, LF/W;->b()LF/K;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p4, LH0/o;->i:LF/K;

    .line 27
    .line 28
    :cond_1
    invoke-virtual {p1, p0, p2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p4, LH0/o;->e:LB0/c;

    .line 32
    .line 33
    new-instance p1, Lz0/d1;

    .line 34
    .line 35
    const/4 p3, -0x1

    .line 36
    invoke-direct {p1, p2, p3}, Lz0/d1;-><init>(Lz0/c1;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
