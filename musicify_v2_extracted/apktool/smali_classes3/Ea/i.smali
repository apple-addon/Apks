.class public final LEa/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:LEa/b$b;


# direct methods
.method public constructor <init>(LEa/b$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LEa/i;->a:LEa/b$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget-object p1, LEa/b;->a:LEa/b;

    .line 4
    .line 5
    sget-object v0, LEa/b;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LEa/i;->a:LEa/b$b;

    .line 11
    .line 12
    invoke-static {v0, p0}, LEa/b;->k(Ljava/lang/String;LEa/b$b;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
