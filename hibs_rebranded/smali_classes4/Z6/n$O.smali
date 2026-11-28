.class public LZ6/n$O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->g0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:[Z

.field public final synthetic b:[Ljava/lang/String;

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;[Z[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$O;->c:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$O;->a:[Z

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$O;->b:[Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onFaild(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n$O;->a:[Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput-boolean v1, v0, v1

    .line 5
    .line 6
    iget-object v0, p0, LZ6/n$O;->b:[Ljava/lang/String;

    .line 7
    .line 8
    aput-object p1, v0, v1

    .line 9
    .line 10
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    iget-object v0, p0, LZ6/n$O;->a:[Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    aput-boolean v2, v0, v1

    .line 6
    .line 7
    return-void
.end method
