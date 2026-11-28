.class public final synthetic LSb/R4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Loi/a;

.field public final synthetic j:LH0/h;

.field public final synthetic k:LH0/h;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/R4;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/R4;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/R4;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, LSb/R4;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, LSb/R4;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, LSb/R4;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, LSb/R4;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, LSb/R4;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, LSb/R4;->j:LH0/h;

    .line 21
    .line 22
    iput-object p10, p0, LSb/R4;->k:LH0/h;

    .line 23
    .line 24
    iput p11, p0, LSb/R4;->l:I

    .line 25
    .line 26
    iput p12, p0, LSb/R4;->x:I

    .line 27
    .line 28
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
    iget p1, p0, LSb/R4;->l:I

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
    iget-object v9, p0, LSb/R4;->k:LH0/h;

    .line 18
    .line 19
    iget v12, p0, LSb/R4;->x:I

    .line 20
    .line 21
    iget-object v0, p0, LSb/R4;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LSb/R4;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, LSb/R4;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-boolean v3, p0, LSb/R4;->d:Z

    .line 28
    .line 29
    iget-boolean v4, p0, LSb/R4;->e:Z

    .line 30
    .line 31
    iget-boolean v5, p0, LSb/R4;->f:Z

    .line 32
    .line 33
    iget-boolean v6, p0, LSb/R4;->g:Z

    .line 34
    .line 35
    iget-object v7, p0, LSb/R4;->h:Loi/a;

    .line 36
    .line 37
    iget-object v8, p0, LSb/R4;->j:LH0/h;

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
