.class public LO9/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN9/d;


# instance fields
.field public final a:Ljava/util/Date;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-direct {p0, v0}, LO9/n;-><init>(Ljava/util/Date;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Date;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LO9/n;->a:Ljava/util/Date;

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/n;->a:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method
