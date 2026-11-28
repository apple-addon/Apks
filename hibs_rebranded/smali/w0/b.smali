.class public final synthetic Lw0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lw0/d$c;

.field public final synthetic b:Lw0/n;


# direct methods
.method public synthetic constructor <init>(Lw0/d$c;Lw0/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/b;->a:Lw0/d$c;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/b;->b:Lw0/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lw0/b;->a:Lw0/d$c;

    .line 2
    .line 3
    iget-object v1, p0, Lw0/b;->b:Lw0/n;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lw0/d;->a(Lw0/d$c;Lw0/n;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
