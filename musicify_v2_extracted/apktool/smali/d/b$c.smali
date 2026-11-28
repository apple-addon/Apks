.class public final Ld/b$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final a:I

.field public final b:Landroid/os/Bundle;

.field public final synthetic c:Ld/b;


# direct methods
.method public constructor <init>(Ld/b;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld/b$c;->c:Ld/b;

    .line 5
    .line 6
    iput p2, p0, Ld/b$c;->a:I

    .line 7
    .line 8
    iput-object p3, p0, Ld/b$c;->b:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Ld/b$c;->a:I

    .line 2
    .line 3
    iget-object v1, p0, Ld/b$c;->b:Landroid/os/Bundle;

    .line 4
    .line 5
    iget-object p0, p0, Ld/b$c;->c:Ld/b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Ld/b;->a(ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
