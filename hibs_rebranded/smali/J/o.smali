.class public final synthetic LJ/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/F;


# instance fields
.field public final synthetic a:Ljava/lang/Class;

.field public final synthetic b:Lh0/F;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Lh0/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ/o;->a:Ljava/lang/Class;

    .line 5
    .line 6
    iput-object p2, p0, LJ/o;->b:Lh0/F;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public synthetic a(Lh0/F;)Lh0/F;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh0/E;->a(Lh0/F;Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public synthetic b(Lh0/F;)Lh0/F;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lh0/E;->c(Lh0/F;Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public synthetic negate()Lh0/F;
    .locals 1

    .line 1
    invoke-static {p0}, Lh0/E;->b(Lh0/F;)Lh0/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final test(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LJ/o;->a:Ljava/lang/Class;

    .line 2
    .line 3
    iget-object v1, p0, LJ/o;->b:Lh0/F;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LJ/j$d;->e(Ljava/lang/Class;Lh0/F;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
