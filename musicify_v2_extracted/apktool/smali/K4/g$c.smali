.class public final LK4/g$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:I

.field public final d:LK4/B$b;

.field public final e:LK4/g$j;

.field public final f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lw2/b<",
            "Landroid/os/IBinder;",
            "Landroid/os/Bundle;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final synthetic g:LK4/g;


# direct methods
.method public constructor <init>(LK4/g;Ljava/lang/String;IILK4/g$j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/g$c;->g:LK4/g;

    .line 5
    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LK4/g$c;->f:Ljava/util/HashMap;

    .line 12
    .line 13
    iput-object p2, p0, LK4/g$c;->a:Ljava/lang/String;

    .line 14
    .line 15
    iput p3, p0, LK4/g$c;->b:I

    .line 16
    .line 17
    iput p4, p0, LK4/g$c;->c:I

    .line 18
    .line 19
    new-instance p1, LK4/B$b;

    .line 20
    .line 21
    invoke-direct {p1, p2, p3, p4}, LK4/B$b;-><init>(Ljava/lang/String;II)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LK4/g$c;->d:LK4/B$b;

    .line 25
    .line 26
    iput-object p5, p0, LK4/g$c;->e:LK4/g$j;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 2

    .line 1
    iget-object v0, p0, LK4/g$c;->g:LK4/g;

    .line 2
    .line 3
    iget-object v0, v0, LK4/g;->g:LK4/g$k;

    .line 4
    .line 5
    new-instance v1, LK4/g$c$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LK4/g$c$a;-><init>(LK4/g$c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
