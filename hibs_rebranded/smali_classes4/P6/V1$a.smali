.class public LP6/V1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/V1;->o()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/V1;


# direct methods
.method public constructor <init>(LP6/V1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V1$a;->a:LP6/V1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/V1$a;->a:LP6/V1;

    .line 2
    .line 3
    iget-object p1, p1, LP6/V1;->q:LE5/r$c;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, LP6/V1$a;->a:LP6/V1;

    .line 12
    .line 13
    iget-object v0, v0, LP6/V1;->q:LE5/r$c;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LE5/r;->p(LE5/r$c;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
