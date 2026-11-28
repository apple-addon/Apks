.class public final synthetic LSb/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(IILO0/i;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LSb/X0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, LSb/X0;->b:LO0/i;

    .line 7
    .line 8
    iput-object p5, p0, LSb/X0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p1, p0, LSb/X0;->d:I

    .line 11
    .line 12
    iput p2, p0, LSb/X0;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    iget p1, p0, LSb/X0;->d:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v4, p0, LSb/X0;->c:Ljava/lang/String;

    .line 18
    .line 19
    iget v1, p0, LSb/X0;->e:I

    .line 20
    .line 21
    iget-object v3, p0, LSb/X0;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v2, p0, LSb/X0;->b:LO0/i;

    .line 24
    .line 25
    invoke-static/range {v0 .. v5}, LSb/Z0;->b(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
