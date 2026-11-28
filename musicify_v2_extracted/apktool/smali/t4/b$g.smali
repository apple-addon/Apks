.class public final Lt4/b$g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# instance fields
.field public final a:[Lt4/m;

.field public b:Lz3/r;

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-array p1, p1, [Lt4/m;

    .line 5
    .line 6
    iput-object p1, p0, Lt4/b$g;->a:[Lt4/m;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lt4/b$g;->d:I

    .line 10
    .line 11
    return-void
.end method
