.class public LB8/j;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:LC8/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public h(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LC8/b;

    .line 2
    .line 3
    invoke-direct {v0}, LC8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LB8/j;->b:LC8/b;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public i()LC8/b;
    .locals 1

    .line 1
    iget-object v0, p0, LB8/j;->b:LC8/b;

    .line 2
    .line 3
    return-object v0
.end method
