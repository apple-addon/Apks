.class public final Lk8/W0$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/W0;->a(Lj8/c;ZFLoi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO1/f;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU/L;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/concerts/z;

.field public final synthetic d:Lj8/C;

.field public final synthetic e:LSb/B3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LSb/B3<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lj8/C;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

.field public final synthetic j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

.field public final synthetic k:LN8/q;


# direct methods
.method public constructor <init>(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/W0$g;->a:LU/L;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/W0$g;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/W0$g;->c:Lcom/apple/android/music/concerts/z;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/W0$g;->d:Lj8/C;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/W0$g;->e:LSb/B3;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/W0$g;->f:Lj8/C;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/W0$g;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/W0$g;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/W0$g;->j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 21
    .line 22
    iput-object p10, p0, Lk8/W0$g;->k:LN8/q;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LO1/f;

    .line 3
    .line 4
    iget v10, v0, LO1/f;->a:F

    .line 5
    .line 6
    move-object/from16 v12, p2

    .line 7
    .line 8
    check-cast v12, Lz0/n;

    .line 9
    .line 10
    move-object/from16 v0, p3

    .line 11
    .line 12
    check-cast v0, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    and-int/lit8 v1, v0, 0x6

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v12, v10}, Lz0/n;->d(F)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v1

    .line 32
    :cond_1
    and-int/lit8 v1, v0, 0x13

    .line 33
    .line 34
    const/16 v2, 0x12

    .line 35
    .line 36
    if-ne v1, v2, :cond_3

    .line 37
    .line 38
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    shl-int/lit8 v0, v0, 0x1b

    .line 50
    .line 51
    const/high16 v1, 0x70000000

    .line 52
    .line 53
    and-int v13, v0, v1

    .line 54
    .line 55
    iget-object v9, p0, Lk8/W0$g;->j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 56
    .line 57
    iget-object v8, p0, Lk8/W0$g;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 58
    .line 59
    iget-object v1, p0, Lk8/W0$g;->a:LU/L;

    .line 60
    .line 61
    iget-object v2, p0, Lk8/W0$g;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v3, p0, Lk8/W0$g;->c:Lcom/apple/android/music/concerts/z;

    .line 64
    .line 65
    iget-object v4, p0, Lk8/W0$g;->d:Lj8/C;

    .line 66
    .line 67
    iget-object v5, p0, Lk8/W0$g;->e:LSb/B3;

    .line 68
    .line 69
    iget-object v6, p0, Lk8/W0$g;->f:Lj8/C;

    .line 70
    .line 71
    iget-object v7, p0, Lk8/W0$g;->g:Loi/l;

    .line 72
    .line 73
    iget-object v11, p0, Lk8/W0$g;->k:LN8/q;

    .line 74
    .line 75
    invoke-static/range {v1 .. v13}, Lk8/U0;->a(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;FLN8/q;Lz0/n;I)V

    .line 76
    .line 77
    .line 78
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
