.class public final synthetic Lx7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:LC7/a;

.field public final synthetic d:LN8/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILC7/a;LN8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx7/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lx7/a;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lx7/a;->c:LC7/a;

    .line 9
    .line 10
    iput-object p4, p0, Lx7/a;->d:LN8/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v0, p0, Lx7/a;->c:LC7/a;

    .line 2
    .line 3
    const/4 v12, 0x0

    .line 4
    const/4 v13, 0x0

    .line 5
    iget-object v1, p0, Lx7/a;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget v2, p0, Lx7/a;->b:I

    .line 8
    .line 9
    const-string v3, "shelf"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    iget-object v6, v0, LC7/a;->b:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    iget-object v11, p0, Lx7/a;->d:LN8/d;

    .line 20
    .line 21
    const/16 v14, 0x1bd8

    .line 22
    .line 23
    invoke-static/range {v1 .. v14}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
