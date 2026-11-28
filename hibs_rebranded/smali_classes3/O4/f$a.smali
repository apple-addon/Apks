.class public LO4/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/f$a$a;
    }
.end annotation


# instance fields
.field public final a:LO4/f$a$a;

.field public b:I

.field public c:[I


# direct methods
.method public constructor <init>(LO4/f$a$a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/16 v1, 0xc8

    .line 6
    .line 7
    const/16 v2, 0x7d

    .line 8
    .line 9
    invoke-static {v2, v0, v0, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, LO4/f$a;->b:I

    .line 14
    .line 15
    iput-object p1, p0, LO4/f$a;->a:LO4/f$a$a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LO4/f$a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b()[I
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f$a;->c:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LO4/f$a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f$a;->a:LO4/f$a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f$a;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public e([I)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/f$a;->c:[I

    .line 2
    .line 3
    return-void
.end method
