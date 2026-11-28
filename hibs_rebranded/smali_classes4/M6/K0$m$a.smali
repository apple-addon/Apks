.class public LM6/K0$m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/K0$m;->k(Landroid/view/View;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:I

.field public final synthetic c:LM6/K0$m;


# direct methods
.method public constructor <init>(LM6/K0$m;LP6/A;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/K0$m$a;->c:LM6/K0$m;

    .line 2
    .line 3
    iput-object p2, p0, LM6/K0$m$a;->a:LP6/A;

    .line 4
    .line 5
    iput p3, p0, LM6/K0$m$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K0$m$a;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM6/K0$m$a;->c:LM6/K0$m;

    .line 7
    .line 8
    iget v1, p0, LM6/K0$m$a;->b:I

    .line 9
    .line 10
    invoke-static {v0, p1, v1}, LM6/K0$m;->c(LM6/K0$m;Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
