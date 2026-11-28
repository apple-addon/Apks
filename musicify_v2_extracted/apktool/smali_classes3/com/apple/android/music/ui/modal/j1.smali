.class public final synthetic Lcom/apple/android/music/ui/modal/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:Loi/a;

.field public final synthetic g:Loi/l;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILoi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/j1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/j1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/j1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/j1;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/ui/modal/j1;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/ui/modal/j1;->f:Loi/a;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/ui/modal/j1;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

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
    move-result v8

    .line 14
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/j1;->c:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/apple/android/music/ui/modal/j1;->f:Loi/a;

    .line 17
    .line 18
    iget-object v6, p0, Lcom/apple/android/music/ui/modal/j1;->g:Loi/l;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/j1;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/j1;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/j1;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget v4, p0, Lcom/apple/android/music/ui/modal/j1;->e:I

    .line 27
    .line 28
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILoi/a;Loi/l;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
