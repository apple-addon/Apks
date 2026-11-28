.class public Ll3/d$U;
.super Ll3/d$Z;
.source "SourceFile"

# interfaces
.implements Ll3/d$W;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "U"
.end annotation


# instance fields
.field public s:Ll3/d$a0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll3/d$Z;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()Ll3/d$a0;
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/d$U;->s:Ll3/d$a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Ll3/d$a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll3/d$U;->s:Ll3/d$a0;

    .line 2
    .line 3
    return-void
.end method
