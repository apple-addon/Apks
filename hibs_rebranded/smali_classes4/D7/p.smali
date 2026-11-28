.class public LD7/p;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD7/p$c;
    }
.end annotation


# instance fields
.field public a:LD7/p$c;

.field public b:J


# direct methods
.method public constructor <init>(Landroid/os/Handler;J)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-wide p2, p0, LD7/p;->b:J

    .line 6
    new-instance p2, LD7/p$b;

    invoke-direct {p2, p0, p1}, LD7/p$b;-><init>(LD7/p;Landroid/os/Handler;)V

    iput-object p2, p0, LD7/p;->a:LD7/p$c;

    return-void
.end method

.method public constructor <init>(Lr7/y;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p2, p0, LD7/p;->b:J

    .line 3
    new-instance p2, LD7/p$a;

    invoke-direct {p2, p0, p1}, LD7/p$a;-><init>(LD7/p;Lr7/y;)V

    iput-object p2, p0, LD7/p;->a:LD7/p$c;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LD7/p;->b:J

    .line 2
    .line 3
    return-void
.end method
