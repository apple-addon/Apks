.class public final synthetic Lw0/v5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lw0/B5;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LQ/k;

.field public final synthetic e:LO0/i$a;

.field public final synthetic f:Lw0/u5;

.field public final synthetic g:LV0/f0;

.field public final synthetic h:F

.field public final synthetic j:F

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lw0/B5;ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/v5;->a:Lw0/B5;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/v5;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/v5;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/v5;->d:LQ/k;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/v5;->e:LO0/i$a;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/v5;->f:Lw0/u5;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/v5;->g:LV0/f0;

    .line 17
    .line 18
    iput p8, p0, Lw0/v5;->h:F

    .line 19
    .line 20
    iput p9, p0, Lw0/v5;->j:F

    .line 21
    .line 22
    iput p10, p0, Lw0/v5;->k:I

    .line 23
    .line 24
    iput p11, p0, Lw0/v5;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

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
    iget p1, p0, Lw0/v5;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget v8, p0, Lw0/v5;->j:F

    .line 18
    .line 19
    iget v11, p0, Lw0/v5;->l:I

    .line 20
    .line 21
    iget-object v0, p0, Lw0/v5;->a:Lw0/B5;

    .line 22
    .line 23
    iget-boolean v1, p0, Lw0/v5;->b:Z

    .line 24
    .line 25
    iget-boolean v2, p0, Lw0/v5;->c:Z

    .line 26
    .line 27
    iget-object v3, p0, Lw0/v5;->d:LQ/k;

    .line 28
    .line 29
    iget-object v4, p0, Lw0/v5;->e:LO0/i$a;

    .line 30
    .line 31
    iget-object v5, p0, Lw0/v5;->f:Lw0/u5;

    .line 32
    .line 33
    iget-object v6, p0, Lw0/v5;->g:LV0/f0;

    .line 34
    .line 35
    iget v7, p0, Lw0/v5;->h:F

    .line 36
    .line 37
    invoke-virtual/range {v0 .. v11}, Lw0/B5;->a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
