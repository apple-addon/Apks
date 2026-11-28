.class public final synthetic Lla/r1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LN8/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LN8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/r1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lla/r1;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lla/r1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lla/r1;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lla/r1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lla/r1;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lla/r1;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/r1;->h:LN8/d;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, Lla/r1;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v2, p0, Lla/r1;->c:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v11, 0x0

    .line 6
    const/4 v12, 0x0

    .line 7
    iget v1, p0, Lla/r1;->b:I

    .line 8
    .line 9
    iget v3, p0, Lla/r1;->d:I

    .line 10
    .line 11
    iget-object v4, p0, Lla/r1;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, Lla/r1;->f:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, p0, Lla/r1;->g:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v9, 0x0

    .line 19
    iget-object v10, p0, Lla/r1;->h:LN8/d;

    .line 20
    .line 21
    const/16 v13, 0x1a00

    .line 22
    .line 23
    move-object v7, v6

    .line 24
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
