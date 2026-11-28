.class public final LE8/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE8/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LC8/c;

    .line 2
    .line 3
    const-string v0, "downloadEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LE8/d;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LE8/e;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LE8/e;->f(LC8/c;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
