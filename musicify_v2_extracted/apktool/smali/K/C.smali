.class public final synthetic LK/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/i0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:LX0/f;


# direct methods
.method public synthetic constructor <init>(LV0/i0;JJLX0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/C;->a:LV0/i0;

    .line 5
    .line 6
    iput-wide p2, p0, LK/C;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LK/C;->c:J

    .line 9
    .line 10
    iput-object p6, p0, LK/C;->d:LX0/f;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/c;

    .line 3
    .line 4
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 5
    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v9, 0x0

    .line 9
    iget-object v1, p0, LK/C;->a:LV0/i0;

    .line 10
    .line 11
    iget-wide v2, p0, LK/C;->b:J

    .line 12
    .line 13
    iget-wide v4, p0, LK/C;->c:J

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    iget-object v7, p0, LK/C;->d:LX0/f;

    .line 17
    .line 18
    const/16 v10, 0x68

    .line 19
    .line 20
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
