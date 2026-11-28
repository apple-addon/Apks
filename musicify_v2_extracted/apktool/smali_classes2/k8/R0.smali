.class public final synthetic Lk8/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LU/L;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/concerts/z;

.field public final synthetic d:Lj8/C;

.field public final synthetic e:LSb/B3;

.field public final synthetic f:Lj8/C;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

.field public final synthetic j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

.field public final synthetic k:F

.field public final synthetic l:LN8/q;

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;FLN8/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/R0;->a:LU/L;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/R0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/R0;->c:Lcom/apple/android/music/concerts/z;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/R0;->d:Lj8/C;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/R0;->e:LSb/B3;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/R0;->f:Lj8/C;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/R0;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/R0;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/R0;->j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 21
    .line 22
    iput p10, p0, Lk8/R0;->k:F

    .line 23
    .line 24
    iput-object p11, p0, Lk8/R0;->l:LN8/q;

    .line 25
    .line 26
    iput p12, p0, Lk8/R0;->x:I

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
    iget p1, p0, Lk8/R0;->x:I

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
    iget-object v7, p0, Lk8/R0;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 18
    .line 19
    iget-object v8, p0, Lk8/R0;->j:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 20
    .line 21
    iget v9, p0, Lk8/R0;->k:F

    .line 22
    .line 23
    iget-object v10, p0, Lk8/R0;->l:LN8/q;

    .line 24
    .line 25
    iget-object v0, p0, Lk8/R0;->a:LU/L;

    .line 26
    .line 27
    iget-object v1, p0, Lk8/R0;->b:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v2, p0, Lk8/R0;->c:Lcom/apple/android/music/concerts/z;

    .line 30
    .line 31
    iget-object v3, p0, Lk8/R0;->d:Lj8/C;

    .line 32
    .line 33
    iget-object v4, p0, Lk8/R0;->e:LSb/B3;

    .line 34
    .line 35
    iget-object v5, p0, Lk8/R0;->f:Lj8/C;

    .line 36
    .line 37
    iget-object v6, p0, Lk8/R0;->g:Loi/l;

    .line 38
    .line 39
    invoke-static/range {v0 .. v12}, Lk8/U0;->a(LU/L;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lj8/C;LSb/B3;Lj8/C;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;FLN8/q;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
