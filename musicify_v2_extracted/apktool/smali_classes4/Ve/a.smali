.class public final LVe/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LE5/b;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LE5/b;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LE5/b;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LVe/a;->a:LE5/b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LVe/a;->a:LE5/b;

    .line 2
    .line 3
    iget-object p0, p0, LE5/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LVe/F;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, LVe/F;->s(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
