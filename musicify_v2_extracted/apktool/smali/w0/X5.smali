.class public final synthetic Lw0/X5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/d6;

.field public final synthetic b:LH0/h;

.field public final synthetic c:Lw0/i6;

.field public final synthetic d:LO0/i$a;

.field public final synthetic e:Z

.field public final synthetic f:LH0/h;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lw0/d6;LH0/h;Lw0/i6;LO0/i$a;ZLH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/X5;->a:Lw0/d6;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/X5;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/X5;->c:Lw0/i6;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/X5;->d:LO0/i$a;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/X5;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/X5;->f:LH0/h;

    .line 15
    .line 16
    iput p7, p0, Lw0/X5;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/X5;->g:I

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
    iget-object v1, p0, Lw0/X5;->b:LH0/h;

    .line 18
    .line 19
    iget-object v5, p0, Lw0/X5;->f:LH0/h;

    .line 20
    .line 21
    iget-object v0, p0, Lw0/X5;->a:Lw0/d6;

    .line 22
    .line 23
    iget-object v2, p0, Lw0/X5;->c:Lw0/i6;

    .line 24
    .line 25
    iget-object v3, p0, Lw0/X5;->d:LO0/i$a;

    .line 26
    .line 27
    iget-boolean v4, p0, Lw0/X5;->e:Z

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, Lw0/c6;->b(Lw0/d6;LH0/h;Lw0/i6;LO0/i$a;ZLH0/h;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
