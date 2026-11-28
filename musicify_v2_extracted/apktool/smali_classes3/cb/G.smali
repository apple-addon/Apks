.class public final synthetic Lcb/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Loi/l;


# direct methods
.method public synthetic constructor <init>(ZZZZZLjava/util/List;Loi/a;Loi/a;Loi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcb/G;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcb/G;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcb/G;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcb/G;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lcb/G;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcb/G;->f:Ljava/util/List;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/G;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/G;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/G;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/G;->k:Loi/l;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v11

    .line 14
    iget-object v8, p0, Lcb/G;->j:Loi/a;

    .line 15
    .line 16
    iget-object v9, p0, Lcb/G;->k:Loi/l;

    .line 17
    .line 18
    iget-boolean v0, p0, Lcb/G;->a:Z

    .line 19
    .line 20
    iget-boolean v1, p0, Lcb/G;->b:Z

    .line 21
    .line 22
    iget-boolean v2, p0, Lcb/G;->c:Z

    .line 23
    .line 24
    iget-boolean v3, p0, Lcb/G;->d:Z

    .line 25
    .line 26
    iget-boolean v4, p0, Lcb/G;->e:Z

    .line 27
    .line 28
    iget-object v5, p0, Lcb/G;->f:Ljava/util/List;

    .line 29
    .line 30
    iget-object v6, p0, Lcb/G;->g:Loi/a;

    .line 31
    .line 32
    iget-object v7, p0, Lcb/G;->h:Loi/a;

    .line 33
    .line 34
    invoke-static/range {v0 .. v11}, Lcb/L;->e(ZZZZZLjava/util/List;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
