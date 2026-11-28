.class public final LJ4/p$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LF9/g;

.field public final c:I

.field public d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/p$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance p1, LF9/g;

    .line 7
    .line 8
    const/16 v0, 0x8

    .line 9
    .line 10
    invoke-direct {p1, v0}, LF9/g;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LJ4/p$a;->b:LF9/g;

    .line 14
    .line 15
    sget-object p1, LJ4/p;->h:LTf/r;

    .line 16
    .line 17
    const p1, 0x7f14040a

    .line 18
    .line 19
    .line 20
    iput p1, p0, LJ4/p$a;->c:I

    .line 21
    .line 22
    return-void
.end method
