.class public final synthetic LO6/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/A1$a;


# instance fields
.field public final synthetic a:Landroid/widget/TextView;

.field public final synthetic b:LP6/A1$a;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/TextView;LP6/A1$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO6/n;->a:Landroid/widget/TextView;

    .line 5
    .line 6
    iput-object p2, p0, LO6/n;->b:LP6/A1$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LO6/n;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, LO6/n;->b:LP6/A1$a;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LO6/s;->a(Landroid/widget/TextView;LP6/A1$a;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
