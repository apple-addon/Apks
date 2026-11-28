.class public final synthetic LSb/p4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:F

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:I

.field public final synthetic g:Loi/l;

.field public final synthetic h:LSb/n4;

.field public final synthetic j:LH0/h;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(IZFLjava/util/List;Ljava/util/List;ILoi/l;LSb/n4;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/p4;->a:I

    .line 5
    .line 6
    iput-boolean p2, p0, LSb/p4;->b:Z

    .line 7
    .line 8
    iput p3, p0, LSb/p4;->c:F

    .line 9
    .line 10
    iput-object p4, p0, LSb/p4;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LSb/p4;->e:Ljava/util/List;

    .line 13
    .line 14
    iput p6, p0, LSb/p4;->f:I

    .line 15
    .line 16
    iput-object p7, p0, LSb/p4;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, LSb/p4;->h:LSb/n4;

    .line 19
    .line 20
    iput-object p9, p0, LSb/p4;->j:LH0/h;

    .line 21
    .line 22
    iput p10, p0, LSb/p4;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LSb/p4;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget-object v3, p0, LSb/p4;->d:Ljava/util/List;

    .line 18
    .line 19
    iget-object v4, p0, LSb/p4;->e:Ljava/util/List;

    .line 20
    .line 21
    iget-object v8, p0, LSb/p4;->j:LH0/h;

    .line 22
    .line 23
    iget v0, p0, LSb/p4;->a:I

    .line 24
    .line 25
    iget-boolean v1, p0, LSb/p4;->b:Z

    .line 26
    .line 27
    iget v2, p0, LSb/p4;->c:F

    .line 28
    .line 29
    iget v5, p0, LSb/p4;->f:I

    .line 30
    .line 31
    iget-object v6, p0, LSb/p4;->g:Loi/l;

    .line 32
    .line 33
    iget-object v7, p0, LSb/p4;->h:LSb/n4;

    .line 34
    .line 35
    invoke-static/range {v0 .. v10}, LSb/B4;->a(IZFLjava/util/List;Ljava/util/List;ILoi/l;LSb/n4;LH0/h;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
