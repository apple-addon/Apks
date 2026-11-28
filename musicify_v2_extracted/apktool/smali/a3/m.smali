.class public final La3/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LY2/g;


# instance fields
.field public final a:Landroid/content/Intent;

.field public final b:LY2/f;


# direct methods
.method public constructor <init>(Landroid/content/Intent;LY2/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La3/m;->a:Landroid/content/Intent;

    .line 5
    .line 6
    iput-object p2, p0, La3/m;->b:LY2/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getParameters()LY2/c;
    .locals 0

    .line 1
    iget-object p0, p0, La3/m;->b:LY2/f;

    .line 2
    .line 3
    return-object p0
.end method
