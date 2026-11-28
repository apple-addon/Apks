.class public final synthetic LU5/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LU5/F;->a:J

    .line 5
    .line 6
    iput-object p3, p0, LU5/F;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-wide v0, p0, LU5/F;->a:J

    .line 2
    .line 3
    iget-object p0, p0, LU5/F;->b:Ljava/lang/String;

    .line 4
    .line 5
    check-cast p1, Lo5/a;

    .line 6
    .line 7
    const-string v2, "_connection"

    .line 8
    .line 9
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "UPDATE workspec SET schedule_requested_at=? WHERE id=?"

    .line 13
    .line 14
    invoke-interface {p1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x1

    .line 19
    :try_start_0
    invoke-interface {v2, v3, v0, v1}, Lo5/c;->y(IJ)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    invoke-interface {v2, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, LD0/n;->g(Lo5/a;)I

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 43
    .line 44
    .line 45
    throw p0
.end method
