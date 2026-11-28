.class public final Landroidx/activity/A$a;
.super Landroidx/activity/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/A;->a(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/y;ZLyc/l;)Landroidx/activity/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "Landroidx/activity/y;",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLyc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lyc/l<",
            "-",
            "Landroidx/activity/y;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, Landroidx/activity/A$a;->d:Lyc/l;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Landroidx/activity/y;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/activity/A$a;->d:Lyc/l;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
