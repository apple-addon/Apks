.class public final synthetic Lcom/apple/android/music/profiles/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LU/L;

.field public final synthetic c:Lcom/apple/android/music/profiles/W$d;

.field public final synthetic d:Lcom/apple/android/music/profiles/D;

.field public final synthetic e:LZb/g;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LU/L;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/I;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/I;->b:LU/L;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/I;->c:Lcom/apple/android/music/profiles/W$d;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/I;->d:Lcom/apple/android/music/profiles/D;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/I;->e:LZb/g;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/profiles/I;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/profiles/I;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v3, p0, Lcom/apple/android/music/profiles/I;->d:Lcom/apple/android/music/profiles/D;

    .line 18
    .line 19
    iget-object v4, p0, Lcom/apple/android/music/profiles/I;->e:LZb/g;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/profiles/I;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/profiles/I;->b:LU/L;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/profiles/I;->c:Lcom/apple/android/music/profiles/W$d;

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/profiles/S;->a(LO0/i;LU/L;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/D;LZb/g;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
