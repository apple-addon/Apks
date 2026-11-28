.class public final synthetic Lda/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/objectbox/relation/ToMany;


# direct methods
.method public synthetic constructor <init>(Lio/objectbox/relation/ToMany;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lda/b;->a:Lio/objectbox/relation/ToMany;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lda/b;->a:Lio/objectbox/relation/ToMany;

    .line 2
    .line 3
    invoke-static {v0}, Lio/objectbox/relation/ToMany;->a(Lio/objectbox/relation/ToMany;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
