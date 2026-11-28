.class public final synthetic LVb/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LV0/y;

.field public final synthetic f:F

.field public final synthetic g:Lj7/a;

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZIZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/x;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LVb/x;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LVb/x;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LVb/x;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LVb/x;->e:LV0/y;

    .line 13
    .line 14
    iput p6, p0, LVb/x;->f:F

    .line 15
    .line 16
    iput-object p7, p0, LVb/x;->g:Lj7/a;

    .line 17
    .line 18
    iput-boolean p8, p0, LVb/x;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, LVb/x;->j:Z

    .line 21
    .line 22
    iput p10, p0, LVb/x;->k:I

    .line 23
    .line 24
    iput-boolean p11, p0, LVb/x;->l:Z

    .line 25
    .line 26
    iput p12, p0, LVb/x;->x:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LVb/x;->x:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v12

    .line 17
    iget v9, p0, LVb/x;->k:I

    .line 18
    .line 19
    iget-boolean v10, p0, LVb/x;->l:Z

    .line 20
    .line 21
    iget-object v0, p0, LVb/x;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LVb/x;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, LVb/x;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, p0, LVb/x;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v4, p0, LVb/x;->e:LV0/y;

    .line 30
    .line 31
    iget v5, p0, LVb/x;->f:F

    .line 32
    .line 33
    iget-object v6, p0, LVb/x;->g:Lj7/a;

    .line 34
    .line 35
    iget-boolean v7, p0, LVb/x;->h:Z

    .line 36
    .line 37
    iget-boolean v8, p0, LVb/x;->j:Z

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, LVb/y;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV0/y;FLj7/a;ZZIZLz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
