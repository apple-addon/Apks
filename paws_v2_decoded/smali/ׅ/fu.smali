.class public final synthetic Lׅ/fu;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:F

.field public final synthetic B:Lׅ/ju;

.field public final synthetic X:I

.field public final synthetic x:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;


# direct methods
.method public synthetic constructor <init>(Lׅ/ju;FILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/fu;->B:Lׅ/ju;

    .line 5
    .line 6
    iput p2, p0, Lׅ/fu;->A:F

    .line 7
    .line 8
    iput p3, p0, Lׅ/fu;->X:I

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/fu;->x:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fu;->B:Lׅ/ju;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ju;->х()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    iget v2, p0, Lׅ/fu;->A:F

    .line 9
    .line 10
    mul-float v2, v2, v1

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lׅ/fu;->X:I

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/fu;->x:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2, v3}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
