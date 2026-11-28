.class public final synthetic LVa/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LTa/f;

.field public final synthetic c:Lkotlin/Pair;

.field public final synthetic d:J

.field public final synthetic e:F

.field public final synthetic f:LV0/j0;

.field public final synthetic g:LV0/n;

.field public final synthetic h:LI/c;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(FLTa/f;Lkotlin/Pair;JFLV0/j0;LV0/n;LI/c;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/h;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LVa/h;->b:LTa/f;

    .line 7
    .line 8
    iput-object p3, p0, LVa/h;->c:Lkotlin/Pair;

    .line 9
    .line 10
    iput-wide p4, p0, LVa/h;->d:J

    .line 11
    .line 12
    iput p6, p0, LVa/h;->e:F

    .line 13
    .line 14
    iput-object p7, p0, LVa/h;->f:LV0/j0;

    .line 15
    .line 16
    iput-object p8, p0, LVa/h;->g:LV0/n;

    .line 17
    .line 18
    iput-object p9, p0, LVa/h;->h:LI/c;

    .line 19
    .line 20
    iput p10, p0, LVa/h;->j:I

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
    iget p1, p0, LVa/h;->j:I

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
    iget-object v2, p0, LVa/h;->c:Lkotlin/Pair;

    .line 18
    .line 19
    iget-object v6, p0, LVa/h;->f:LV0/j0;

    .line 20
    .line 21
    iget-object v7, p0, LVa/h;->g:LV0/n;

    .line 22
    .line 23
    iget-object v8, p0, LVa/h;->h:LI/c;

    .line 24
    .line 25
    iget v0, p0, LVa/h;->a:F

    .line 26
    .line 27
    iget-object v1, p0, LVa/h;->b:LTa/f;

    .line 28
    .line 29
    iget-wide v3, p0, LVa/h;->d:J

    .line 30
    .line 31
    iget v5, p0, LVa/h;->e:F

    .line 32
    .line 33
    invoke-static/range {v0 .. v10}, LVa/k;->b(FLTa/f;Lkotlin/Pair;JFLV0/j0;LV0/n;LI/c;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
