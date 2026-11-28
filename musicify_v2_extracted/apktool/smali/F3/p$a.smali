.class public final LF3/p$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LE8/h;

.field public b:Ljava/lang/String;

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LE8/h;

    .line 5
    .line 6
    invoke-direct {v0}, LE8/h;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LF3/p$a;->a:LE8/h;

    .line 10
    .line 11
    const/16 v0, 0x1f40

    .line 12
    .line 13
    iput v0, p0, LF3/p$a;->c:I

    .line 14
    .line 15
    iput v0, p0, LF3/p$a;->d:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final createDataSource()LF3/f;
    .locals 4

    .line 1
    new-instance v0, LF3/p;

    .line 2
    .line 3
    iget-object v1, p0, LF3/p$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LF3/p$a;->c:I

    .line 6
    .line 7
    iget v3, p0, LF3/p$a;->d:I

    .line 8
    .line 9
    iget-object p0, p0, LF3/p$a;->a:LE8/h;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, p0}, LF3/p;-><init>(Ljava/lang/String;IILE8/h;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
