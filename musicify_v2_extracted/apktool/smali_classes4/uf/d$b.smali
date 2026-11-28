.class public final Luf/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Luf/d;->onSizeChanged(IIII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Luf/d;


# direct methods
.method public constructor <init>(Luf/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luf/d$b;->b:Luf/d;

    .line 5
    .line 6
    iput p2, p0, Luf/d$b;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    sget-object v0, Luf/d;->l0:[I

    .line 2
    .line 3
    iget-object v0, p0, Luf/d$b;->b:Luf/d;

    .line 4
    .line 5
    iget p0, p0, Luf/d$b;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Luf/d;->i(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
