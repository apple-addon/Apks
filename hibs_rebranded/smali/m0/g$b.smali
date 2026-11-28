.class public final Lm0/g$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/g$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/net/Uri;
    .annotation build Lf/O;
    .end annotation
.end field

.field public final b:Landroid/content/ClipDescription;
    .annotation build Lf/O;
    .end annotation
.end field

.field public final c:Landroid/net/Uri;
    .annotation build Lf/Q;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/content/ClipDescription;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroid/net/Uri;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/g$b;->a:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/g$b;->b:Landroid/content/ClipDescription;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/g$b;->c:Landroid/net/Uri;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object v0, p0, Lm0/g$b;->c:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/Object;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public c()Landroid/net/Uri;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lm0/g$b;->a:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()V
    .locals 0

    .line 1
    return-void
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method

.method public getDescription()Landroid/content/ClipDescription;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, Lm0/g$b;->b:Landroid/content/ClipDescription;

    .line 2
    .line 3
    return-object v0
.end method
