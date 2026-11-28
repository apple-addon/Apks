.class public Ll3/d$Y;
.super Ll3/d$X;
.source "SourceFile"

# interfaces
.implements Ll3/d$W;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Y"
.end annotation


# instance fields
.field public o:Ljava/lang/String;

.field public p:Ll3/d$o;

.field public q:Ll3/d$a0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll3/d$X;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()Ll3/d$a0;
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/d$Y;->q:Ll3/d$a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Ll3/d$a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll3/d$Y;->q:Ll3/d$a0;

    .line 2
    .line 3
    return-void
.end method
