.class public final synthetic Lcb/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lab/g;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Loi/q;

.field public final synthetic h:Loi/p;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/a;

.field public final synthetic l:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lab/g;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Loi/l;Loi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/y0;->a:Lab/g;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/y0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/y0;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/y0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/y0;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/y0;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/y0;->g:Loi/q;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/y0;->h:Loi/p;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/y0;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/y0;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lcb/y0;->l:Loi/l;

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
    iget-object v9, p0, Lcb/y0;->k:Loi/a;

    .line 15
    .line 16
    iget-object v10, p0, Lcb/y0;->l:Loi/l;

    .line 17
    .line 18
    iget-object v0, p0, Lcb/y0;->a:Lab/g;

    .line 19
    .line 20
    iget-object v1, p0, Lcb/y0;->b:Loi/a;

    .line 21
    .line 22
    iget-object v2, p0, Lcb/y0;->c:Loi/a;

    .line 23
    .line 24
    iget-object v3, p0, Lcb/y0;->d:Loi/a;

    .line 25
    .line 26
    iget-object v4, p0, Lcb/y0;->e:Loi/a;

    .line 27
    .line 28
    iget-object v5, p0, Lcb/y0;->f:Loi/l;

    .line 29
    .line 30
    iget-object v6, p0, Lcb/y0;->g:Loi/q;

    .line 31
    .line 32
    iget-object v7, p0, Lcb/y0;->h:Loi/p;

    .line 33
    .line 34
    iget-object v8, p0, Lcb/y0;->j:Loi/l;

    .line 35
    .line 36
    invoke-static/range {v0 .. v12}, Lcb/L0;->e(Lab/g;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/p;Loi/l;Loi/a;Loi/l;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
