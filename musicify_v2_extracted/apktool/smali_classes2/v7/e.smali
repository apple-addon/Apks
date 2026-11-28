.class public final synthetic Lv7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/S;

.field public final synthetic b:J

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LV0/S;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/e;->a:LV0/S;

    .line 5
    .line 6
    iput-wide p2, p0, Lv7/e;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lv7/e;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    const-string p1, "$this$onDrawBehind"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lv7/e;->a:LV0/S;

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v9, 0x0

    .line 13
    iget-wide v2, p0, Lv7/e;->b:J

    .line 14
    .line 15
    iget-wide v4, p0, Lv7/e;->c:J

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/16 v10, 0x78

    .line 20
    .line 21
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
