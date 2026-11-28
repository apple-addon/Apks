.class public final synthetic LSb/S3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Lmh/w;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;ZZLmh/w;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/S3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/S3;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, LSb/S3;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/S3;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LSb/S3;->e:Lmh/w;

    .line 13
    .line 14
    iput p6, p0, LSb/S3;->f:I

    .line 15
    .line 16
    iput p7, p0, LSb/S3;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    iget p1, p0, LSb/S3;->f:I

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
    iget-object v4, p0, LSb/S3;->e:Lmh/w;

    .line 18
    .line 19
    iget v7, p0, LSb/S3;->g:I

    .line 20
    .line 21
    iget-object v0, p0, LSb/S3;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LSb/S3;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v2, p0, LSb/S3;->c:Z

    .line 26
    .line 27
    iget-boolean v3, p0, LSb/S3;->d:Z

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, LSb/T3;->a(LO0/i;Ljava/lang/String;ZZLmh/w;Lz0/n;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
