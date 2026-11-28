.class public final synthetic Lv7/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LB7/a;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:Loi/a;

.field public final synthetic g:Lmh/w;

.field public final synthetic h:Z

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;LB7/a;FFJLoi/a;Lmh/w;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/i;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/i;->b:LB7/a;

    .line 7
    .line 8
    iput p3, p0, Lv7/i;->c:F

    .line 9
    .line 10
    iput p4, p0, Lv7/i;->d:F

    .line 11
    .line 12
    iput-wide p5, p0, Lv7/i;->e:J

    .line 13
    .line 14
    iput-object p7, p0, Lv7/i;->f:Loi/a;

    .line 15
    .line 16
    iput-object p8, p0, Lv7/i;->g:Lmh/w;

    .line 17
    .line 18
    iput-boolean p9, p0, Lv7/i;->h:Z

    .line 19
    .line 20
    iput-object p10, p0, Lv7/i;->j:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p11, p0, Lv7/i;->k:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p12, p0, Lv7/i;->l:Ljava/lang/String;

    .line 25
    .line 26
    iput p13, p0, Lv7/i;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v12, p1

    .line 2
    check-cast v12, Lz0/n;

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
    iget v0, p0, Lv7/i;->x:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v13

    .line 19
    iget-object v1, p0, Lv7/i;->b:LB7/a;

    .line 20
    .line 21
    iget-object v7, p0, Lv7/i;->g:Lmh/w;

    .line 22
    .line 23
    iget-object v10, p0, Lv7/i;->k:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, p0, Lv7/i;->l:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v0, p0, Lv7/i;->a:LO0/i;

    .line 28
    .line 29
    iget v2, p0, Lv7/i;->c:F

    .line 30
    .line 31
    iget v3, p0, Lv7/i;->d:F

    .line 32
    .line 33
    iget-wide v4, p0, Lv7/i;->e:J

    .line 34
    .line 35
    iget-object v6, p0, Lv7/i;->f:Loi/a;

    .line 36
    .line 37
    iget-boolean v8, p0, Lv7/i;->h:Z

    .line 38
    .line 39
    iget-object v9, p0, Lv7/i;->j:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static/range {v0 .. v13}, Lv7/p;->f(LO0/i;LB7/a;FFJLoi/a;Lmh/w;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
