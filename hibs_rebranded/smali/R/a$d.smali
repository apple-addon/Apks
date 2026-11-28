.class public final LR/a$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:LR/a$e;


# direct methods
.method public constructor <init>(LR/a$e;)V
    .locals 0
    .param p1    # LR/a$e;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR/a$d;->a:LR/a$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LR/a$e;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LR/a$d;->a:LR/a$e;

    .line 2
    .line 3
    return-object v0
.end method
