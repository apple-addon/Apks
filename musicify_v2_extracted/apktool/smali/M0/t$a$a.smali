.class public final LM0/t$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/O;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM0/t$a;-><init>(Loi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM0/t$a;


# direct methods
.method public constructor <init>(LM0/t$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM0/t$a$a;->a:LM0/t$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, LM0/t$a$a;->a:LM0/t$a;

    .line 2
    .line 3
    iget v0, p0, LM0/t$a;->k:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iput v0, p0, LM0/t$a;->k:I

    .line 8
    .line 9
    return-void
.end method

.method public final start()V
    .locals 1

    .line 1
    iget-object p0, p0, LM0/t$a$a;->a:LM0/t$a;

    .line 2
    .line 3
    iget v0, p0, LM0/t$a;->k:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iput v0, p0, LM0/t$a;->k:I

    .line 8
    .line 9
    return-void
.end method
