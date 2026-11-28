.class public LJb/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LLb/C;

.field public b:I


# direct methods
.method public constructor <init>(LLb/C;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJb/g;->a:LLb/C;

    .line 5
    .line 6
    iput p2, p0, LJb/g;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LJb/g;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b()LLb/C;
    .locals 1

    .line 1
    iget-object v0, p0, LJb/g;->a:LLb/C;

    .line 2
    .line 3
    return-object v0
.end method
