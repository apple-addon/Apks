.class public final synthetic LSb/C3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LW8/c;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/q;

.field public final synthetic g:Loi/p;

.field public final synthetic h:LS/T0;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/C3;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/C3;->b:LW8/c;

    .line 7
    .line 8
    iput-object p3, p0, LSb/C3;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LSb/C3;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LSb/C3;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, LSb/C3;->f:Loi/q;

    .line 15
    .line 16
    iput-object p7, p0, LSb/C3;->g:Loi/p;

    .line 17
    .line 18
    iput-object p8, p0, LSb/C3;->h:LS/T0;

    .line 19
    .line 20
    iput p10, p0, LSb/C3;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v9

    .line 14
    iget-object v1, p0, LSb/C3;->b:LW8/c;

    .line 15
    .line 16
    iget-object v7, p0, LSb/C3;->h:LS/T0;

    .line 17
    .line 18
    iget v10, p0, LSb/C3;->j:I

    .line 19
    .line 20
    iget-object v0, p0, LSb/C3;->a:LO0/i;

    .line 21
    .line 22
    iget-object v2, p0, LSb/C3;->c:Ljava/util/List;

    .line 23
    .line 24
    iget-object v3, p0, LSb/C3;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, LSb/C3;->e:Loi/l;

    .line 27
    .line 28
    iget-object v5, p0, LSb/C3;->f:Loi/q;

    .line 29
    .line 30
    iget-object v6, p0, LSb/C3;->g:Loi/p;

    .line 31
    .line 32
    invoke-static/range {v0 .. v10}, LSb/E3;->a(LO0/i;LW8/c;Ljava/util/List;Ljava/lang/String;Loi/l;Loi/q;Loi/p;LS/T0;Lz0/n;II)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
