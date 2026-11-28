.class public final synthetic LCk/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LV/v;

.field public final synthetic b:LCk/c0;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Z

.field public final synthetic f:LO0/i;

.field public final synthetic g:LH0/h;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/X;->a:LV/v;

    .line 5
    .line 6
    iput-object p2, p0, LCk/X;->b:LCk/c0;

    .line 7
    .line 8
    iput-object p3, p0, LCk/X;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LCk/X;->d:LO0/i;

    .line 11
    .line 12
    iput-boolean p5, p0, LCk/X;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, LCk/X;->f:LO0/i;

    .line 15
    .line 16
    iput-object p7, p0, LCk/X;->g:LH0/h;

    .line 17
    .line 18
    iput p8, p0, LCk/X;->h:I

    .line 19
    .line 20
    iput p9, p0, LCk/X;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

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
    iget p1, p0, LCk/X;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v6, p0, LCk/X;->g:LH0/h;

    .line 18
    .line 19
    iget v9, p0, LCk/X;->j:I

    .line 20
    .line 21
    iget-object v0, p0, LCk/X;->a:LV/v;

    .line 22
    .line 23
    iget-object v1, p0, LCk/X;->b:LCk/c0;

    .line 24
    .line 25
    iget-object v2, p0, LCk/X;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, p0, LCk/X;->d:LO0/i;

    .line 28
    .line 29
    iget-boolean v4, p0, LCk/X;->e:Z

    .line 30
    .line 31
    iget-object v5, p0, LCk/X;->f:LO0/i;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LCk/Y;->a(LV/v;LCk/c0;Ljava/lang/String;LO0/i;ZLO0/i;LH0/h;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
