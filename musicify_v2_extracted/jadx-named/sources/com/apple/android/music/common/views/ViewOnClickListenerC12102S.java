package com.apple.android.music.common.views;

import android.view.View;
import bi.C10075n;
import com.apple.android.music.player.viewmodel.EmojiBar;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22665u3;

/* JADX INFO: renamed from: com.apple.android.music.common.views.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC12102S implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43672a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f43673b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f43674c;

    public /* synthetic */ ViewOnClickListenerC12102S(Object obj, int i10, Object obj2) {
        this.f43672a = i10;
        this.f43673b = obj;
        this.f43674c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f43672a) {
            case 0:
                ((EmojiKeyboard) this.f43673b).m16127e1((AbstractC22665u3) this.f43674c);
                break;
            default:
                EmojiBar emojiBar = (EmojiBar) this.f43674c;
                String str = emojiBar.f48387d;
                String str2 = (String) this.f43673b;
                if (C19981l.m26521c(str2, str)) {
                    emojiBar.setSelectedEmoji(null);
                } else if (C10075n.m14354N(emojiBar.f48389f, str2)) {
                    emojiBar.f48392j = false;
                    emojiBar.m17523a();
                }
                emojiBar.onEmojiBarEmojiSelectedLiveData.postValue(str2);
                break;
        }
    }
}
