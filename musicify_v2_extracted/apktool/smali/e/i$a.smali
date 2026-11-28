.class public final Le/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/i;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le/i;


# direct methods
.method public constructor <init>(Le/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le/i$a;->a:Le/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    sget p1, Le/i;->V:I

    .line 2
    .line 3
    iget-object p1, p0, Le/i$a;->a:Le/i;

    .line 4
    .line 5
    iget-object p2, p1, Le/i;->e:Landroidx/lifecycle/f0;

    .line 6
    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Le/i$c;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p2, Le/i$c;->a:Landroidx/lifecycle/f0;

    .line 18
    .line 19
    iput-object p2, p1, Le/i;->e:Landroidx/lifecycle/f0;

    .line 20
    .line 21
    :cond_0
    iget-object p2, p1, Le/i;->e:Landroidx/lifecycle/f0;

    .line 22
    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    new-instance p2, Landroidx/lifecycle/f0;

    .line 26
    .line 27
    invoke-direct {p2}, Landroidx/lifecycle/f0;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p1, Le/i;->e:Landroidx/lifecycle/f0;

    .line 31
    .line 32
    :cond_1
    iget-object p1, p1, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Landroidx/lifecycle/D;->d(Landroidx/lifecycle/B;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
