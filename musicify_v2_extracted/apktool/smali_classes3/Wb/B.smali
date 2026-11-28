.class public final synthetic LWb/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LWb/A;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LWb/A;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/B;->a:LWb/A;

    .line 5
    .line 6
    iput p2, p0, LWb/B;->b:I

    .line 7
    .line 8
    iput p3, p0, LWb/B;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LWb/B;->a:LWb/A;

    .line 2
    .line 3
    iget-object v1, v0, LWb/A;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    iget v3, p0, LWb/B;->b:I

    .line 10
    .line 11
    if-eq v3, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Lz0/q1;->f(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, v0, LWb/A;->c:Lz0/A0;

    .line 17
    .line 18
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget p0, p0, LWb/B;->c:I

    .line 23
    .line 24
    if-eq p0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lz0/q1;->f(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
