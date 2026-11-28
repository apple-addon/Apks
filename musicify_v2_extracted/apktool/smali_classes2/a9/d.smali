.class public final synthetic La9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i$a;

.field public final synthetic c:Z

.field public final synthetic d:La9/i;

.field public final synthetic e:La9/i;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i$a;ZLa9/i;La9/i;LH0/h;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/d;->b:LO0/i$a;

    .line 7
    .line 8
    iput-boolean p3, p0, La9/d;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, La9/d;->d:La9/i;

    .line 11
    .line 12
    iput-object p5, p0, La9/d;->e:La9/i;

    .line 13
    .line 14
    iput-object p6, p0, La9/d;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, La9/d;->g:LH0/h;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const p1, 0x1b0001

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    iget-object v6, p0, La9/d;->g:LH0/h;

    .line 17
    .line 18
    iget-object v0, p0, La9/d;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v1, p0, La9/d;->b:LO0/i$a;

    .line 21
    .line 22
    iget-boolean v2, p0, La9/d;->c:Z

    .line 23
    .line 24
    iget-object v3, p0, La9/d;->d:La9/i;

    .line 25
    .line 26
    iget-object v4, p0, La9/d;->e:La9/i;

    .line 27
    .line 28
    iget-object v5, p0, La9/d;->f:LH0/h;

    .line 29
    .line 30
    invoke-static/range {v0 .. v8}, La9/h;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;La9/i;LH0/h;LH0/h;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
