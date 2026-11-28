.class public final Lk8/N1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lj8/C;

.field public final synthetic d:Lj8/x;

.field public final synthetic e:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic g:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LU0/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lj8/x;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            "Lj8/x;",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "LU0/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/N1;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/N1;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/N1;->c:Lj8/C;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/N1;->d:Lj8/x;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/N1;->e:Ljava/util/Set;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/N1;->f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/N1;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/N1;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/N1;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lk8/N1;->k:Loi/a;

    .line 23
    .line 24
    iput-object p11, p0, Lk8/N1;->l:Lz0/t0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU/d;

    .line 3
    .line 4
    move-object/from16 v12, p2

    .line 5
    .line 6
    check-cast v12, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-string v2, "$this$item"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit8 v0, v1, 0x11

    .line 22
    .line 23
    const/16 v1, 0x10

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v12}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    const v0, 0x5bd0704d

    .line 39
    .line 40
    .line 41
    invoke-interface {v12, v0}, Lz0/n;->P(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v12}, Lz0/n;->A()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 49
    .line 50
    if-ne v0, v1, :cond_2

    .line 51
    .line 52
    new-instance v0, LVb/b0;

    .line 53
    .line 54
    iget-object v1, p0, Lk8/N1;->l:Lz0/t0;

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    invoke-direct {v0, v1, v2}, LVb/b0;-><init>(Lz0/t0;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v12, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    move-object v11, v0

    .line 64
    check-cast v11, Loi/l;

    .line 65
    .line 66
    invoke-interface {v12}, Lz0/n;->J()V

    .line 67
    .line 68
    .line 69
    iget-object v8, p0, Lk8/N1;->h:Loi/a;

    .line 70
    .line 71
    const/4 v13, 0x0

    .line 72
    iget-object v1, p0, Lk8/N1;->a:Loi/l;

    .line 73
    .line 74
    iget-object v2, p0, Lk8/N1;->b:Loi/l;

    .line 75
    .line 76
    iget-object v3, p0, Lk8/N1;->c:Lj8/C;

    .line 77
    .line 78
    iget-object v4, p0, Lk8/N1;->d:Lj8/x;

    .line 79
    .line 80
    iget-object v5, p0, Lk8/N1;->e:Ljava/util/Set;

    .line 81
    .line 82
    iget-object v6, p0, Lk8/N1;->f:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    iget-object v7, p0, Lk8/N1;->g:Lz0/t0;

    .line 85
    .line 86
    iget-object v9, p0, Lk8/N1;->j:Loi/a;

    .line 87
    .line 88
    iget-object v10, p0, Lk8/N1;->k:Loi/a;

    .line 89
    .line 90
    invoke-static/range {v1 .. v13}, Lk8/z0;->a(Loi/l;Loi/l;Lj8/C;Lj8/x;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
