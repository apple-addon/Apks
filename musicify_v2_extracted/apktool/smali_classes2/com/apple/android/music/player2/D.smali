.class public final synthetic Lcom/apple/android/music/player2/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/player2/H$a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/D;->a:LO0/i;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player2/D;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/D;->c:Lcom/apple/android/music/player2/H$a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player2/D;->d:Loi/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/player2/D;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/player2/D;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/player2/D;->g:I

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/android/music/player2/D;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/player2/D;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/player2/D;->c:Lcom/apple/android/music/player2/H$a;

    .line 18
    .line 19
    iget-object v5, p0, Lcom/apple/android/music/player2/D;->f:Ljava/lang/String;

    .line 20
    .line 21
    iget v8, p0, Lcom/apple/android/music/player2/D;->h:I

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/player2/D;->a:LO0/i;

    .line 24
    .line 25
    iget v1, p0, Lcom/apple/android/music/player2/D;->b:I

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/player2/D;->d:Loi/a;

    .line 28
    .line 29
    iget-boolean v4, p0, Lcom/apple/android/music/player2/D;->e:Z

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
