.class public final synthetic Ly5/u1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/u1;->a:Landroid/widget/EditText;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/u1;->b:LP6/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/u1;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/u1;->b:LP6/A;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ly5/I1;->Z1(Landroid/widget/EditText;LP6/A;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
