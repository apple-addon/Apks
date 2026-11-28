.class public final LF3/o$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LF3/f$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF3/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LF3/p$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, LF3/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, LF3/p$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, LF3/o$a;->a:Landroid/content/Context;

    .line 14
    .line 15
    iput-object v0, p0, LF3/o$a;->b:LF3/p$a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final createDataSource()LF3/f;
    .locals 2

    .line 1
    new-instance v0, LF3/o;

    .line 2
    .line 3
    iget-object v1, p0, LF3/o$a;->b:LF3/p$a;

    .line 4
    .line 5
    invoke-virtual {v1}, LF3/p$a;->createDataSource()LF3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LF3/o$a;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, LF3/o;-><init>(Landroid/content/Context;LF3/f;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
