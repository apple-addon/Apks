.class public final synthetic LSb/h3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lw0/M4;

.field public final synthetic c:LO0/i$a;

.field public final synthetic d:Lw0/r4;

.field public final synthetic e:Z

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(FLw0/M4;LO0/i$a;Lw0/r4;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/h3;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/h3;->b:Lw0/M4;

    .line 7
    .line 8
    iput-object p3, p0, LSb/h3;->c:LO0/i$a;

    .line 9
    .line 10
    iput-object p4, p0, LSb/h3;->d:Lw0/r4;

    .line 11
    .line 12
    iput-boolean p5, p0, LSb/h3;->e:Z

    .line 13
    .line 14
    iput p6, p0, LSb/h3;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LSb/h3;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v3, p0, LSb/h3;->d:Lw0/r4;

    .line 18
    .line 19
    iget-boolean v4, p0, LSb/h3;->e:Z

    .line 20
    .line 21
    iget v0, p0, LSb/h3;->a:F

    .line 22
    .line 23
    iget-object v1, p0, LSb/h3;->b:Lw0/M4;

    .line 24
    .line 25
    iget-object v2, p0, LSb/h3;->c:LO0/i$a;

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, LSb/i3;->a(FLw0/M4;LO0/i$a;Lw0/r4;ZLz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
