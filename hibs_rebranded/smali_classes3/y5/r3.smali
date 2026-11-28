.class public final synthetic Ly5/r3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ly5/p3$c;

.field public final synthetic b:Ly4/r;


# direct methods
.method public synthetic constructor <init>(Ly5/p3$c;Ly4/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/r3;->a:Ly5/p3$c;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/r3;->b:Ly4/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/r3;->a:Ly5/p3$c;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/r3;->b:Ly4/r;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ly5/p3$c;->d(Ly5/p3$c;Ly4/r;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
