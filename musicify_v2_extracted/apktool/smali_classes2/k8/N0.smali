.class public final synthetic Lk8/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/time/LocalDateTime;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LV0/y;

.field public final synthetic h:F

.field public final synthetic j:La0/g;

.field public final synthetic k:Z

.field public final synthetic l:Lj7/a;

.field public final synthetic x:I

.field public final synthetic y:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;ZLj7/a;ILoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/N0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/N0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/N0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/N0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/N0;->e:Ljava/time/LocalDateTime;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/N0;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/N0;->g:LV0/y;

    .line 17
    .line 18
    iput p8, p0, Lk8/N0;->h:F

    .line 19
    .line 20
    iput-object p9, p0, Lk8/N0;->j:La0/g;

    .line 21
    .line 22
    iput-boolean p10, p0, Lk8/N0;->k:Z

    .line 23
    .line 24
    iput-object p11, p0, Lk8/N0;->l:Lj7/a;

    .line 25
    .line 26
    iput p12, p0, Lk8/N0;->x:I

    .line 27
    .line 28
    iput-object p13, p0, Lk8/N0;->y:Loi/a;

    .line 29
    .line 30
    iput p14, p0, Lk8/N0;->H:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v1, v0, Lk8/N0;->H:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v14

    .line 22
    iget-object v4, v0, Lk8/N0;->e:Ljava/time/LocalDateTime;

    .line 23
    .line 24
    iget v11, v0, Lk8/N0;->x:I

    .line 25
    .line 26
    iget-object v12, v0, Lk8/N0;->y:Loi/a;

    .line 27
    .line 28
    iget-object v1, v0, Lk8/N0;->a:LO0/i;

    .line 29
    .line 30
    move-object v2, v1

    .line 31
    iget-object v1, v0, Lk8/N0;->b:Ljava/lang/String;

    .line 32
    .line 33
    move-object v3, v2

    .line 34
    iget-object v2, v0, Lk8/N0;->c:Ljava/lang/String;

    .line 35
    .line 36
    move-object v5, v3

    .line 37
    iget-object v3, v0, Lk8/N0;->d:Ljava/lang/String;

    .line 38
    .line 39
    move-object v6, v5

    .line 40
    iget-object v5, v0, Lk8/N0;->f:Ljava/lang/String;

    .line 41
    .line 42
    move-object v7, v6

    .line 43
    iget-object v6, v0, Lk8/N0;->g:LV0/y;

    .line 44
    .line 45
    move-object v8, v7

    .line 46
    iget v7, v0, Lk8/N0;->h:F

    .line 47
    .line 48
    move-object v9, v8

    .line 49
    iget-object v8, v0, Lk8/N0;->j:La0/g;

    .line 50
    .line 51
    move-object v10, v9

    .line 52
    iget-boolean v9, v0, Lk8/N0;->k:Z

    .line 53
    .line 54
    iget-object v0, v0, Lk8/N0;->l:Lj7/a;

    .line 55
    .line 56
    move-object v15, v10

    .line 57
    move-object v10, v0

    .line 58
    move-object v0, v15

    .line 59
    invoke-static/range {v0 .. v14}, Lk8/O0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;LV0/y;FLa0/g;ZLj7/a;ILoi/a;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object v0
.end method
