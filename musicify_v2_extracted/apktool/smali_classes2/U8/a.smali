.class public final LU8/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU8/a$a;
    }
.end annotation


# instance fields
.field public final a:LU8/a$a;

.field public final b:I


# direct methods
.method public constructor <init>(LU8/a$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU8/a;->a:LU8/a$a;

    .line 5
    .line 6
    iput p2, p0, LU8/a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LU8/a;->a:LU8/a$a;

    .line 2
    .line 3
    iget p0, p0, LU8/a;->b:I

    .line 4
    .line 5
    invoke-interface {v0, p0, p1, p2}, LU8/a$a;->i(ILandroid/widget/CompoundButton;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
