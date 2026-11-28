.class public final synthetic LSb/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Integer;

.field public final synthetic e:LO0/i;

.field public final synthetic f:LV0/f0;

.field public final synthetic g:LS/T0;

.field public final synthetic h:LV0/y;

.field public final synthetic j:LO1/h;

.field public final synthetic k:La0/g;

.field public final synthetic l:LSb/U4;

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/q0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, LSb/q0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/q0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LSb/q0;->d:Ljava/lang/Integer;

    .line 11
    .line 12
    iput-object p5, p0, LSb/q0;->e:LO0/i;

    .line 13
    .line 14
    iput-object p6, p0, LSb/q0;->f:LV0/f0;

    .line 15
    .line 16
    iput-object p7, p0, LSb/q0;->g:LS/T0;

    .line 17
    .line 18
    iput-object p8, p0, LSb/q0;->h:LV0/y;

    .line 19
    .line 20
    iput-object p9, p0, LSb/q0;->j:LO1/h;

    .line 21
    .line 22
    iput-object p10, p0, LSb/q0;->k:La0/g;

    .line 23
    .line 24
    iput-object p11, p0, LSb/q0;->l:LSb/U4;

    .line 25
    .line 26
    iput p13, p0, LSb/q0;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v12

    .line 16
    iget-object v10, p0, LSb/q0;->l:LSb/U4;

    .line 17
    .line 18
    iget v13, p0, LSb/q0;->x:I

    .line 19
    .line 20
    iget-object v0, p0, LSb/q0;->a:Loi/a;

    .line 21
    .line 22
    iget-object v1, p0, LSb/q0;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p0, LSb/q0;->c:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p0, LSb/q0;->d:Ljava/lang/Integer;

    .line 27
    .line 28
    iget-object v4, p0, LSb/q0;->e:LO0/i;

    .line 29
    .line 30
    iget-object v5, p0, LSb/q0;->f:LV0/f0;

    .line 31
    .line 32
    iget-object v6, p0, LSb/q0;->g:LS/T0;

    .line 33
    .line 34
    iget-object v7, p0, LSb/q0;->h:LV0/y;

    .line 35
    .line 36
    iget-object v8, p0, LSb/q0;->j:LO1/h;

    .line 37
    .line 38
    iget-object v9, p0, LSb/q0;->k:La0/g;

    .line 39
    .line 40
    invoke-static/range {v0 .. v13}, LSb/D0;->a(Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LO0/i;LV0/f0;LS/T0;LV0/y;LO1/h;La0/g;LSb/U4;Lz0/n;II)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
