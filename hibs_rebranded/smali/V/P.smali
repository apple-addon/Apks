.class public final synthetic LV/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LV/y$m;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LV/y$m;Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/P;->a:LV/y$m;

    .line 5
    .line 6
    iput-object p2, p0, LV/P;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LV/P;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LV/P;->d:Landroid/os/Bundle;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LV/P;->a:LV/y$m;

    .line 2
    .line 3
    iget-object v1, p0, LV/P;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LV/P;->c:I

    .line 6
    .line 7
    iget-object v3, p0, LV/P;->d:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LV/y$m;->b(LV/y$m;Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
