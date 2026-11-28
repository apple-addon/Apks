.class public Lq/A$c;
.super Lq/A$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic b:Lq/A;


# direct methods
.method public constructor <init>(Lq/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/A$c;->b:Lq/A;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lq/A$b;-><init>(Lq/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/A$c;->b:Lq/A;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lq/A;->e(Lq/A;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/A$c;->b:Lq/A;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lq/A;->d(Lq/A;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
