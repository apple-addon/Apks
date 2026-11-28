.class public final synthetic Lcom/apple/android/music/profiles/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/n0;

.field public final synthetic b:LO0/i;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LW8/d;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/q;

.field public final synthetic j:Loi/p;

.field public final synthetic k:Z

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/n0;LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/m0;->a:Lcom/apple/android/music/profiles/n0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/m0;->b:LO0/i;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/profiles/m0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/m0;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/m0;->e:LW8/d;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/profiles/m0;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/profiles/m0;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/profiles/m0;->h:Loi/q;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/profiles/m0;->j:Loi/p;

    .line 21
    .line 22
    iput-boolean p10, p0, Lcom/apple/android/music/profiles/m0;->k:Z

    .line 23
    .line 24
    iput p11, p0, Lcom/apple/android/music/profiles/m0;->l:I

    .line 25
    .line 26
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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/profiles/m0;->l:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v0, p0, Lcom/apple/android/music/profiles/m0;->a:Lcom/apple/android/music/profiles/n0;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/profiles/m0;->b:LO0/i;

    .line 20
    .line 21
    iget v2, p0, Lcom/apple/android/music/profiles/m0;->c:I

    .line 22
    .line 23
    iget-object v3, p0, Lcom/apple/android/music/profiles/m0;->d:Ljava/util/List;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/apple/android/music/profiles/m0;->e:LW8/d;

    .line 26
    .line 27
    iget-boolean v5, p0, Lcom/apple/android/music/profiles/m0;->f:Z

    .line 28
    .line 29
    iget-object v6, p0, Lcom/apple/android/music/profiles/m0;->g:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v7, p0, Lcom/apple/android/music/profiles/m0;->h:Loi/q;

    .line 32
    .line 33
    iget-object v8, p0, Lcom/apple/android/music/profiles/m0;->j:Loi/p;

    .line 34
    .line 35
    iget-boolean v9, p0, Lcom/apple/android/music/profiles/m0;->k:Z

    .line 36
    .line 37
    invoke-virtual/range {v0 .. v11}, Lcom/apple/android/music/profiles/n0;->f(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
