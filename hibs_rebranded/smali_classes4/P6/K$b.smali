.class public LP6/K$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/K;->j(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLP6/K$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/K$e;

.field public final synthetic b:LP6/K;


# direct methods
.method public constructor <init>(LP6/K;LP6/K$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/K$b;->b:LP6/K;

    .line 2
    .line 3
    iput-object p2, p0, LP6/K$b;->a:LP6/K$e;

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
    .locals 0

    .line 1
    iget-object p1, p0, LP6/K$b;->a:LP6/K$e;

    .line 2
    .line 3
    invoke-interface {p1}, LP6/K$e;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/K$b;->b:LP6/K;

    .line 7
    .line 8
    invoke-static {p1}, LP6/K;->a(LP6/K;)LP6/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
