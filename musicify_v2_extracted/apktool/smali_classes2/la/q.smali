.class public final synthetic Lla/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lla/d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lla/d;Ljava/lang/String;Ljava/util/List;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/q;->a:Lla/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/q;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lla/q;->c:Ljava/lang/Object;

    .line 9
    .line 10
    iput p4, p0, Lla/q;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Ljava/lang/Integer;

    .line 3
    .line 4
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    check-cast p2, Ljava/util/List;

    .line 8
    .line 9
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 10
    .line 11
    const-string p1, "<unused var>"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lla/q;->a:Lla/d;

    .line 20
    .line 21
    iget-object v0, p1, Lla/d;->h:Lla/b0;

    .line 22
    .line 23
    iget p1, p0, Lla/q;->d:I

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v3, p0, Lla/q;->c:Ljava/lang/Object;

    .line 30
    .line 31
    const-string v1, "TOP_SONGS"

    .line 32
    .line 33
    iget-object v2, p0, Lla/q;->b:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual/range {v0 .. v5}, Lla/b0;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
