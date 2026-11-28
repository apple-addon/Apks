.class public final synthetic Lcom/auraudio/music/Activity/M2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/L1$b;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;

.field public final synthetic b:LP6/L1;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;LP6/L1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/M2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/M2;->b:LP6/L1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/M2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/M2;->b:LP6/L1;

    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->Y3(Lcom/auraudio/music/Activity/PEQActivity;LP6/L1;ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method
