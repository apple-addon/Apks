.class public final synthetic Lv7/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lv7/W;

.field public final synthetic b:[B

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lv7/W;[BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/V;->a:Lv7/W;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/V;->b:[B

    .line 7
    .line 8
    iput p3, p0, Lv7/V;->c:I

    .line 9
    .line 10
    iput p4, p0, Lv7/V;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lv7/V;->a:Lv7/W;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/V;->b:[B

    .line 4
    .line 5
    iget v2, p0, Lv7/V;->c:I

    .line 6
    .line 7
    iget v3, p0, Lv7/V;->d:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lv7/W;->q(Lv7/W;[BII)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
