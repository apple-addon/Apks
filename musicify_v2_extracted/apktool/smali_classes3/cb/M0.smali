.class public final synthetic Lcb/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Comparable;

.field public final synthetic d:Z

.field public final synthetic e:Loi/a;

.field public final synthetic f:Loi/a;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/l;

.field public final synthetic l:Loi/p;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Comparable;ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/M0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/M0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/M0;->c:Ljava/lang/Comparable;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcb/M0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcb/M0;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/M0;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/M0;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/M0;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/M0;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, Lcb/M0;->k:Loi/l;

    .line 23
    .line 24
    iput-object p11, p0, Lcb/M0;->l:Loi/p;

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
    iget-object v9, p0, Lcb/M0;->k:Loi/l;

    .line 15
    .line 16
    iget-object v10, p0, Lcb/M0;->l:Loi/p;

    .line 17
    .line 18
    iget-object v0, p0, Lcb/M0;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v1, p0, Lcb/M0;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lcb/M0;->c:Ljava/lang/Comparable;

    .line 23
    .line 24
    iget-boolean v3, p0, Lcb/M0;->d:Z

    .line 25
    .line 26
    iget-object v4, p0, Lcb/M0;->e:Loi/a;

    .line 27
    .line 28
    iget-object v5, p0, Lcb/M0;->f:Loi/a;

    .line 29
    .line 30
    iget-object v6, p0, Lcb/M0;->g:Loi/a;

    .line 31
    .line 32
    iget-object v7, p0, Lcb/M0;->h:Loi/a;

    .line 33
    .line 34
    iget-object v8, p0, Lcb/M0;->j:Loi/l;

    .line 35
    .line 36
    invoke-static/range {v0 .. v12}, Lcb/P0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Comparable;ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/p;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
