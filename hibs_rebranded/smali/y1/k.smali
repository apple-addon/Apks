.class public final synthetic Ly1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/w;


# instance fields
.field public final synthetic a:Ly1/q;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Ly1/q;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly1/k;->a:Ly1/q;

    .line 5
    .line 6
    iput-object p2, p0, Ly1/k;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly1/k;->a:Ly1/q;

    .line 2
    .line 3
    iget-object v1, p0, Ly1/k;->b:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Ly1/z;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Ly1/n;->n(Ly1/q;Landroid/content/Context;Ly1/z;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
