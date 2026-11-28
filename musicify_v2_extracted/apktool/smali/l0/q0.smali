.class public final synthetic Ll0/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ll0/q0;->a:I

    .line 5
    .line 6
    iput p2, p0, Ll0/q0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lk0/a;

    .line 2
    .line 3
    iget-object v0, p1, Lk0/a;->e:Lz1/W;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lk0/a;->e(Lz1/W;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p1, Lk0/a;->b:Ll0/E0;

    .line 12
    .line 13
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget v3, p0, Ll0/q0;->a:I

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-static {v3, v4, v2}, Lui/j;->h(III)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget p0, p0, Ll0/q0;->b:I

    .line 29
    .line 30
    invoke-static {p0, v4, v0}, Lui/j;->h(III)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eq v2, p0, :cond_2

    .line 35
    .line 36
    if-ge v2, p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1, v1, v2, p0}, Lk0/a;->d(Ljava/util/ArrayList;II)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p1, v1, p0, v2}, Lk0/a;->d(Ljava/util/ArrayList;II)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
