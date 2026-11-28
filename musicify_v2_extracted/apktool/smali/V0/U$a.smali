.class public final LV0/U$a;
.super LV0/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV0/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LV0/k;


# direct methods
.method public constructor <init>(LV0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV0/U;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV0/U$a;->a:LV0/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LU0/d;
    .locals 0

    .line 1
    iget-object p0, p0, LV0/U$a;->a:LV0/k;

    .line 2
    .line 3
    invoke-virtual {p0}, LV0/k;->a()LU0/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
