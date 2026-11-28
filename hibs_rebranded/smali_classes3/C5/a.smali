.class public final synthetic LC5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# instance fields
.field public final synthetic a:LC5/d;


# direct methods
.method public synthetic constructor <init>(LC5/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC5/a;->a:LC5/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final callback(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC5/a;->a:LC5/d;

    .line 2
    .line 3
    invoke-static {v0, p1}, LC5/d;->p(LC5/d;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
