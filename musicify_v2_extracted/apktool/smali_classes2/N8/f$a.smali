.class public final LN8/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Z

.field public b:Z

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LN8/f$a;->b:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LN8/f;
    .locals 3

    .line 1
    new-instance v0, LN8/f;

    .line 2
    .line 3
    iget-boolean v1, p0, LN8/f$a;->a:Z

    .line 4
    .line 5
    iget-boolean v2, p0, LN8/f$a;->b:Z

    .line 6
    .line 7
    iget-object p0, p0, LN8/f$a;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2}, LN8/f;-><init>(Ljava/lang/String;ZZ)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
