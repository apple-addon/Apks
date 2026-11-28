.class public LP6/l0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->D(Landroid/content/Context;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$f;->b:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$f;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/l0$f;->b:LP6/l0;

    .line 2
    .line 3
    iget-object v0, p0, LP6/l0$f;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p1, v0}, LP6/l0;->m(LP6/l0;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LP6/l0$f;->b:LP6/l0;

    .line 9
    .line 10
    invoke-static {p1}, LP6/l0;->h(LP6/l0;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
