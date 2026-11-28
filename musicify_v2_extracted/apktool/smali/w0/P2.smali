.class public final synthetic Lw0/P2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lw0/p2;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Lw0/O2;

.field public final synthetic d:J

.field public final synthetic e:LO1/n;


# direct methods
.method public synthetic constructor <init>(Lw0/p2;Loi/a;Lw0/O2;JLO1/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/P2;->a:Lw0/p2;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/P2;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/P2;->c:Lw0/O2;

    .line 9
    .line 10
    iput-wide p4, p0, Lw0/P2;->d:J

    .line 11
    .line 12
    iput-object p6, p0, Lw0/P2;->e:LO1/n;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lw0/P2;->a:Lw0/p2;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/P2;->b:Loi/a;

    .line 4
    .line 5
    iget-object v2, p0, Lw0/P2;->c:Lw0/O2;

    .line 6
    .line 7
    iget-wide v3, p0, Lw0/P2;->d:J

    .line 8
    .line 9
    iget-object v5, p0, Lw0/P2;->e:LO1/n;

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v5}, Lw0/p2;->c(Loi/a;Lw0/O2;JLO1/n;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
