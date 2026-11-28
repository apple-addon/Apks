package com.apple.android.music.common.views;

import android.view.View;
import com.apple.android.music.player.viewmodel.EmojiBar;
import p338q8.AbstractC6140u3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42472c;

    public /* synthetic */ S(Object obj, int i10, Object obj2) {
        this.f42470a = i10;
        this.f42471b = obj;
        this.f42472c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42470a) {
            case 0:
                ((EmojiKeyboard) this.f42471b).e1((AbstractC6140u3) this.f42472c);
                break;
            default:
                EmojiBar emojiBar = (EmojiBar) this.f42472c;
                String str = emojiBar.f47109d;
                String str2 = (String) this.f42471b;
                if (kotlin.jvm.internal.l.c(str2, str)) {
                    emojiBar.setSelectedEmoji(null);
                } else if (p042bi.n.N(emojiBar.f47111f, str2)) {
                    emojiBar.f47114j = false;
                    emojiBar.a();
                }
                emojiBar.onEmojiBarEmojiSelectedLiveData.postValue(str2);
                break;
        }
    }
}
