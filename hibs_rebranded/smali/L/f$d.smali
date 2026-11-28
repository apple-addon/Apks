.class public final LL/f$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/f$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:[LL/f$e;
    .annotation build Lf/O;
    .end annotation
.end field


# direct methods
.method public constructor <init>([LL/f$e;)V
    .locals 0
    .param p1    # [LL/f$e;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL/f$d;->a:[LL/f$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()[LL/f$e;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LL/f$d;->a:[LL/f$e;

    .line 2
    .line 3
    return-object v0
.end method
