.class public LP6/j2$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/j2;->r()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/j2;


# direct methods
.method public constructor <init>(LP6/j2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/j2$c;->a:LP6/j2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/j2$c;->a:LP6/j2;

    .line 2
    .line 3
    iget-object p1, p1, LP6/j2;->c:LP6/A;

    .line 4
    .line 5
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
