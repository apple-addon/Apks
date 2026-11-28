.class public final synthetic Lw5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lw5/b;

.field public final synthetic b:Lw5/b$d;


# direct methods
.method public synthetic constructor <init>(Lw5/b;Lw5/b$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw5/a;->a:Lw5/b;

    .line 5
    .line 6
    iput-object p2, p0, Lw5/a;->b:Lw5/b$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lw5/a;->a:Lw5/b;

    .line 2
    .line 3
    iget-object v1, p0, Lw5/a;->b:Lw5/b$d;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw5/b;->a(Lw5/b;Lw5/b$d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
