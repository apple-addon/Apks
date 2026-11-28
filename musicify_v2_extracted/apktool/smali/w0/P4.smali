.class public final synthetic Lw0/P4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/W4;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LH0/h;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lw0/W4;LO0/i;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/P4;->a:Lw0/W4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/P4;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/P4;->c:LH0/h;

    .line 9
    .line 10
    iput p4, p0, Lw0/P4;->d:I

    .line 11
    .line 12
    iput p5, p0, Lw0/P4;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/P4;->d:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-object v2, p0, Lw0/P4;->c:LH0/h;

    .line 18
    .line 19
    iget v5, p0, Lw0/P4;->e:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/P4;->a:Lw0/W4;

    .line 22
    .line 23
    iget-object v1, p0, Lw0/P4;->b:LO0/i;

    .line 24
    .line 25
    invoke-static/range {v0 .. v5}, Lw0/T4;->b(Lw0/W4;LO0/i;LH0/h;Lz0/n;II)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
