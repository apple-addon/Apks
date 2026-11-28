.class public final synthetic La9/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:Z

.field public final synthetic d:La9/i;

.field public final synthetic e:LH0/h;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/k;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/k;->b:LO0/i$a;

    .line 7
    .line 8
    iput-boolean p3, p0, La9/k;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, La9/k;->d:La9/i;

    .line 11
    .line 12
    iput-object p5, p0, La9/k;->e:LH0/h;

    .line 13
    .line 14
    iput p7, p0, La9/k;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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
    const p1, 0x30001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    iget-object v4, p0, La9/k;->e:LH0/h;

    .line 17
    .line 18
    iget v7, p0, La9/k;->f:I

    .line 19
    .line 20
    iget-object v0, p0, La9/k;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, La9/k;->b:LO0/i$a;

    .line 23
    .line 24
    iget-boolean v2, p0, La9/k;->c:Z

    .line 25
    .line 26
    iget-object v3, p0, La9/k;->d:La9/i;

    .line 27
    .line 28
    invoke-static/range {v0 .. v7}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
