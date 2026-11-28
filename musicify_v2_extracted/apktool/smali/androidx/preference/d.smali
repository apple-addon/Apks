.class public final Landroidx/preference/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/preference/Preference$d;


# instance fields
.field public final synthetic a:Landroidx/preference/PreferenceGroup;

.field public final synthetic b:Landroidx/preference/c;


# direct methods
.method public constructor <init>(Landroidx/preference/c;Landroidx/preference/PreferenceGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/preference/d;->b:Landroidx/preference/c;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/preference/d;->a:Landroidx/preference/PreferenceGroup;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/preference/Preference;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/preference/d;->a:Landroidx/preference/PreferenceGroup;

    .line 2
    .line 3
    const v0, 0x7fffffff

    .line 4
    .line 5
    .line 6
    iput v0, p1, Landroidx/preference/PreferenceGroup;->u0:I

    .line 7
    .line 8
    iget-object p0, p0, Landroidx/preference/d;->b:Landroidx/preference/c;

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/preference/c;->h:Landroid/os/Handler;

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/preference/c;->i:Landroidx/preference/c$a;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0
.end method
