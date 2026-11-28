.class public LH7/d$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# static fields
.field public static final c:I = 0x0

.field public static final d:I = 0x1


# instance fields
.field public a:LH7/d$f;

.field public b:I


# direct methods
.method public constructor <init>(LH7/d$f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH7/d$d;->a:LH7/d$f;

    .line 5
    .line 6
    iput p2, p0, LH7/d$d;->b:I

    .line 7
    .line 8
    return-void
.end method
