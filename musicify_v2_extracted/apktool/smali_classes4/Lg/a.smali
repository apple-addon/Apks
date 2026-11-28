.class public final LLg/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLg/a$a;
    }
.end annotation


# instance fields
.field public a:I

.field public b:LLg/d$a;


# direct methods
.method public static b()LLg/a;
    .locals 2

    .line 1
    new-instance v0, LLg/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LLg/d$a;->DEFAULT:LLg/d$a;

    .line 7
    .line 8
    iput-object v1, v0, LLg/a;->b:LLg/d$a;

    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public final a()LLg/a$a;
    .locals 2

    .line 1
    new-instance v0, LLg/a$a;

    .line 2
    .line 3
    iget v1, p0, LLg/a;->a:I

    .line 4
    .line 5
    iget-object p0, p0, LLg/a;->b:LLg/d$a;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, LLg/a$a;-><init>(ILLg/d$a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
