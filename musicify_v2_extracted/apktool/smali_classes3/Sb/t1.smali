.class public final synthetic LSb/t1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/a;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Ljava/lang/Integer;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:Lg8/a;

.field public final synthetic h:Z

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/t1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LSb/t1;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/t1;->c:LO0/i;

    .line 9
    .line 10
    iput-object p4, p0, LSb/t1;->d:Ljava/lang/Integer;

    .line 11
    .line 12
    iput-wide p5, p0, LSb/t1;->e:J

    .line 13
    .line 14
    iput-wide p7, p0, LSb/t1;->f:J

    .line 15
    .line 16
    iput-object p9, p0, LSb/t1;->g:Lg8/a;

    .line 17
    .line 18
    iput-boolean p10, p0, LSb/t1;->h:Z

    .line 19
    .line 20
    iput p11, p0, LSb/t1;->j:I

    .line 21
    .line 22
    iput p12, p0, LSb/t1;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LSb/t1;->j:I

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
    iget-boolean v9, p0, LSb/t1;->h:Z

    .line 18
    .line 19
    iget v12, p0, LSb/t1;->k:I

    .line 20
    .line 21
    iget-object v0, p0, LSb/t1;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p0, LSb/t1;->b:Loi/a;

    .line 24
    .line 25
    iget-object v2, p0, LSb/t1;->c:LO0/i;

    .line 26
    .line 27
    iget-object v3, p0, LSb/t1;->d:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-wide v4, p0, LSb/t1;->e:J

    .line 30
    .line 31
    iget-wide v6, p0, LSb/t1;->f:J

    .line 32
    .line 33
    iget-object v8, p0, LSb/t1;->g:Lg8/a;

    .line 34
    .line 35
    invoke-static/range {v0 .. v12}, LSb/u1;->a(Ljava/lang/String;Loi/a;LO0/i;Ljava/lang/Integer;JJLg8/a;ZLz0/n;II)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
