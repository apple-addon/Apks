.class public interface abstract Lp5/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Closeable;


# virtual methods
.method public abstract B0(Lp5/e;)Landroid/database/Cursor;
.end method

.method public abstract C0()Z
.end method

.method public abstract D()V
.end method

.method public abstract E0()Z
.end method

.method public abstract F(Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation
.end method

.method public abstract I0(Landroid/content/ContentValues;[Ljava/lang/Object;)I
.end method

.method public abstract K()V
.end method

.method public abstract M()V
.end method

.method public abstract O(Lp5/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
.end method

.method public abstract Q()V
.end method

.method public abstract g0(Ljava/lang/String;)Lp5/f;
.end method

.method public abstract isOpen()Z
.end method

.method public j0()V
    .locals 0

    .line 1
    invoke-interface {p0}, Lp5/b;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract q0([Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation
.end method
