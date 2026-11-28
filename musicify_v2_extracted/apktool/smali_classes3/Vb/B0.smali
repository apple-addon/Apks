.class public final synthetic LVb/B0;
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

.field public final synthetic f:LV0/y;

.field public final synthetic g:F

.field public final synthetic h:Lj7/a;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:I

.field public final synthetic x:Loi/a;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZILoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/B0;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LVb/B0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LVb/B0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LVb/B0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LVb/B0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LVb/B0;->f:LV0/y;

    .line 15
    .line 16
    iput p7, p0, LVb/B0;->g:F

    .line 17
    .line 18
    iput-object p8, p0, LVb/B0;->h:Lj7/a;

    .line 19
    .line 20
    iput-boolean p9, p0, LVb/B0;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, LVb/B0;->k:Z

    .line 23
    .line 24
    iput p11, p0, LVb/B0;->l:I

    .line 25
    .line 26
    iput-object p12, p0, LVb/B0;->x:Loi/a;

    .line 27
    .line 28
    iput p13, p0, LVb/B0;->y:I

    .line 29
    .line 30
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
    iget v0, p0, LVb/B0;->y:I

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
    iget v10, p0, LVb/B0;->l:I

    .line 20
    .line 21
    iget-object v11, p0, LVb/B0;->x:Loi/a;

    .line 22
    .line 23
    iget-object v0, p0, LVb/B0;->a:LO0/i;

    .line 24
    .line 25
    iget-object v1, p0, LVb/B0;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, LVb/B0;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, LVb/B0;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v4, p0, LVb/B0;->e:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v5, p0, LVb/B0;->f:LV0/y;

    .line 34
    .line 35
    iget v6, p0, LVb/B0;->g:F

    .line 36
    .line 37
    iget-object v7, p0, LVb/B0;->h:Lj7/a;

    .line 38
    .line 39
    iget-boolean v8, p0, LVb/B0;->j:Z

    .line 40
    .line 41
    iget-boolean v9, p0, LVb/B0;->k:Z

    .line 42
    .line 43
    invoke-static/range {v0 .. v13}, LVb/C0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZILoi/a;Lz0/n;I)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
