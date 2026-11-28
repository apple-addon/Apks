.class public LB8/h;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:LC8/a;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public h(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LC8/a;

    .line 2
    .line 3
    invoke-direct {v0}, LC8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LB8/h;->b:LC8/a;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 9
    .line 10
    .line 11
    sget-object v0, Le8/a;->d:Le8/a;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, LB8/h;->c:I

    .line 21
    .line 22
    return-void
.end method

.method public i()LC8/a;
    .locals 1

    .line 1
    iget-object v0, p0, LB8/h;->b:LC8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, LB8/h;->c:I

    .line 2
    .line 3
    return v0
.end method
