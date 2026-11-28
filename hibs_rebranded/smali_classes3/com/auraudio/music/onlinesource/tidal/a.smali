.class public interface abstract Lcom/auraudio/music/onlinesource/tidal/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/a$a;
    }
.end annotation


# virtual methods
.method public abstract a(Lcom/auraudio/music/onlinesource/tidal/a$a;Landroid/app/Activity;)V
.end method

.method public abstract initMenuListener(Ljava/util/HashMap;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onDestroy()V
.end method

.method public abstract onResume()V
.end method

.method public abstract updateDatas()V
.end method
