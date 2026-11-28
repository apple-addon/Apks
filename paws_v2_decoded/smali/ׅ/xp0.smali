.class public final Lׅ/xp0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field public final A:Lׅ/ms0;

.field public final B:I

.field public final X:Ljava/util/HashMap;

.field public x:Lׅ/g7;

.field public final synthetic y:Lׅ/kq0;

.field public final А:I

.field public final В:Ljava/lang/String;

.field public final Х:Lׅ/ul0;

.field public final х:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lׅ/kq0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/ul0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/xp0;->y:Lׅ/kq0;

    .line 5
    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/xp0;->X:Ljava/util/HashMap;

    .line 12
    .line 13
    iput-object p2, p0, Lׅ/xp0;->В:Ljava/lang/String;

    .line 14
    .line 15
    iput p3, p0, Lׅ/xp0;->B:I

    .line 16
    .line 17
    iput p4, p0, Lׅ/xp0;->А:I

    .line 18
    .line 19
    new-instance p1, Lׅ/ms0;

    .line 20
    .line 21
    invoke-direct {p1, p2, p3, p4}, Lׅ/ms0;-><init>(Ljava/lang/String;II)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/xp0;->A:Lׅ/ms0;

    .line 25
    .line 26
    iput-object p5, p0, Lׅ/xp0;->х:Landroid/os/Bundle;

    .line 27
    .line 28
    iput-object p6, p0, Lׅ/xp0;->Х:Lׅ/ul0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xp0;->y:Lׅ/kq0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/kq0;->H:Lׅ/v8;

    .line 4
    .line 5
    new-instance v1, Lׅ/t0;

    .line 6
    .line 7
    const/16 v2, 0xd

    .line 8
    .line 9
    invoke-direct {v1, v2, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
