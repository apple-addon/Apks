.class public LM6/v$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/v;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/v;


# direct methods
.method public constructor <init>(LM6/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/v$b;->a:LM6/v;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/v$b;->a:LM6/v;

    .line 2
    .line 3
    invoke-static {v0, p1}, LM6/v;->A1(LM6/v;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
