.class public final synthetic Lcb/q0;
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

.field public final synthetic f:Loi/a;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/a;

.field public final synthetic l:Loi/a;


# direct methods
.method public synthetic constructor <init>(ZZZZZLoi/a;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcb/q0;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcb/q0;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcb/q0;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcb/q0;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lcb/q0;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcb/q0;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/q0;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/q0;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/q0;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/q0;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lcb/q0;->l:Loi/a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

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
    move-result v12

    .line 14
    iget-object v9, p0, Lcb/q0;->k:Loi/a;

    .line 15
    .line 16
    iget-object v10, p0, Lcb/q0;->l:Loi/a;

    .line 17
    .line 18
    iget-boolean v0, p0, Lcb/q0;->a:Z

    .line 19
    .line 20
    iget-boolean v1, p0, Lcb/q0;->b:Z

    .line 21
    .line 22
    iget-boolean v2, p0, Lcb/q0;->c:Z

    .line 23
    .line 24
    iget-boolean v3, p0, Lcb/q0;->d:Z

    .line 25
    .line 26
    iget-boolean v4, p0, Lcb/q0;->e:Z

    .line 27
    .line 28
    iget-object v5, p0, Lcb/q0;->f:Loi/a;

    .line 29
    .line 30
    iget-object v6, p0, Lcb/q0;->g:Loi/l;

    .line 31
    .line 32
    iget-object v7, p0, Lcb/q0;->h:Loi/l;

    .line 33
    .line 34
    iget-object v8, p0, Lcb/q0;->j:Loi/l;

    .line 35
    .line 36
    invoke-static/range {v0 .. v12}, Lcb/w0;->e(ZZZZZLoi/a;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
