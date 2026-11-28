.class public final Lo/h$a;
.super LP0/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public b:Z

.field public c:I

.field public final synthetic d:Lo/h;


# direct methods
.method public constructor <init>(Lo/h;)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-direct {p0, v0}, LP0/o;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo/h$a;->d:Lo/h;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lo/h$a;->b:Z

    .line 10
    .line 11
    iput p1, p0, Lo/h$a;->c:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    iget v0, p0, Lo/h$a;->c:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lo/h$a;->c:I

    .line 6
    .line 7
    iget-object v1, p0, Lo/h$a;->d:Lo/h;

    .line 8
    .line 9
    iget-object v2, v1, Lo/h;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v0, v1, Lo/h;->d:LP0/o;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lx2/S;->b()V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    iput v0, p0, Lo/h$a;->c:I

    .line 26
    .line 27
    iput-boolean v0, p0, Lo/h$a;->b:Z

    .line 28
    .line 29
    iput-boolean v0, v1, Lo/h;->e:Z

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo/h$a;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lo/h$a;->b:Z

    .line 8
    .line 9
    iget-object p0, p0, Lo/h$a;->d:Lo/h;

    .line 10
    .line 11
    iget-object p0, p0, Lo/h;->d:LP0/o;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Lx2/S;->d()V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method
