.class public final synthetic Lb0/c1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ll0/o;


# instance fields
.field public final synthetic a:Lb0/f1;


# direct methods
.method public synthetic constructor <init>(Lb0/f1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/c1;->a:Lb0/f1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)I
    .locals 1

    .line 1
    iget-object p0, p0, Lb0/c1;->a:Lb0/f1;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/f1;->b:Lb0/b1;

    .line 4
    .line 5
    iget-object v0, v0, Lb0/b1;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lz0/A0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return p2

    .line 16
    :cond_0
    iget-object p0, p0, Lb0/f1;->a:Lz0/t0;

    .line 17
    .line 18
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/Character;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Character;->charValue()C

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method
