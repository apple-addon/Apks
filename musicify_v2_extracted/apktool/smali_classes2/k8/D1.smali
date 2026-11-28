.class public final synthetic Lk8/D1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lj8/C;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lj8/C;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lj8/C;Loi/l;Lj8/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/D1;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/D1;->b:Lj8/C;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/D1;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/D1;->d:Lj8/C;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 14

    .line 1
    iget-object p1, p0, Lk8/D1;->b:Lj8/C;

    .line 2
    .line 3
    iget-object v0, p1, Lj8/C;->a:Lj8/B;

    .line 4
    .line 5
    iget-wide v2, v0, Lj8/B;->a:D

    .line 6
    .line 7
    iget-object v7, v0, Lj8/B;->d:Lj8/K;

    .line 8
    .line 9
    const-string v1, "placeType"

    .line 10
    .line 11
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lj8/B;

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    iget-wide v4, v0, Lj8/B;->b:D

    .line 18
    .line 19
    invoke-direct/range {v1 .. v7}, Lj8/B;-><init>(DDZLj8/K;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "geoHash"

    .line 23
    .line 24
    iget-object v10, p1, Lj8/C;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "displayName"

    .line 30
    .line 31
    iget-object v11, p1, Lj8/C;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "title"

    .line 37
    .line 38
    iget-object v12, p1, Lj8/C;->d:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "subtitle"

    .line 44
    .line 45
    iget-object v13, p1, Lj8/C;->e:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v13, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v8, Lj8/C;

    .line 51
    .line 52
    move-object v9, v1

    .line 53
    invoke-direct/range {v8 .. v13}, Lj8/C;-><init>(Lj8/B;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lk8/D1;->a:Loi/l;

    .line 57
    .line 58
    invoke-interface {p1, v8}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lk8/D1;->c:Loi/l;

    .line 62
    .line 63
    iget-object p0, p0, Lk8/D1;->d:Lj8/C;

    .line 64
    .line 65
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    return-void
.end method
