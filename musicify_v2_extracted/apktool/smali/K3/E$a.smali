.class public final LK3/E$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LK3/J;

.field public c:LK3/N;

.field public d:LK3/a;

.field public final e:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iput-object v0, p0, LK3/E$a;->a:Landroid/content/Context;

    .line 13
    .line 14
    sget-object v0, LK3/M$b;->a:LK3/N;

    .line 15
    .line 16
    iput-object v0, p0, LK3/E$a;->c:LK3/N;

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    sget-object p1, LK3/a;->f:LK3/a;

    .line 21
    .line 22
    iput-object p1, p0, LK3/E$a;->d:LK3/a;

    .line 23
    .line 24
    :cond_1
    const/high16 p1, 0x41000000    # 8.0f

    .line 25
    .line 26
    iput p1, p0, LK3/E$a;->e:F

    .line 27
    .line 28
    return-void
.end method
