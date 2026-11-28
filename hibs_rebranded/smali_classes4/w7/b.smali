.class public final synthetic Lw7/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# instance fields
.field public final synthetic a:Lw7/c;

.field public final synthetic b:Ls7/a;


# direct methods
.method public synthetic constructor <init>(Lw7/c;Ls7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/b;->a:Lw7/c;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/b;->b:Ls7/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lw7/b;->a:Lw7/c;

    .line 2
    .line 3
    iget-object v1, p0, Lw7/b;->b:Ls7/a;

    .line 4
    .line 5
    check-cast p2, Lr7/G;

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, Lw7/c;->a(Lw7/c;Ls7/a;Ljava/lang/Exception;Lr7/G;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
