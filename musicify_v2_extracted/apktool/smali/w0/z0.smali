.class public final synthetic Lw0/z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:I

.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lx0/M;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:I

.field public final synthetic h:Lw0/E0;

.field public final synthetic j:Lx0/T;

.field public final synthetic k:Ljava/util/Locale;

.field public final synthetic l:Lw0/F0;

.field public final synthetic x:LT0/A;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/z0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/z0;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/z0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/z0;->d:Lx0/M;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/z0;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/z0;->f:LH0/h;

    .line 15
    .line 16
    iput p7, p0, Lw0/z0;->g:I

    .line 17
    .line 18
    iput-object p8, p0, Lw0/z0;->h:Lw0/E0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/z0;->j:Lx0/T;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/z0;->k:Ljava/util/Locale;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/z0;->l:Lw0/F0;

    .line 25
    .line 26
    iput-object p12, p0, Lw0/z0;->x:LT0/A;

    .line 27
    .line 28
    iput p13, p0, Lw0/z0;->y:I

    .line 29
    .line 30
    iput p14, p0, Lw0/z0;->H:I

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
    move-object/from16 v12, p1

    .line 4
    .line 5
    check-cast v12, Lz0/n;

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
    iget v1, v0, Lw0/z0;->y:I

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v13

    .line 22
    iget v1, v0, Lw0/z0;->H:I

    .line 23
    .line 24
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 25
    .line 26
    .line 27
    move-result v14

    .line 28
    iget-object v4, v0, Lw0/z0;->e:LH0/h;

    .line 29
    .line 30
    iget-object v5, v0, Lw0/z0;->f:LH0/h;

    .line 31
    .line 32
    iget-object v7, v0, Lw0/z0;->h:Lw0/E0;

    .line 33
    .line 34
    iget-object v8, v0, Lw0/z0;->j:Lx0/T;

    .line 35
    .line 36
    iget-object v10, v0, Lw0/z0;->l:Lw0/F0;

    .line 37
    .line 38
    iget-object v11, v0, Lw0/z0;->x:LT0/A;

    .line 39
    .line 40
    iget-object v1, v0, Lw0/z0;->a:LO0/i;

    .line 41
    .line 42
    move-object v2, v1

    .line 43
    iget-object v1, v0, Lw0/z0;->b:Ljava/lang/Long;

    .line 44
    .line 45
    move-object v3, v2

    .line 46
    iget-object v2, v0, Lw0/z0;->c:Loi/l;

    .line 47
    .line 48
    move-object v6, v3

    .line 49
    iget-object v3, v0, Lw0/z0;->d:Lx0/M;

    .line 50
    .line 51
    move-object v9, v6

    .line 52
    iget v6, v0, Lw0/z0;->g:I

    .line 53
    .line 54
    iget-object v0, v0, Lw0/z0;->k:Ljava/util/Locale;

    .line 55
    .line 56
    move-object v15, v9

    .line 57
    move-object v9, v0

    .line 58
    move-object v0, v15

    .line 59
    invoke-static/range {v0 .. v14}, Lw0/D0;->a(LO0/i;Ljava/lang/Long;Loi/l;Lx0/M;LH0/h;LH0/h;ILw0/E0;Lx0/T;Ljava/util/Locale;Lw0/F0;LT0/A;Lz0/n;II)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object v0
.end method
