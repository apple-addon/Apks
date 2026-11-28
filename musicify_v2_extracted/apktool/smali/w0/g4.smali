.class public final synthetic Lw0/g4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Lw0/o4;

.field public final synthetic e:Loi/l;


# direct methods
.method public synthetic constructor <init>(ZLoi/a;Loi/a;Lw0/o4;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/g4;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/g4;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/g4;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/g4;->d:Lw0/o4;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/g4;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lw0/n4;

    .line 2
    .line 3
    iget-object v4, p0, Lw0/g4;->d:Lw0/o4;

    .line 4
    .line 5
    iget-object v5, p0, Lw0/g4;->e:Loi/l;

    .line 6
    .line 7
    iget-boolean v1, p0, Lw0/g4;->a:Z

    .line 8
    .line 9
    iget-object v2, p0, Lw0/g4;->b:Loi/a;

    .line 10
    .line 11
    iget-object v3, p0, Lw0/g4;->c:Loi/a;

    .line 12
    .line 13
    invoke-direct/range {v0 .. v5}, Lw0/n4;-><init>(ZLoi/a;Loi/a;Lw0/o4;Loi/l;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
