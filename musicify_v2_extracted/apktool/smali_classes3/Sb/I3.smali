.class public final synthetic LSb/I3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Loi/q;

.field public final synthetic h:Loi/p;

.field public final synthetic j:Z

.field public final synthetic k:LS/T0;

.field public final synthetic l:I

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/I3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/I3;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LSb/I3;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, LSb/I3;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, LSb/I3;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, LSb/I3;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, LSb/I3;->g:Loi/q;

    .line 17
    .line 18
    iput-object p8, p0, LSb/I3;->h:Loi/p;

    .line 19
    .line 20
    iput-boolean p9, p0, LSb/I3;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, LSb/I3;->k:LS/T0;

    .line 23
    .line 24
    iput p11, p0, LSb/I3;->l:I

    .line 25
    .line 26
    iput p12, p0, LSb/I3;->x:I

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
    iget p1, p0, LSb/I3;->l:I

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
    iget-object v9, p0, LSb/I3;->k:LS/T0;

    .line 18
    .line 19
    iget v12, p0, LSb/I3;->x:I

    .line 20
    .line 21
    iget-object v0, p0, LSb/I3;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LSb/I3;->b:Ljava/util/List;

    .line 24
    .line 25
    iget-object v2, p0, LSb/I3;->c:Loi/l;

    .line 26
    .line 27
    iget-object v3, p0, LSb/I3;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-boolean v4, p0, LSb/I3;->e:Z

    .line 30
    .line 31
    iget-boolean v5, p0, LSb/I3;->f:Z

    .line 32
    .line 33
    iget-object v6, p0, LSb/I3;->g:Loi/q;

    .line 34
    .line 35
    iget-object v7, p0, LSb/I3;->h:Loi/p;

    .line 36
    .line 37
    iget-boolean v8, p0, LSb/I3;->j:Z

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, LSb/K3;->a(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
