.class public final synthetic Ld4/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/w;


# instance fields
.field public final synthetic a:Ld4/g;

.field public final synthetic b:Ly1/w;


# direct methods
.method public synthetic constructor <init>(Ld4/g;Ly1/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld4/c;->a:Ld4/g;

    .line 5
    .line 6
    iput-object p2, p0, Ld4/c;->b:Ly1/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld4/c;->a:Ld4/g;

    .line 2
    .line 3
    iget-object v1, p0, Ld4/c;->b:Ly1/w;

    .line 4
    .line 5
    check-cast p1, Ly1/z;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Ld4/g;->d(Ld4/g;Ly1/w;Ly1/z;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
