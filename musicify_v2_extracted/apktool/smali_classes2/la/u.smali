.class public final synthetic Lla/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LN8/d;


# direct methods
.method public synthetic constructor <init>(ILN8/d;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lla/u;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p1, p0, Lla/u;->b:I

    .line 7
    .line 8
    iput-object p4, p0, Lla/u;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p2, p0, Lla/u;->d:LN8/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v11, 0x0

    .line 2
    const/4 v12, 0x0

    .line 3
    iget-object v0, p0, Lla/u;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget v1, p0, Lla/u;->b:I

    .line 6
    .line 7
    const-string v2, "shelf"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    iget-object v5, p0, Lla/u;->c:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    iget-object v10, p0, Lla/u;->d:LN8/d;

    .line 18
    .line 19
    const/16 v13, 0x1bd8

    .line 20
    .line 21
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
