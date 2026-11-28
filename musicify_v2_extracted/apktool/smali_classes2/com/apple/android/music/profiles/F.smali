.class public final synthetic Lcom/apple/android/music/profiles/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/W;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/profiles/D;

.field public final synthetic d:LZb/g;

.field public final synthetic e:LU/L;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/W;Ljava/lang/String;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Loi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/F;->a:Lcom/apple/android/music/profiles/W;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/F;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/F;->c:Lcom/apple/android/music/profiles/D;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/F;->d:LZb/g;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/F;->e:LU/L;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/profiles/F;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/profiles/F;->g:Loi/a;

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
    iget-object v2, p0, Lcom/apple/android/music/profiles/F;->c:Lcom/apple/android/music/profiles/D;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/apple/android/music/profiles/F;->f:Loi/l;

    .line 17
    .line 18
    iget-object v6, p0, Lcom/apple/android/music/profiles/F;->g:Loi/a;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/profiles/F;->a:Lcom/apple/android/music/profiles/W;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/profiles/F;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/profiles/F;->d:LZb/g;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/apple/android/music/profiles/F;->e:LU/L;

    .line 27
    .line 28
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/profiles/S;->b(Lcom/apple/android/music/profiles/W;Ljava/lang/String;Lcom/apple/android/music/profiles/D;LZb/g;LU/L;Loi/l;Loi/a;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
