.class public final Lla/a;
.super Lm7/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lla/a$a;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final i:I

.field public final j:Lai/t;


# direct methods
.method public constructor <init>(IIIZ)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, p4, v0}, Lm7/c;-><init>(IIZZ)V

    .line 3
    .line 4
    .line 5
    iput p3, p0, Lla/a;->i:I

    .line 6
    .line 7
    new-instance p1, LBa/J;

    .line 8
    .line 9
    const/16 p2, 0xb

    .line 10
    .line 11
    invoke-direct {p1, p0, p2}, LBa/J;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lla/a;->j:Lai/t;

    .line 19
    .line 20
    return-void
.end method

.method public static e(Lla/a;)Lm7/d;
    .locals 13

    .line 1
    invoke-super {p0}, Lm7/c;->a()Lm7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v2, v0, Lm7/d;->a:I

    .line 6
    .line 7
    new-instance v1, Lm7/d;

    .line 8
    .line 9
    iget v10, p0, Lla/a;->i:I

    .line 10
    .line 11
    iget v3, v0, Lm7/d;->b:I

    .line 12
    .line 13
    iget v4, v0, Lm7/d;->c:I

    .line 14
    .line 15
    iget v5, v0, Lm7/d;->d:I

    .line 16
    .line 17
    iget v6, v0, Lm7/d;->e:I

    .line 18
    .line 19
    iget v7, v0, Lm7/d;->f:I

    .line 20
    .line 21
    iget v8, v0, Lm7/d;->g:I

    .line 22
    .line 23
    iget v9, v0, Lm7/d;->h:I

    .line 24
    .line 25
    iget v11, v0, Lm7/d;->j:I

    .line 26
    .line 27
    iget v12, v0, Lm7/d;->k:I

    .line 28
    .line 29
    invoke-direct/range {v1 .. v12}, Lm7/d;-><init>(IIIIIIIIIII)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method


# virtual methods
.method public final a()Lm7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lla/a;->j:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm7/d;

    .line 8
    .line 9
    return-object p0
.end method
