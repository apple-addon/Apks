.class public final synthetic Lla/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lla/d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lla/d;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/S;->a:Lla/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/S;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lla/S;->c:I

    .line 9
    .line 10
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
    move-object v3, p2

    .line 8
    check-cast v3, Ljava/util/List;

    .line 9
    .line 10
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 11
    .line 12
    const-string p1, "list"

    .line 13
    .line 14
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "<unused var>"

    .line 18
    .line 19
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lla/S;->a:Lla/d;

    .line 23
    .line 24
    iget-object v0, p1, Lla/d;->h:Lla/b0;

    .line 25
    .line 26
    iget p1, p0, Lla/S;->c:I

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v1, "FEATURED_CONTENT"

    .line 33
    .line 34
    iget-object v2, p0, Lla/S;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual/range {v0 .. v5}, Lla/b0;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
