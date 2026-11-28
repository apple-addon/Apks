.class public final synthetic Lv7/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lv7/F;

.field public final synthetic c:Z

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LH0/h;

.field public final synthetic j:Loi/a;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lv7/F;ZLH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/y;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/y;->b:Lv7/F;

    .line 7
    .line 8
    iput-boolean p3, p0, Lv7/y;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lv7/y;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lv7/y;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lv7/y;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lv7/y;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lv7/y;->h:LH0/h;

    .line 19
    .line 20
    iput-object p9, p0, Lv7/y;->j:Loi/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const p1, 0x36c01

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v10

    .line 16
    iget-object v1, p0, Lv7/y;->b:Lv7/F;

    .line 17
    .line 18
    iget-object v3, p0, Lv7/y;->d:LH0/h;

    .line 19
    .line 20
    iget-object v4, p0, Lv7/y;->e:LH0/h;

    .line 21
    .line 22
    iget-object v7, p0, Lv7/y;->h:LH0/h;

    .line 23
    .line 24
    iget-object v8, p0, Lv7/y;->j:Loi/a;

    .line 25
    .line 26
    iget-object v0, p0, Lv7/y;->a:LO0/i;

    .line 27
    .line 28
    iget-boolean v2, p0, Lv7/y;->c:Z

    .line 29
    .line 30
    iget-object v5, p0, Lv7/y;->f:LH0/h;

    .line 31
    .line 32
    iget-object v6, p0, Lv7/y;->g:LH0/h;

    .line 33
    .line 34
    invoke-static/range {v0 .. v10}, Lv7/E;->a(LO0/i;Lv7/F;ZLH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
