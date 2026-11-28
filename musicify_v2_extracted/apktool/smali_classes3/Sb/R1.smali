.class public final synthetic LSb/R1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LSb/O1;

.field public final synthetic g:Loi/l;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/R1;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/R1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/R1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/R1;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LSb/R1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/R1;->f:LSb/O1;

    .line 15
    .line 16
    iput-object p7, p0, LSb/R1;->g:Loi/l;

    .line 17
    .line 18
    iput p8, p0, LSb/R1;->h:I

    .line 19
    .line 20
    iput p9, p0, LSb/R1;->j:I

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
    iget p1, p0, LSb/R1;->h:I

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
    iget-object v4, p0, LSb/R1;->e:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v6, p0, LSb/R1;->g:Loi/l;

    .line 20
    .line 21
    iget v9, p0, LSb/R1;->j:I

    .line 22
    .line 23
    iget-object v0, p0, LSb/R1;->a:LO0/i;

    .line 24
    .line 25
    iget-object v1, p0, LSb/R1;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, LSb/R1;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, LSb/R1;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v5, p0, LSb/R1;->f:LSb/O1;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LSb/V1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSb/O1;Loi/l;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
