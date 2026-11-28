.class public final synthetic Lz5/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lz5/l$a;

.field public final synthetic b:Ljava/lang/Throwable;


# direct methods
.method public synthetic constructor <init>(Lz5/l$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/j;->a:Lz5/l$a;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/j;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/j;->a:Lz5/l$a;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/j;->b:Ljava/lang/Throwable;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lz5/l$a;->e(Lz5/l$a;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
