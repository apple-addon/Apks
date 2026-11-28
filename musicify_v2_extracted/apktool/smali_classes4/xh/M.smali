.class public final Lxh/M;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxh/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/Q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lxh/Y<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:LH0/h;

.field public final synthetic l:LH0/h;


# direct methods
.method public constructor <init>(Lxh/Q;Loi/l;FZLV0/f0;JJFFLH0/h;LH0/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/M;->a:Lxh/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/M;->b:Loi/l;

    .line 4
    .line 5
    iput p3, p0, Lxh/M;->c:F

    .line 6
    .line 7
    iput-boolean p4, p0, Lxh/M;->d:Z

    .line 8
    .line 9
    iput-object p5, p0, Lxh/M;->e:LV0/f0;

    .line 10
    .line 11
    iput-wide p6, p0, Lxh/M;->f:J

    .line 12
    .line 13
    iput-wide p8, p0, Lxh/M;->g:J

    .line 14
    .line 15
    iput p10, p0, Lxh/M;->h:F

    .line 16
    .line 17
    iput p11, p0, Lxh/M;->j:F

    .line 18
    .line 19
    iput-object p12, p0, Lxh/M;->k:LH0/h;

    .line 20
    .line 21
    iput-object p13, p0, Lxh/M;->l:LH0/h;

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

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
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v14

    .line 19
    iget-object v11, v0, Lxh/M;->k:LH0/h;

    .line 20
    .line 21
    iget-object v12, v0, Lxh/M;->l:LH0/h;

    .line 22
    .line 23
    iget v9, v0, Lxh/M;->h:F

    .line 24
    .line 25
    iget v10, v0, Lxh/M;->j:F

    .line 26
    .line 27
    iget-object v1, v0, Lxh/M;->a:Lxh/Q;

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    iget-object v1, v0, Lxh/M;->b:Loi/l;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    iget v2, v0, Lxh/M;->c:F

    .line 34
    .line 35
    move-object v4, v3

    .line 36
    iget-boolean v3, v0, Lxh/M;->d:Z

    .line 37
    .line 38
    move-object v5, v4

    .line 39
    iget-object v4, v0, Lxh/M;->e:LV0/f0;

    .line 40
    .line 41
    move-object v7, v5

    .line 42
    iget-wide v5, v0, Lxh/M;->f:J

    .line 43
    .line 44
    move-object v8, v1

    .line 45
    iget-wide v0, v0, Lxh/M;->g:J

    .line 46
    .line 47
    move-wide v15, v0

    .line 48
    move-object v0, v7

    .line 49
    move-object v1, v8

    .line 50
    move-wide v7, v15

    .line 51
    invoke-static/range {v0 .. v14}, Lxh/N;->c(Lxh/Q;Loi/l;FZLV0/f0;JJFFLH0/h;LH0/h;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object v0
.end method
