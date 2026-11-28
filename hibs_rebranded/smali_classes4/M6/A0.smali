.class public final synthetic LM6/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$OnUsbListener;


# instance fields
.field public final synthetic a:LM6/B0;


# direct methods
.method public synthetic constructor <init>(LM6/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/A0;->a:LM6/B0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onState(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/A0;->a:LM6/B0;

    .line 2
    .line 3
    invoke-static {v0, p1}, LM6/B0;->s1(LM6/B0;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
