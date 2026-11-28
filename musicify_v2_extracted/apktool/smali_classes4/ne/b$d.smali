.class public final Lne/b$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lne/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lne/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lne/b;


# direct methods
.method public constructor <init>(Lne/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lne/b$d;->a:Lne/b;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lje/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lje/b;->a0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Lne/b$d;->a:Lne/b;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lne/b;->y()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0, p1}, Lne/b;->h(Lne/i;Ljava/util/Set;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, p0, Lne/b;->Q:Lne/b$b;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-interface {p0, p1}, Lne/b$b;->s(Lje/b;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method
