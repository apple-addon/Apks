.class public final Lq/A$d;
.super Lq/A$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic c:Lq/A;


# direct methods
.method public constructor <init>(Lq/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/A$d;->c:Lq/A;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lq/A$c;-><init>(Lq/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(IF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/A$d;->c:Lq/A;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lq/A;->f(Lq/A;IF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
