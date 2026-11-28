.class public final synthetic Lׅ/eq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/lo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/eq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/eq1;->B:Lׅ/lo1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget p1, p0, Lׅ/eq1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/eq1;->B:Lׅ/lo1;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-object p2, Lׅ/p20;->D1:Lׅ/mt1;

    .line 12
    .line 13
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lׅ/yq1;->f()V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :pswitch_0
    iget-object p1, p0, Lׅ/eq1;->B:Lׅ/lo1;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    sget-object p2, Lׅ/p20;->D1:Lׅ/mt1;

    .line 28
    .line 29
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Lׅ/yq1;->f()V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
