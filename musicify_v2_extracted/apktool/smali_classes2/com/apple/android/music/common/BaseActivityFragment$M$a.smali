.class public final Lcom/apple/android/music/common/BaseActivityFragment$M$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/BaseActivityFragment$M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/android/music/common/BaseActivityFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment$M$a;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment$M$a;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LP9/d;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/common/BaseActivityFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget p2, p1, LP9/d;->a:I

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment$M$a;->a:LNj/G;

    .line 9
    .line 10
    invoke-static {p2}, LNj/H;->g(LNj/G;)Z

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment$M$a;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isDetached()Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_9

    .line 26
    .line 27
    invoke-static {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->access$isFragmentFinishing(Lcom/apple/android/music/common/BaseActivityFragment;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_0
    invoke-static {}, Lcom/apple/android/music/common/BaseActivityFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    iget-object p2, p1, LP9/d;->b:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    const/16 v0, 0x1b

    .line 44
    .line 45
    iget p1, p1, LP9/d;->a:I

    .line 46
    .line 47
    if-eq p1, v0, :cond_7

    .line 48
    .line 49
    const/16 v0, 0x1d

    .line 50
    .line 51
    if-eq p1, v0, :cond_6

    .line 52
    .line 53
    const/16 v0, 0x21

    .line 54
    .line 55
    if-eq p1, v0, :cond_5

    .line 56
    .line 57
    const/16 v0, 0x29

    .line 58
    .line 59
    if-eq p1, v0, :cond_4

    .line 60
    .line 61
    const/16 v0, 0x2c

    .line 62
    .line 63
    if-eq p1, v0, :cond_3

    .line 64
    .line 65
    const/16 v0, 0x49

    .line 66
    .line 67
    if-eq p1, v0, :cond_2

    .line 68
    .line 69
    const/16 v0, 0x4c

    .line 70
    .line 71
    if-eq p1, v0, :cond_1

    .line 72
    .line 73
    packed-switch p1, :pswitch_data_0

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/apple/android/music/common/BaseActivityFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string p1, "No handling event"

    .line 81
    .line 82
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    invoke-static {p0}, LNj/K;->c(I)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :pswitch_0
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 92
    .line 93
    if-eqz p1, :cond_8

    .line 94
    .line 95
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 96
    .line 97
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :pswitch_1
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;

    .line 102
    .line 103
    if-eqz p1, :cond_8

    .line 104
    .line 105
    check-cast p2, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;

    .line 106
    .line 107
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :pswitch_2
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 112
    .line 113
    if-eqz p1, :cond_8

    .line 114
    .line 115
    check-cast p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 116
    .line 117
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onRemoveOfflineAvailableFailedMLEvent(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;

    .line 122
    .line 123
    if-eqz p1, :cond_8

    .line 124
    .line 125
    check-cast p2, Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;

    .line 126
    .line 127
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onUndoRemoveFromLibraryEvent(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;

    .line 132
    .line 133
    if-eqz p1, :cond_8

    .line 134
    .line 135
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;

    .line 136
    .line 137
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onRemoveItemFromPlaylistSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_3
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 142
    .line 143
    if-eqz p1, :cond_8

    .line 144
    .line 145
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 146
    .line 147
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_4
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 152
    .line 153
    if-eqz p1, :cond_8

    .line 154
    .line 155
    check-cast p2, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 156
    .line 157
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onAddToLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_5
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;

    .line 162
    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    check-cast p2, Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;

    .line 166
    .line 167
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->updateLikedState(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_6
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 172
    .line 173
    if-eqz p1, :cond_8

    .line 174
    .line 175
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 176
    .line 177
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_7
    instance-of p1, p2, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 182
    .line 183
    if-eqz p1, :cond_8

    .line 184
    .line 185
    check-cast p2, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 186
    .line 187
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 188
    .line 189
    .line 190
    :cond_8
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 191
    .line 192
    return-object p0

    .line 193
    :cond_9
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x25
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
