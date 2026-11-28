.class public final synthetic LSb/s3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/a;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Z

.field public final synthetic e:J

.field public final synthetic f:LSb/u3;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/a;LO0/i;ZJLSb/u3;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/s3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LSb/s3;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/s3;->c:LO0/i;

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/s3;->d:Z

    .line 11
    .line 12
    iput-wide p5, p0, LSb/s3;->e:J

    .line 13
    .line 14
    iput-object p7, p0, LSb/s3;->f:LSb/u3;

    .line 15
    .line 16
    iput p8, p0, LSb/s3;->g:I

    .line 17
    .line 18
    iput p9, p0, LSb/s3;->h:I

    .line 19
    .line 20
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
    iget p1, p0, LSb/s3;->g:I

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
    iget-object v6, p0, LSb/s3;->f:LSb/u3;

    .line 18
    .line 19
    iget v9, p0, LSb/s3;->h:I

    .line 20
    .line 21
    iget-object v0, p0, LSb/s3;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p0, LSb/s3;->b:Loi/a;

    .line 24
    .line 25
    iget-object v2, p0, LSb/s3;->c:LO0/i;

    .line 26
    .line 27
    iget-boolean v3, p0, LSb/s3;->d:Z

    .line 28
    .line 29
    iget-wide v4, p0, LSb/s3;->e:J

    .line 30
    .line 31
    invoke-static/range {v0 .. v9}, LSb/t3;->a(Ljava/lang/String;Loi/a;LO0/i;ZJLSb/u3;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
