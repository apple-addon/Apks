.class public final LB3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:LUf/n;

.field public static final d:LB3/c;

.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;


# instance fields
.field public final a:LUf/l0;

.field public final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, LUf/h0;->a:LUf/h0;

    .line 2
    .line 3
    new-instance v1, LB3/b;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v2, LUf/n;

    .line 12
    .line 13
    invoke-direct {v2, v1, v0}, LUf/n;-><init>(LTf/e;LUf/j0;)V

    .line 14
    .line 15
    .line 16
    sput-object v2, LB3/c;->c:LUf/n;

    .line 17
    .line 18
    new-instance v0, LB3/c;

    .line 19
    .line 20
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 21
    .line 22
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 23
    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    invoke-direct {v0, v2, v3, v1}, LB3/c;-><init>(JLjava/util/List;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LB3/c;->d:LB3/c;

    .line 30
    .line 31
    sget v0, LC3/d0;->a:I

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    const/16 v1, 0x24

    .line 35
    .line 36
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, LB3/c;->e:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LB3/c;->f:Ljava/lang/String;

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>(JLjava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LB3/c;->c:LUf/n;

    .line 5
    .line 6
    check-cast p3, Ljava/util/Collection;

    .line 7
    .line 8
    invoke-static {v0, p3}, LUf/E;->I(Ljava/util/Comparator;Ljava/util/Collection;)LUf/l0;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iput-object p3, p0, LB3/c;->a:LUf/l0;

    .line 13
    .line 14
    iput-wide p1, p0, LB3/c;->b:J

    .line 15
    .line 16
    return-void
.end method
