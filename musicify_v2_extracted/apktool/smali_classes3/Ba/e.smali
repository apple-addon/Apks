.class public final synthetic LBa/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LBa/C;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LS/R0;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lb1/d;

.field public final synthetic f:LV0/y;

.field public final synthetic g:Loi/a;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(LBa/C;LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/e;->a:LBa/C;

    .line 5
    .line 6
    iput-object p2, p0, LBa/e;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LBa/e;->c:LS/R0;

    .line 9
    .line 10
    iput-object p4, p0, LBa/e;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LBa/e;->e:Lb1/d;

    .line 13
    .line 14
    iput-object p6, p0, LBa/e;->f:LV0/y;

    .line 15
    .line 16
    iput-object p7, p0, LBa/e;->g:Loi/a;

    .line 17
    .line 18
    iput p8, p0, LBa/e;->h:I

    .line 19
    .line 20
    iput p9, p0, LBa/e;->j:I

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
    iget p1, p0, LBa/e;->h:I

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
    iget-object v6, p0, LBa/e;->g:Loi/a;

    .line 18
    .line 19
    iget v9, p0, LBa/e;->j:I

    .line 20
    .line 21
    iget-object v0, p0, LBa/e;->a:LBa/C;

    .line 22
    .line 23
    iget-object v1, p0, LBa/e;->b:LO0/i;

    .line 24
    .line 25
    iget-object v2, p0, LBa/e;->c:LS/R0;

    .line 26
    .line 27
    iget-object v3, p0, LBa/e;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v4, p0, LBa/e;->e:Lb1/d;

    .line 30
    .line 31
    iget-object v5, p0, LBa/e;->f:LV0/y;

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v9}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
