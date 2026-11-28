.class public final LI/p1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI/p1;-><init>(LI/F;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LI/F;


# direct methods
.method public constructor <init>(LI/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/p1$a;->a:LI/F;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get(I)LI/F;
    .locals 0

    .line 1
    iget-object p0, p0, LI/p1$a;->a:LI/F;

    .line 2
    .line 3
    return-object p0
.end method
