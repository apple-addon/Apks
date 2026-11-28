.class public interface abstract Lr1/t;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LS0/l;
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# virtual methods
.method public abstract a(Lr1/s;)V
    .param p1    # Lr1/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LS0/I;
        onConflict = 0x1
    .end annotation
.end method

.method public abstract b(Ljava/lang/String;)Landroidx/work/b;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LS0/X;
        value = "SELECT progress FROM WorkProgress WHERE work_spec_id=:workSpecId"
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end method

.method public abstract c()V
    .annotation build LS0/X;
        value = "DELETE FROM WorkProgress"
    .end annotation
.end method

.method public abstract delete(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LS0/X;
        value = "DELETE from WorkProgress where work_spec_id=:workSpecId"
    .end annotation
.end method
