.class public final synthetic LS/F1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/c;


# direct methods
.method public synthetic constructor <init>(LO0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/F1;->a:LO0/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LO1/l;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, LO1/n;

    .line 5
    .line 6
    iget-wide v3, p1, LO1/l;->a:J

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    iget-object v0, p0, LS/F1;->a:LO0/c;

    .line 11
    .line 12
    invoke-interface/range {v0 .. v5}, LO0/c;->a(JJLO1/n;)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    new-instance p2, LO1/j;

    .line 17
    .line 18
    invoke-direct {p2, p0, p1}, LO1/j;-><init>(J)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method
