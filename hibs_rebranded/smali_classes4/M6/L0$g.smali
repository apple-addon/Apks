.class public LM6/L0$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0;->a2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:LM6/L0;


# direct methods
.method public constructor <init>(LM6/L0;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/L0$g;->b:LM6/L0;

    .line 2
    .line 3
    iput-object p2, p0, LM6/L0$g;->a:LP6/A;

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
    iget-object p1, p0, LM6/L0$g;->b:LM6/L0;

    .line 2
    .line 3
    invoke-static {p1}, LM6/L0;->C1(LM6/L0;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/L0$g;->a:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
