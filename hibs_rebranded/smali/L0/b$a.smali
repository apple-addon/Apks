.class public LL0/b$a;
.super LL0/b$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LL0/b$b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public E(I)I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-gt p1, v0, :cond_0

    .line 3
    .line 4
    sget p1, Landroidx/media/R$layout;->notification_template_big_media_narrow_custom:I

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget p1, Landroidx/media/R$layout;->notification_template_big_media_custom:I

    .line 8
    .line 9
    :goto_0
    return p1
.end method

.method public F()I
    .locals 1

    .line 1
    iget-object v0, p0, LH/D$y;->a:LH/D$n;

    .line 2
    .line 3
    invoke-virtual {v0}, LH/D$n;->s()Landroid/widget/RemoteViews;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget v0, Landroidx/media/R$layout;->notification_template_media_custom:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-super {p0}, LL0/b$b;->F()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    return v0
.end method

.method public final L(Landroid/widget/RemoteViews;)V
    .locals 3

    .line 1
    iget-object v0, p0, LH/D$y;->a:LH/D$n;

    .line 2
    .line 3
    invoke-virtual {v0}, LH/D$n;->r()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LH/D$y;->a:LH/D$n;

    .line 10
    .line 11
    invoke-virtual {v0}, LH/D$n;->r()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LH/D$y;->a:LH/D$n;

    .line 17
    .line 18
    iget-object v0, v0, LH/D$n;->a:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget v1, Landroidx/media/R$color;->notification_material_background_media_default_color:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    :goto_0
    sget v1, Landroidx/media/R$id;->status_bar_latest_event_content:I

    .line 31
    .line 32
    const-string v2, "setBackgroundColor"

    .line 33
    .line 34
    invoke-virtual {p1, v1, v2, v0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public b(LH/y;)V
    .locals 2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LH/y;->a()Landroid/app/Notification$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, LL0/a;->a()Landroid/app/Notification$DecoratedMediaCustomViewStyle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, LL0/b$b;->A(Landroid/app/Notification$MediaStyle;)Landroid/app/Notification$MediaStyle;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-super {p0, p1}, LL0/b$b;->b(LH/y;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public v(LH/y;)Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x18

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 10
    .line 11
    invoke-virtual {p1}, LH/D$n;->p()Landroid/widget/RemoteViews;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 18
    .line 19
    invoke-virtual {p1}, LH/D$n;->p()Landroid/widget/RemoteViews;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 25
    .line 26
    invoke-virtual {p1}, LH/D$n;->s()Landroid/widget/RemoteViews;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    if-nez p1, :cond_2

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_2
    invoke-virtual {p0}, LL0/b$b;->B()Landroid/widget/RemoteViews;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0, p1}, LH/D$y;->e(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, LL0/b$a;->L(Landroid/widget/RemoteViews;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public w(LH/y;)Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x18

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 10
    .line 11
    invoke-virtual {p1}, LH/D$n;->s()Landroid/widget/RemoteViews;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    :goto_0
    if-nez p1, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, LH/D$y;->a:LH/D$n;

    .line 23
    .line 24
    invoke-virtual {v0}, LH/D$n;->p()Landroid/widget/RemoteViews;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    return-object v1

    .line 32
    :cond_3
    :goto_1
    invoke-virtual {p0}, LL0/b$b;->C()Landroid/widget/RemoteViews;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 39
    .line 40
    invoke-virtual {p1}, LH/D$n;->s()Landroid/widget/RemoteViews;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, v0, p1}, LH/D$y;->e(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 45
    .line 46
    .line 47
    :cond_4
    invoke-virtual {p0, v0}, LL0/b$a;->L(Landroid/widget/RemoteViews;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public x(LH/y;)Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->b:Lf/c0$a;
        }
    .end annotation

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x18

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 10
    .line 11
    invoke-virtual {p1}, LH/D$n;->w()Landroid/widget/RemoteViews;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 18
    .line 19
    invoke-virtual {p1}, LH/D$n;->w()Landroid/widget/RemoteViews;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, LH/D$y;->a:LH/D$n;

    .line 25
    .line 26
    invoke-virtual {p1}, LH/D$n;->s()Landroid/widget/RemoteViews;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    if-nez p1, :cond_2

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_2
    invoke-virtual {p0}, LL0/b$b;->B()Landroid/widget/RemoteViews;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0, p1}, LH/D$y;->e(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, LL0/b$a;->L(Landroid/widget/RemoteViews;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
