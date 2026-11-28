.class public final LX0/a$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX0/a;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:LX0/b;

.field public b:LY0/e;

.field public final synthetic c:LX0/a;


# direct methods
.method public constructor <init>(LX0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX0/a$b;->c:LX0/a;

    .line 5
    .line 6
    new-instance p1, LX0/b;

    .line 7
    .line 8
    invoke-direct {p1, p0}, LX0/b;-><init>(LX0/a$b;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LX0/a$b;->a:LX0/b;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LV0/x;
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iget-object p0, p0, LX0/a$a;->c:LV0/x;

    .line 6
    .line 7
    return-object p0
.end method

.method public final b()LO1/c;
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iget-object p0, p0, LX0/a$a;->a:LO1/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final c()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iget-object p0, p0, LX0/a$a;->b:LO1/n;

    .line 6
    .line 7
    return-object p0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iget-wide v0, p0, LX0/a$a;->d:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final e(LV0/x;)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iput-object p1, p0, LX0/a$a;->c:LV0/x;

    .line 6
    .line 7
    return-void
.end method

.method public final f(LO1/c;)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iput-object p1, p0, LX0/a$a;->a:LO1/c;

    .line 6
    .line 7
    return-void
.end method

.method public final g(LO1/n;)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iput-object p1, p0, LX0/a$a;->b:LO1/n;

    .line 6
    .line 7
    return-void
.end method

.method public final h(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a$b;->c:LX0/a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 4
    .line 5
    iput-wide p1, p0, LX0/a$a;->d:J

    .line 6
    .line 7
    return-void
.end method
