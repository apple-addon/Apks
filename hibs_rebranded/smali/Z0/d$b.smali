.class public final LZ0/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:LZ0/c;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ0/c;)V
    .locals 0
    .param p1    # LZ0/c;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ0/d$b;->a:LZ0/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LZ0/c;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LZ0/d$b;->a:LZ0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(LZ0/c;)V
    .locals 0
    .param p1    # LZ0/c;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, LZ0/d$b;->a:LZ0/c;

    .line 2
    .line 3
    return-void
.end method
