.class public final synthetic LJ4/p3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LJ4/A1$a;


# direct methods
.method public synthetic constructor <init>(IILJ4/A1$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LJ4/p3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p1, p0, LJ4/p3;->b:I

    .line 7
    .line 8
    iput p2, p0, LJ4/p3;->c:I

    .line 9
    .line 10
    iput-object p3, p0, LJ4/p3;->d:LJ4/A1$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LJ4/b2;

    .line 3
    .line 4
    iget-object v2, p0, LJ4/p3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iget v3, p0, LJ4/p3;->b:I

    .line 7
    .line 8
    iget v4, p0, LJ4/p3;->c:I

    .line 9
    .line 10
    iget-object v5, p0, LJ4/p3;->d:LJ4/A1$a;

    .line 11
    .line 12
    move-object v1, p2

    .line 13
    invoke-virtual/range {v0 .. v5}, LJ4/b2;->F(LJ4/q2$e;Ljava/lang/String;IILJ4/A1$a;)LZf/q;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
