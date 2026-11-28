.class public final Lcom/airbnb/epoxy/W;
.super Lcom/airbnb/epoxy/O;
.source "MusicApp"


# static fields
.field public static final b:Lcom/airbnb/epoxy/W;

.field public static final c:Lcom/airbnb/epoxy/W;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/airbnb/epoxy/W;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/airbnb/epoxy/W;->b:Lcom/airbnb/epoxy/W;

    .line 8
    .line 9
    new-instance v0, Lcom/airbnb/epoxy/W;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lcom/airbnb/epoxy/W;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/airbnb/epoxy/W;->c:Lcom/airbnb/epoxy/W;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/airbnb/epoxy/q;->b:Landroid/os/Handler;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p1, Lcom/airbnb/epoxy/q;->a:Landroid/os/Handler;

    .line 7
    .line 8
    :goto_0
    invoke-direct {p0, p1}, Lcom/airbnb/epoxy/O;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
