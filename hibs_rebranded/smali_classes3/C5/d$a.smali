.class public LC5/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC5/d;->o(II)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:LC5/d;


# direct methods
.method public constructor <init>(LC5/d;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC5/d$a;->c:LC5/d;

    .line 2
    .line 3
    iput p2, p0, LC5/d$a;->a:I

    .line 4
    .line 5
    iput p3, p0, LC5/d$a;->b:I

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
    iget-object p1, p0, LC5/d$a;->c:LC5/d;

    .line 2
    .line 3
    iget v0, p0, LC5/d$a;->a:I

    .line 4
    .line 5
    iget v1, p0, LC5/d$a;->b:I

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, LC5/d;->i(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
