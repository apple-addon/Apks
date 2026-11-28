.class public final LH/K;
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
.field public final synthetic a:Z

.field public final synthetic b:LO0/i;

.field public final synthetic c:LH/N0;

.field public final synthetic d:LH/P0;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LH0/h;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public constructor <init>(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;II)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LH/K;->a:Z

    .line 2
    .line 3
    iput-object p2, p0, LH/K;->b:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, LH/K;->c:LH/N0;

    .line 6
    .line 7
    iput-object p4, p0, LH/K;->d:LH/P0;

    .line 8
    .line 9
    iput-object p5, p0, LH/K;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LH/K;->f:LH0/h;

    .line 12
    .line 13
    iput p7, p0, LH/K;->g:I

    .line 14
    .line 15
    iput p8, p0, LH/K;->h:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH/K;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v5, p0, LH/K;->f:LH0/h;

    .line 18
    .line 19
    iget-object v3, p0, LH/K;->d:LH/P0;

    .line 20
    .line 21
    iget v8, p0, LH/K;->h:I

    .line 22
    .line 23
    iget-boolean v0, p0, LH/K;->a:Z

    .line 24
    .line 25
    iget-object v1, p0, LH/K;->b:LO0/i;

    .line 26
    .line 27
    iget-object v2, p0, LH/K;->c:LH/N0;

    .line 28
    .line 29
    iget-object v4, p0, LH/K;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LH/S;->f(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
