.class public final synthetic Lpc/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:F

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LH0/h;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lpc/d;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lpc/d;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lpc/d;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lpc/d;->d:Z

    .line 11
    .line 12
    iput p5, p0, Lpc/d;->e:F

    .line 13
    .line 14
    iput-object p6, p0, Lpc/d;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lpc/d;->g:LH0/h;

    .line 17
    .line 18
    iput p8, p0, Lpc/d;->h:I

    .line 19
    .line 20
    iput p9, p0, Lpc/d;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    iget p1, p0, Lpc/d;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v6, p0, Lpc/d;->g:LH0/h;

    .line 18
    .line 19
    iget v9, p0, Lpc/d;->j:I

    .line 20
    .line 21
    iget-boolean v0, p0, Lpc/d;->a:Z

    .line 22
    .line 23
    iget-object v1, p0, Lpc/d;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v2, p0, Lpc/d;->c:Z

    .line 26
    .line 27
    iget-boolean v3, p0, Lpc/d;->d:Z

    .line 28
    .line 29
    iget v4, p0, Lpc/d;->e:F

    .line 30
    .line 31
    iget-object v5, p0, Lpc/d;->f:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, Lpc/l;->a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
