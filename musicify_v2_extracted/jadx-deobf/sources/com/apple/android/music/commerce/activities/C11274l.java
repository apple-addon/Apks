package com.apple.android.music.commerce.activities;

import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.data.emoji.EmojiProvider;
import com.apple.android.music.data.emoji.repository.EmojiRepository;
import com.apple.android.music.utils.StoreListener;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11274l implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41188a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41189b;

    public /* synthetic */ C11274l(Object obj, int i10) {
        this.f41188a = i10;
        this.f41189b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Object obj2 = this.f41189b;
        switch (this.f41188a) {
            case 0:
                int i10 = StoreBaseActivity.f41152n0;
                ((StoreListener.C15522b) obj).getClass();
                ((StoreBaseActivity) obj2).toString();
                break;
            default:
                EmojiProvider.Companion.init$lambda$0((EmojiRepository) obj2, (Integer) obj);
                break;
        }
    }
}
