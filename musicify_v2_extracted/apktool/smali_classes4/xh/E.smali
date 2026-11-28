.class public final Lxh/E;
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;JJI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/E;->a:LO0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/E;->b:LH0/h;

    .line 4
    .line 5
    iput-object p3, p0, Lxh/E;->c:LH0/h;

    .line 6
    .line 7
    iput-object p4, p0, Lxh/E;->d:LH0/h;

    .line 8
    .line 9
    iput-object p5, p0, Lxh/E;->e:LH0/h;

    .line 10
    .line 11
    iput-object p6, p0, Lxh/E;->f:Loi/a;

    .line 12
    .line 13
    iput-wide p7, p0, Lxh/E;->g:J

    .line 14
    .line 15
    iput-wide p9, p0, Lxh/E;->h:J

    .line 16
    .line 17
    iput p11, p0, Lxh/E;->j:I

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lxh/E;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v2, p0, Lxh/E;->c:LH0/h;

    .line 18
    .line 19
    iget-object v3, p0, Lxh/E;->d:LH0/h;

    .line 20
    .line 21
    iget-object v4, p0, Lxh/E;->e:LH0/h;

    .line 22
    .line 23
    iget-object v5, p0, Lxh/E;->f:Loi/a;

    .line 24
    .line 25
    iget-object v0, p0, Lxh/E;->a:LO0/i;

    .line 26
    .line 27
    iget-object v1, p0, Lxh/E;->b:LH0/h;

    .line 28
    .line 29
    iget-wide v6, p0, Lxh/E;->g:J

    .line 30
    .line 31
    iget-wide v8, p0, Lxh/E;->h:J

    .line 32
    .line 33
    invoke-static/range {v0 .. v11}, Lxh/N;->b(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;JJLz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
