package com.apple.android.music.commerce.activities;

import androidx.lifecycle.K;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.data.emoji.repository.EmojiRepository;
import com.apple.android.music.utils.StoreListener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40009b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f40008a = i10;
        this.f40009b = obj;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Object obj2 = this.f40009b;
        switch (this.f40008a) {
            case 0:
                int i10 = StoreBaseActivity.f39972n0;
                ((StoreListener.b) obj).getClass();
                ((StoreBaseActivity) obj2).toString();
                break;
            default:
                EmojiProvider.Companion.init$lambda$0((EmojiRepository) obj2, (Integer) obj);
                break;
        }
    }
}
