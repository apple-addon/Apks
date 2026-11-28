.class public final synthetic Lcb/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/a;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/net/Uri;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Loi/a;

.field public final synthetic g:Loi/a;

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/viewmodel/a;ZLandroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/T;->a:Lcom/apple/android/music/social/viewmodel/a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcb/T;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcb/T;->c:Landroid/net/Uri;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/T;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/T;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/T;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/T;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/T;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/T;->j:Loi/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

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
    move-result v10

    .line 14
    iget-object v7, p0, Lcb/T;->h:Loi/l;

    .line 15
    .line 16
    iget-object v8, p0, Lcb/T;->j:Loi/a;

    .line 17
    .line 18
    iget-object v0, p0, Lcb/T;->a:Lcom/apple/android/music/social/viewmodel/a;

    .line 19
    .line 20
    iget-boolean v1, p0, Lcb/T;->b:Z

    .line 21
    .line 22
    iget-object v2, p0, Lcb/T;->c:Landroid/net/Uri;

    .line 23
    .line 24
    iget-object v3, p0, Lcb/T;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lcb/T;->e:Loi/a;

    .line 27
    .line 28
    iget-object v5, p0, Lcb/T;->f:Loi/a;

    .line 29
    .line 30
    iget-object v6, p0, Lcb/T;->g:Loi/a;

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, Lcb/b0;->i(Lcom/apple/android/music/social/viewmodel/a;ZLandroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
