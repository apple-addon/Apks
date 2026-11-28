.class public Ln4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln4/f;


# instance fields
.field public a:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ln4/a;->a:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getVisibility()I
    .locals 1

    .line 1
    iget v0, p0, Ln4/a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public setVisibility(I)V
    .locals 0

    .line 1
    iput p1, p0, Ln4/a;->a:I

    .line 2
    .line 3
    return-void
.end method
