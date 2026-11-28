.class public final synthetic Lk8/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Z

.field public final synthetic d:Loi/a;

.field public final synthetic e:LO1/f;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(LH0/h;Loi/a;ZLoi/a;LO1/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/F0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/F0;->b:Loi/a;

    .line 7
    .line 8
    iput-boolean p3, p0, Lk8/F0;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lk8/F0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/F0;->e:LO1/f;

    .line 13
    .line 14
    iput p6, p0, Lk8/F0;->f:I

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
    iget p1, p0, Lk8/F0;->f:I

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
    iget-object v0, p0, Lk8/F0;->a:LH0/h;

    .line 18
    .line 19
    iget-object v3, p0, Lk8/F0;->d:Loi/a;

    .line 20
    .line 21
    iget-object v4, p0, Lk8/F0;->e:LO1/f;

    .line 22
    .line 23
    iget-object v1, p0, Lk8/F0;->b:Loi/a;

    .line 24
    .line 25
    iget-boolean v2, p0, Lk8/F0;->c:Z

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, Lk8/G0;->a(LH0/h;Loi/a;ZLoi/a;LO1/f;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
